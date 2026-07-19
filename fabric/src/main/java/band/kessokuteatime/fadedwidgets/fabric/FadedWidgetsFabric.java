package band.kessokuteatime.fadedwidgets.fabric;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import band.kessokuteatime.fadedwidgets.VerticalityCompatibility;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class FadedWidgetsFabric implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		FadedWidgets.init();
		if (FabricLoader.getInstance().isModLoaded("verticality")) {
			VerticalityCompatibility.install();
		}
	}
}
