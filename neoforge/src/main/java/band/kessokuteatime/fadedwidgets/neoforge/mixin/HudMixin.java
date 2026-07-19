package band.kessokuteatime.fadedwidgets.neoforge.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = Hud.class, priority = 1100)
public abstract class HudMixin {
	@WrapMethod(method = {
			"extractHealthLevel",
			"extractArmorLevel",
			"extractFoodLevel",
			"extractAirLevel"
	})
	private void fadedWidgets$fadePlayerHealth(
			GuiGraphicsExtractor graphics,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				FadedWidgets.shift(),
				FadedWidgets.Tint.ALPHA,
				() -> original.call(graphics)
		);
	}
}
