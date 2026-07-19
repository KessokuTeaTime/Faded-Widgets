package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(SpectatorGui.class)
public abstract class SpectatorGuiMixin {
	@WrapMethod(method = "extractHotbar")
	private void fadedWidgets$fadeSpectatorHotbar(
			GuiGraphicsExtractor graphics,
			Operation<Void> original
	) {
		FadedWidgets.withHotbarFade(
				graphics,
				() -> original.call(graphics)
		);
	}
}
