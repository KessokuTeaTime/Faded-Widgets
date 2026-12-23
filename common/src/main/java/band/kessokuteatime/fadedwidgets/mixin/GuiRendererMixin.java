package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.GuiTint;
import band.kessokuteatime.fadedwidgets.render.OpacityRenderState;
import net.minecraft.client.gui.render.GuiItemAtlas;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin {
	@Unique
	private float fadedWidgets$itemOpacity = 1.0F;

	@Inject(method = "submitBlitFromItemAtlas", at = @At("HEAD"))
	private void fadedWidgets$captureItemOpacity(
			GuiItemRenderState item,
			GuiItemAtlas.SlotView slot,
			CallbackInfo callback
	) {
		this.fadedWidgets$itemOpacity =
				((OpacityRenderState) (Object) item).fadedWidgets$opacity();
	}

	@ModifyArg(
			method = "submitBlitFromItemAtlas",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
			),
			index = 11
	)
	private int fadedWidgets$fadeItem(int color) {
		return GuiTint.applyPremultiplied(color, this.fadedWidgets$itemOpacity);
	}
}
