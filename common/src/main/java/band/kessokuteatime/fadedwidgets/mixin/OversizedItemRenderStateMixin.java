package band.kessokuteatime.fadedwidgets.mixin;

import band.kessokuteatime.fadedwidgets.render.OpacityRenderState;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import net.minecraft.client.renderer.state.gui.pip.OversizedItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(OversizedItemRenderState.class)
public abstract class OversizedItemRenderStateMixin implements OpacityRenderState {
	@Shadow
	public abstract GuiItemRenderState guiItemRenderState();

	@Override
	public float fadedWidgets$opacity() {
		return ((OpacityRenderState) (Object) this.guiItemRenderState())
				.fadedWidgets$opacity();
	}
}
