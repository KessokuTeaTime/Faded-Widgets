package band.kessokuteatime.fadedwidgets;

public final class GuiTint {
	private static final ThreadLocal<State> STATE = ThreadLocal.withInitial(State::new);

	private GuiTint() {
	}

	public static void push() {
		push(1.0F, 1.0F, 1.0F, 1.0F);
	}

	public static void pushAlpha(float alpha) {
		push(1.0F, 1.0F, 1.0F, alpha);
	}

	public static void pushColor(float multiplier) {
		push(multiplier, multiplier, multiplier, multiplier);
	}

	public static void pushRgb(float multiplier) {
		push(multiplier, multiplier, multiplier, 1.0F);
	}

	public static void pop() {
		STATE.get().pop();
	}

	public static int apply(int color) {
		State state = STATE.get();
		int depth = state.depth;
		return scale(
				color,
				state.red[depth],
				state.green[depth],
				state.blue[depth],
				state.alpha[depth]
		);
	}

	public static float opacity() {
		State state = STATE.get();
		return state.alpha[state.depth];
	}

	public static int applyPremultiplied(int color, float opacity) {
		return scale(color, opacity, opacity, opacity, opacity);
	}

	private static void push(float red, float green, float blue, float alpha) {
		STATE.get().push(red, green, blue, alpha);
	}

	private static int scale(
			int color,
			float red,
			float green,
			float blue,
			float alpha
	) {
		return channel(color, 24, alpha) << 24
				| channel(color, 16, red) << 16
				| channel(color, 8, green) << 8
				| channel(color, 0, blue);
	}

	private static int channel(int color, int shift, float multiplier) {
		return Math.round(((color >>> shift) & 0xFF) * multiplier);
	}

	private static final class State {
		private static final int MAX_DEPTH = 32;
		private final float[] red = new float[MAX_DEPTH];
		private final float[] green = new float[MAX_DEPTH];
		private final float[] blue = new float[MAX_DEPTH];
		private final float[] alpha = new float[MAX_DEPTH];
		private int depth;

		private State() {
			this.red[0] = 1.0F;
			this.green[0] = 1.0F;
			this.blue[0] = 1.0F;
			this.alpha[0] = 1.0F;
		}

		private void push(float red, float green, float blue, float alpha) {
			if (this.depth + 1 >= MAX_DEPTH) {
				throw new IllegalStateException("GUI tint scope is too deeply nested");
			}
			int previous = this.depth++;
			this.red[this.depth] = this.red[previous] * Math.clamp(red, 0.0F, 1.0F);
			this.green[this.depth] =
					this.green[previous] * Math.clamp(green, 0.0F, 1.0F);
			this.blue[this.depth] =
					this.blue[previous] * Math.clamp(blue, 0.0F, 1.0F);
			this.alpha[this.depth] =
					this.alpha[previous] * Math.clamp(alpha, 0.0F, 1.0F);
		}

		private void pop() {
			if (this.depth == 0) {
				throw new IllegalStateException("GUI tint scope is unbalanced");
			}
			this.depth--;
		}
	}
}
