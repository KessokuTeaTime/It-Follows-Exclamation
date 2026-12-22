package band.kessokuteatime.itfollows;

import band.kessokuteatime.itfollows.mixin.MouseHandlerAccessor;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;

public final class ItFollows {
	public static final String ID = "itfollows";
	private static Screen followRequestedScreen;

	private ItFollows() {
	}

	public static void requestFollow() {
		followRequestedScreen = Minecraft.getInstance().gui.screen();
	}

	public static void onScreenChange(Screen screen) {
		if (followRequestedScreen != screen) {
			followRequestedScreen = null;
		}
	}

	public static void followIfRequested(AbstractWidget widget) {
		Screen requestedScreen = followRequestedScreen;
		if (requestedScreen == null) {
			return;
		}
		followRequestedScreen = null;
		if (Minecraft.getInstance().gui.screen() == requestedScreen) {
			followCursor(widget);
		}
	}

	public static void followCursor(AbstractWidget widget) {
		Minecraft minecraft = Minecraft.getInstance();
		Window window = minecraft.getWindow();
		double guiX = widget.getX() + widget.getWidth() / 2.0;
		double guiY = widget.getY() + widget.getHeight() / 2.0;
		if (guiX < 0.0 || guiX >= window.getGuiScaledWidth()
				|| guiY < 0.0 || guiY >= window.getGuiScaledHeight()) {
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
