package band.kessokuteatime.itfollows.mixin;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MouseHandler.class)
public interface MouseHandlerAccessor {
	@Accessor("xpos")
	void itFollows$setXPos(double x);

	@Accessor("ypos")
	void itFollows$setYPos(double y);
}
