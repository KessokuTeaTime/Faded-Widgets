package band.kessokuteatime.fadedwidgets.test;

import band.kessokuteatime.fadedwidgets.FadedWidgets;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;

public final class FadedWidgetsVisualTest implements FabricClientGameTest {
	@Override
	public void runTest(ClientGameTestContext context) {
		context.getInput().resizeWindow(1280, 720);
		context.runOnClient(minecraft -> {
			minecraft.options.guiScale().set(2);
			minecraft.options.renderDistance().set(2);
		});

		try (TestSingleplayerContext singleplayer = context.worldBuilder().create()) {
			singleplayer.getClientLevel().waitForChunksRender();
			context.waitTicks(10);
			context.takeScreenshot("fadedwidgets-visible");

			context.runOnClient(minecraft -> {
				FadedWidgets.toggle();
				if (minecraft.options.hideGui) {
					throw new AssertionError("HUD hid before the fade-out completed");
				}
			});
			context.waitFor(minecraft -> FadedWidgets.fading() >= 0.45F);
			context.takeScreenshot("fadedwidgets-hiding");
			context.waitFor(minecraft -> minecraft.options.hideGui);

			context.runOnClient(minecraft -> {
				FadedWidgets.toggle();
				minecraft.options.hideGui = false;
				if (minecraft.options.hideGui) {
					throw new AssertionError("HUD did not unhide before fading in");
				}
			});
			context.waitFor(minecraft -> FadedWidgets.fading() <= 0.55F);
			context.takeScreenshot("fadedwidgets-showing");
			context.waitFor(minecraft -> FadedWidgets.fading() <= 0.001F);
		}
	}
}
