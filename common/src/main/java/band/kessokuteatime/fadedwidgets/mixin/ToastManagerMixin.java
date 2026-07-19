package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.ToastManager;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ToastManager.class)
public abstract class ToastManagerMixin {
	@WrapMethod(method = "extractRenderState")
	private void fadedWidgets$fadeToasts(
			GuiGraphicsExtractor graphics,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				160.0F * FadedWidgets.fading(),
				0.0F,
				FadedWidgets.Tint.ALPHA,
				() -> original.call(graphics)
		);
	}
}
