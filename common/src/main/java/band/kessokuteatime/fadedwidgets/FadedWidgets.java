package band.kessokuteatime.fadedwidgets;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.BooleanSupplier;

public final class FadedWidgets {
	public static final String ID = "fadedwidgets";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);
	private static final double DURATION_SECONDS = 0.4;

	private static BooleanSupplier verticalHotbar = () -> false;
	private static boolean initialized;
	private static boolean targetHidden;
	private static double progress;
	private static long lastUpdateNanos = Util.getNanos();

	private FadedWidgets() {
	}

	public static void init() {
		lastUpdateNanos = Util.getNanos();
	}

	public static void initialize(boolean hidden) {
		initialized = true;
		targetHidden = hidden;
		progress = hidden ? 1.0 : 0.0;
		lastUpdateNanos = Util.getNanos();
	}

	public static void toggle() {
		update();
		targetHidden = !targetHidden;
		lastUpdateNanos = Util.getNanos();
	}

	public static void update() {
		long now = Util.getNanos();
		if (!initialized) {
			lastUpdateNanos = now;
			return;
		}

		double elapsedSeconds = Math.max(0L, now - lastUpdateNanos) / 1_000_000_000.0;
		lastUpdateNanos = now;
		double direction = targetHidden ? 1.0 : -1.0;
		progress = Math.clamp(progress + direction * elapsedSeconds / DURATION_SECONDS, 0.0, 1.0);
	}

	public static boolean targetHidden() {
		return targetHidden;
	}

	public static boolean shouldCommitHidden() {
		update();
		return targetHidden && progress >= 1.0;
	}

	public static float fading() {
		update();
		return (float) (0.5 - 0.5 * Math.cos(Math.PI * progress));
	}

	public static float opacity() {
		return 1.0F - fading();
	}

	public static float shift() {
		return 24.0F * fading();
	}

	public static void installVerticality(BooleanSupplier orientation) {
		verticalHotbar = orientation;
	}

	public static void withHotbarFade(
			GuiGraphicsExtractor graphics,
			Runnable action
	) {
		float distance = shift();
		boolean vertical = verticalHotbar.getAsBoolean();
		withFade(
				graphics,
				vertical ? -distance : 0.0F,
				vertical ? 0.0F : distance,
				Tint.ALPHA,
				action
		);
	}

	public static void withFade(
			GuiGraphicsExtractor graphics,
			float shiftX,
			float shiftY,
			Tint tint,
			Runnable action
	) {
		graphics.pose().pushMatrix();
		graphics.pose().translateLocal(shiftX, shiftY);
		switch (tint) {
			case ALPHA -> GuiTint.pushAlpha(opacity());
			case COLOR -> GuiTint.pushColor(opacity());
			case RGB -> GuiTint.pushRgb(opacity());
			case NONE -> GuiTint.push();
		}
		try {
			action.run();
		} finally {
			GuiTint.pop();
			graphics.pose().popMatrix();
		}
	}

	public enum Tint {
		NONE,
		ALPHA,
		COLOR,
		RGB
	}
}
