package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.contextualbar.ContextualBarRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, priority = 1100)
public abstract class HudMixin {
	@Shadow
	@Final
	private Minecraft minecraft;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void fadedWidgets$initialize(Minecraft minecraft, CallbackInfo callback) {
		FadedWidgets.initialize(minecraft.options.hideGui);
	}


	@Inject(method = "extractRenderState", at = @At("HEAD"))
	private void fadedWidgets$commitHidden(
			GuiGraphicsExtractor graphics,
			DeltaTracker deltaTracker,
			CallbackInfo callback
	) {
		if (FadedWidgets.shouldCommitHidden()) {
			this.minecraft.options.hideGui = true;
		}
	}

	@WrapMethod(method = "extractItemHotbar")
	private void fadedWidgets$fadeHotbar(
			GuiGraphicsExtractor graphics,
			DeltaTracker deltaTracker,
			Operation<Void> original
	) {
		FadedWidgets.withHotbarFade(
				graphics,
				() -> original.call(graphics, deltaTracker)
		);
	}

	@WrapMethod(method = "extractVehicleHealth")
	private void fadedWidgets$fadeVehicleHealth(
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

	@WrapMethod(method = "extractCrosshair")
	private void fadedWidgets$fadeCrosshair(
			GuiGraphicsExtractor graphics,
			DeltaTracker deltaTracker,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				0.0F,
				FadedWidgets.Tint.COLOR,
				() -> original.call(graphics, deltaTracker)
		);
	}

	@WrapMethod(method = "extractVignette")
	private void fadedWidgets$fadeVignette(
			GuiGraphicsExtractor graphics,
			Entity entity,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				0.0F,
				FadedWidgets.Tint.RGB,
				() -> original.call(graphics, entity)
		);
	}

	@WrapOperation(
			method = {
					"extractHotbarAndDecorations",
					"extractContextualInfoBarBackground"
			},
			at = @At(
					value = "INVOKE",
				target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;extractBackground(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
			)
	)
	private void fadedWidgets$fadeContextualBarBackground(
			ContextualBarRenderer bar,
			GuiGraphicsExtractor graphics,
			DeltaTracker deltaTracker,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				FadedWidgets.shift(),
				FadedWidgets.Tint.ALPHA,
				() -> original.call(bar, graphics, deltaTracker)
		);
	}

	@WrapOperation(
			method = {
					"extractHotbarAndDecorations",
					"extractContextualInfoBar"
			},
			at = @At(
					value = "INVOKE",
				target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
			)
	)
	private void fadedWidgets$fadeContextualBarContents(
			ContextualBarRenderer bar,
			GuiGraphicsExtractor graphics,
			DeltaTracker deltaTracker,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				FadedWidgets.shift(),
				FadedWidgets.Tint.ALPHA,
				() -> original.call(bar, graphics, deltaTracker)
		);
	}

	@WrapOperation(
			method = {
					"extractHotbarAndDecorations",
					"extractExperienceLevel"
			},
			at = @At(
					value = "INVOKE",
				target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;extractExperienceLevel(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;I)V"
			)
	)
	private void fadedWidgets$fadeExperienceLevel(
			GuiGraphicsExtractor graphics,
			Font font,
			int level,
			Operation<Void> original
	) {
		FadedWidgets.withFade(
				graphics,
				0.0F,
				FadedWidgets.shift(),
				FadedWidgets.Tint.ALPHA,
				() -> original.call(graphics, font, level)
		);
	}
}
