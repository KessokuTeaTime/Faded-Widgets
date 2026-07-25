package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
	@Redirect(
			method = "handleKeybinds",
			at = @At(
					value = "FIELD",
					target = "Lnet/minecraft/client/Options;hideGui:Z",
					opcode = Opcodes.PUTFIELD
			)
	)
	private void fadedWidgets$toggle(Options options, boolean hidden) {
		FadedWidgets.toggle();
		if (!FadedWidgets.targetHidden()) {
			options.hideGui = false;
		}
	}
}
