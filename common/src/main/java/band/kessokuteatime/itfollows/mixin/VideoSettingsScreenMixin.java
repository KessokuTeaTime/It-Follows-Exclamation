package band.kessokuteatime.itfollows.mixin;

import band.kessokuteatime.itfollows.GuiScaleButtonMarker;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VideoSettingsScreen.class)
public abstract class VideoSettingsScreenMixin extends OptionsSubScreen {
	protected VideoSettingsScreenMixin(Screen lastScreen, Options options, Component title) {
		super(lastScreen, options, title);
	}

	@Inject(method = "addOptions", at = @At("RETURN"))
	private void itFollows$markGuiScaleButton(CallbackInfo ci) {
		AbstractWidget widget = list.findOption(options.guiScale());
		if (widget instanceof GuiScaleButtonMarker marker) {
			marker.itFollows$markAsGuiScale();
		}
	}
}
