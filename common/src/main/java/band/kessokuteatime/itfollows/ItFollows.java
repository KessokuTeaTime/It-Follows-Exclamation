package band.kessokuteatime.itfollows;

import band.kessokuteatime.itfollows.mixin.MouseHandlerAccessor;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;

public final class ItFollows {
	public static final String ID = "itfollows";
	private static boolean followRequested;

	private ItFollows() {
	}

	public static void requestFollow() {
		followRequested = true;
	}

	public static void followIfRequested(AbstractWidget widget) {
		if (!followRequested) {
			return;
		}
		followRequested = false;
		followCursor(widget);
	}

	public static void followCursor(AbstractWidget widget) {
		Minecraft minecraft = Minecraft.getInstance();
		Window window = minecraft.getWindow();
		double guiX = widget.getX() + widget.getWidth() / 2.0;
		double guiY = widget.getY() + widget.getHeight() / 2.0;
		if (guiX < 0.0 || guiX > window.getGuiScaledWidth()
				|| guiY < 0.0 || guiY > window.getGuiScaledHeight()) {
			return;
		}

		double cursorX = guiX * window.getScreenWidth() / window.getGuiScaledWidth();
		double cursorY = guiY * window.getScreenHeight() / window.getGuiScaledHeight();
		MouseHandlerAccessor mouse = (MouseHandlerAccessor) minecraft.mouseHandler;
		mouse.itFollows$setXPos(cursorX);
		mouse.itFollows$setYPos(cursorY);
		InputConstants.grabOrReleaseMouse(
				window,
				InputConstants.CURSOR_NORMAL,
				cursorX,
				cursorY
		);
	}
}
