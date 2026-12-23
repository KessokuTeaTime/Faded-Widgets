package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.GuiTint;
import band.kessokuteatime.fadedwidgets.render.OpacityRenderState;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PictureInPictureRenderer.class)
public abstract class PictureInPictureRendererMixin {
	@Unique
	private float fadedWidgets$pictureOpacity = 1.0F;

	@Inject(method = "blitTexture", at = @At("HEAD"))
	private void fadedWidgets$capturePictureOpacity(
			PictureInPictureRenderState state,
			GuiRenderState renderState,
			CallbackInfo callback
	) {
		this.fadedWidgets$pictureOpacity = state instanceof OpacityRenderState opacity
				? opacity.fadedWidgets$opacity()
				: 1.0F;
	}

	@ModifyArg(
			method = "blitTexture",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
			),
			index = 11
	)
	private int fadedWidgets$fadePicture(int color) {
		return GuiTint.applyPremultiplied(color, this.fadedWidgets$pictureOpacity);
	}
}
