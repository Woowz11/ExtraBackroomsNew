package woowz.ebrn.procedures;

import net.minecraft.client.gui.screens.Screen;

public class ReturnPlayerValueDebugOverlayPressShiftProcedure {
	public static String execute() {
		double n = 0;
		return "\u0417\u0430\u0436\u0430\u0442 \u0448\u0438\u0444\u0442: " + Screen.hasShiftDown();
	}
}
