package band.kessokuteatime.itfollows.mixin;

import band.kessokuteatime.itfollows.ItFollows;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
	@Inject(method = "setScreen", at = @At("HEAD"))
	private void itFollows$onScreenChange(Screen screen, CallbackInfo ci) {
		ItFollows.onScreenChange(screen);
	}
}
