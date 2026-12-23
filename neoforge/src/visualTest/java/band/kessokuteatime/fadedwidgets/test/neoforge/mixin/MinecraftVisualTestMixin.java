package band.kessokuteatime.fadedwidgets.test.neoforge.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.core.SectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;

@Mixin(Minecraft.class)
public abstract class MinecraftVisualTestMixin {
	@Unique
	private int fadedWidgets$phase;
	@Unique
	private volatile boolean fadedWidgets$screenshotSaved;
	@Unique
	private volatile RuntimeException fadedWidgets$screenshotFailure;

	@Inject(method = "tick", at = @At("TAIL"))
	private void fadedWidgets$runVisualTest(CallbackInfo callback) {
		if (!Boolean.getBoolean("fadedwidgets.visualTest")) {
			return;
		}
		if (this.fadedWidgets$screenshotFailure != null) {
			throw this.fadedWidgets$screenshotFailure;
		}

		Minecraft minecraft = (Minecraft) (Object) this;
		if (minecraft.player == null
				|| minecraft.level == null
				|| minecraft.player.tickCount < 100
				|| minecraft.level.getChunk(
						SectionPos.blockToSectionCoord(minecraft.player.getBlockX()),
						SectionPos.blockToSectionCoord(minecraft.player.getBlockZ())
				).isEmpty()) {
			return;
		}

		switch (this.fadedWidgets$phase) {
			case 0 -> this.fadedWidgets$capture(
					minecraft,
					"fadedwidgets-visible.png"
			);
			case 1 -> {
				if (this.fadedWidgets$screenshotSaved) {
					FadedWidgets.toggle();
					if (minecraft.options.hideGui) {
						throw new AssertionError("HUD hid before the fade-out completed");
					}
					this.fadedWidgets$advance();
				}
			}
			case 2 -> {
				if (FadedWidgets.fading() >= 0.45F) {
					this.fadedWidgets$capture(
							minecraft,
							"fadedwidgets-hiding.png"
					);
				}
			}
			case 3 -> {
				if (this.fadedWidgets$screenshotSaved && minecraft.options.hideGui) {
					FadedWidgets.toggle();
					minecraft.options.hideGui = false;
					if (minecraft.options.hideGui) {
						throw new AssertionError("HUD did not unhide before fading in");
					}
					this.fadedWidgets$advance();
				}
			}
			case 4 -> {
				if (FadedWidgets.fading() <= 0.55F) {
					this.fadedWidgets$capture(
							minecraft,
							"fadedwidgets-showing.png"
					);
				}
			}
			case 5 -> {
				if (this.fadedWidgets$screenshotSaved
						&& FadedWidgets.fading() <= 0.001F) {
					this.fadedWidgets$phase++;
					minecraft.stop();
				}
			}
			default -> {
			}
		}
	}

	@Unique
	private void fadedWidgets$capture(Minecraft minecraft, String name) {
		this.fadedWidgets$screenshotSaved = false;
		this.fadedWidgets$phase++;
		File screenshot = new File(new File(minecraft.gameDirectory, "screenshots"), name);
		Screenshot.grab(
				minecraft.gameDirectory,
				name,
				minecraft.getMainRenderTarget(),
				1,
				message -> {
					if (screenshot.isFile()) {
						this.fadedWidgets$screenshotSaved = true;
					} else {
						this.fadedWidgets$screenshotFailure =
								new IllegalStateException("Screenshot was not saved: " + screenshot);
					}
				}
		);
	}

	@Unique
	private void fadedWidgets$advance() {
		this.fadedWidgets$screenshotSaved = false;
		this.fadedWidgets$phase++;
	}
}
