package band.kessokuteatime.itfollows.mixin;

import band.kessokuteatime.itfollows.GuiScaleButtonMarker;
import band.kessokuteatime.itfollows.ItFollows;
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

import java.util.Objects;

@Mixin(VideoSettingsScreen.class)
public abstract class VideoSettingsScreenMixin extends OptionsSubScreen {
	protected VideoSettingsScreenMixin(Screen lastScreen, Options options, Component title) {
		super(lastScreen, options, title);
	}

	@Inject(method = "addOptions", at = @At("RETURN"))
	private void itFollows$markGuiScaleButton(CallbackInfo ci) {
		AbstractWidget widget = Objects.requireNonNull(
				list.findOption(options.guiScale()),
				"GUI scale button was not created"
		);
		if (!(widget instanceof GuiScaleButtonMarker marker)) {
			throw new IllegalStateException("GUI scale option is not a cycle button");
		}
		marker.itFollows$markAsGuiScale();
	}
}
