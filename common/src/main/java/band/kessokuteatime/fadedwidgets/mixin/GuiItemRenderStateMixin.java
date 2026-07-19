package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.GuiTint;
import band.kessokuteatime.fadedwidgets.render.OpacityRenderState;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import org.joml.Matrix3x2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiItemRenderState.class)
public abstract class GuiItemRenderStateMixin implements OpacityRenderState {
	@Unique
	private float fadedWidgets$opacity;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void fadedWidgets$captureOpacity(
			Matrix3x2f pose,
			TrackingItemStackRenderState itemStackRenderState,
			int x,
			int y,
			ScreenRectangle scissorArea,
			CallbackInfo callback
	) {
		this.fadedWidgets$opacity = GuiTint.opacity();
	}

	@Override
	public float fadedWidgets$opacity() {
		return this.fadedWidgets$opacity;
	}
}
