package band.kessokuteatime.itfollows.mixin;

import band.kessokuteatime.itfollows.GuiScaleButtonMarker;
import band.kessokuteatime.itfollows.ItFollows;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.CycleButton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CycleButton.class)
public abstract class CycleButtonMixin implements GuiScaleButtonMarker {
	@Unique
	private boolean itFollows$guiScale;

	@Override
	public void itFollows$markAsGuiScale() {
		itFollows$guiScale = true;
	}

	@Inject(method = "cycleValue", at = @At("TAIL"))
	private void itFollows$followCursor(int amount, CallbackInfo ci) {
		if (itFollows$guiScale) {
			ItFollows.followCursor((AbstractWidget) (Object) this);
		}
	}
}
