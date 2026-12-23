package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.GuiTint;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GuiGraphicsExtractor.class)
public abstract class GuiGraphicsExtractorMixin {
	@ModifyVariable(
			method = "innerFill",
			at = @At("HEAD"),
			argsOnly = true,
			index = 7
	)
	private int fadedWidgets$tintFill(int color) {
		return GuiTint.apply(color);
	}

	@ModifyVariable(
			method = "innerFill",
			at = @At("HEAD"),
			argsOnly = true,
			index = 8
	)
	private Integer fadedWidgets$tintGradient(Integer color) {
		return color == null ? null : GuiTint.apply(color);
	}

	@ModifyVariable(
			method = "innerBlit(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Lcom/mojang/renderpearl/api/textures/GpuSampler;IIIIFFFFI)V",
			at = @At("HEAD"),
			argsOnly = true,
			index = 12
	)
	private int fadedWidgets$tintBlit(int color) {
		return GuiTint.apply(color);
	}

	@ModifyVariable(
			method = "innerTiledBlit",
			at = @At("HEAD"),
			argsOnly = true,
			index = 14
	)
	private int fadedWidgets$tintTiledBlit(int color) {
		return GuiTint.apply(color);
	}

	@ModifyVariable(
			method = "text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)V",
			at = @At("HEAD"),
			argsOnly = true,
			index = 5
	)
	private int fadedWidgets$tintText(int color) {
		return GuiTint.apply(color);
	}
}
