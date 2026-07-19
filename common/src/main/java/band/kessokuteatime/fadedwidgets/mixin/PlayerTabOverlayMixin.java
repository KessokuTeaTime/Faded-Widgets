package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
	@WrapMethod(method = "extractRenderState")
	private void fadedWidgets$slidePlayerList(
			GuiGraphicsExtractor graphics,
			int width,
			Scoreboard scoreboard,
			Objective objective,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				-graphics.guiHeight() * FadedWidgets.fading(),
				FadedWidgets.Tint.NONE,
				() -> original.call(graphics, width, scoreboard, objective)
		);
	}
}
