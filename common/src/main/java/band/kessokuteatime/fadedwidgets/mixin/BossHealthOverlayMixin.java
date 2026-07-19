package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BossHealthOverlay.class)
public abstract class BossHealthOverlayMixin {
	@WrapMethod(method = "extractRenderState")
	private void fadedWidgets$fadeBossBars(
			GuiGraphicsExtractor graphics,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				0.0F,
				FadedWidgets.Tint.ALPHA,
				() -> original.call(graphics)
		);
	}
}
