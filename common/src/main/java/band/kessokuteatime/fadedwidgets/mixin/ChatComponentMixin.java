package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ChatComponent.class)
public abstract class ChatComponentMixin {
	@WrapMethod(method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;IIILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;Z)V")
	private void fadedWidgets$fadeChat(
			GuiGraphicsExtractor graphics,
			Font font,
			int tickCount,
			int mouseX,
			int mouseY,
			ChatComponent.DisplayMode displayMode,
			boolean focused,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				0.0F,
				FadedWidgets.Tint.ALPHA,
				() -> original.call(
						graphics,
						font,
						tickCount,
						mouseX,
						mouseY,
						displayMode,
						focused
				)
		);
	}
}
