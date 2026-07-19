package band.kessokuteatime.fadedwidgets;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandleProxies;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.function.BooleanSupplier;

public final class VerticalityCompatibility {
	private static final String API_CLASS =
			"band.kessokuteatime.verticality.VerticalityApi";

	private VerticalityCompatibility() {
	}

	public static void install() {
		try {
			Class<?> api = Class.forName(API_CLASS);
			MethodHandle isVertical = MethodHandles.publicLookup().findStatic(
					api,
					"isVertical",
					MethodType.methodType(boolean.class)
			);
			BooleanSupplier orientation = (BooleanSupplier)
					MethodHandleProxies.asInterfaceInstance(BooleanSupplier.class, isVertical);
			FadedWidgets.installVerticality(orientation);
		} catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException exception) {
			throw new IllegalStateException("Verticality's compatibility API is unavailable", exception);
		}
	}
}
