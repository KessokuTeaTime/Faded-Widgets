package band.kessokuteatime.fadedwidgets.neoforge;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import band.kessokuteatime.fadedwidgets.VerticalityCompatibility;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;

@Mod(value = FadedWidgets.ID, dist = Dist.CLIENT)
public final class FadedWidgetsNeoForge {
	public FadedWidgetsNeoForge() {
		FadedWidgets.init();
		if (ModList.get().isLoaded("verticality")) {
			VerticalityCompatibility.install();
		}
	}
}
