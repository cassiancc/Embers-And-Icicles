//? if <26.4 {
package cc.cassian.effects.mixin.backport;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.parrot.Parrot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(Parrot.class)
public interface ParrotAccessor {
	@Accessor("MOB_SOUND_MAP")
	static Map<EntityType<?>, SoundEvent> embers$getMobSoundMap() {
		throw new AssertionError();
	}
}
//?}
