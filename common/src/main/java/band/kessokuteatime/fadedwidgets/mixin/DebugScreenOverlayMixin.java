package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

@Mixin(DebugScreenOverlay.class)
public abstract class DebugScreenOverlayMixin {
	@WrapMethod(method = "extractLines")
	private void fadedWidgets$slideDebugText(
			GuiGraphicsExtractor graphics,
			List<String> lines,
			boolean rightAligned,
			int offset,
			Operation<Void> original
	) {
		float shift = graphics.guiWidth() * FadedWidgets.fading();
		FadedWidgets.withFade(
				graphics,
				rightAligned ? -shift : shift,
				0.0F,
				FadedWidgets.Tint.NONE,
				() -> original.call(graphics, lines, rightAligned, offset)
		);
	}
}
