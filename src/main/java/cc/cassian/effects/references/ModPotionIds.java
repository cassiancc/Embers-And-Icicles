package cc.cassian.effects.references;

import cc.cassian.effects.EmbersAndIcicles;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.alchemy.Potion;
//? if >=26.4
//import net.minecraft.world.item.alchemy.PotionIds;

public class ModPotionIds {
	public static final ResourceKey<Potion> BURNING = register("burning");
	public static final ResourceKey<Potion> LONG_BURNING = register("long_burning");
	//? if <26.4 {
	public static final ResourceKey<Potion> FREEZING = register("freezing");
	public static final ResourceKey<Potion> LONG_FREEZING = register("long_freezing");
	//?} else {
	/*public static final ResourceKey<Potion> FREEZING = PotionIds.FREEZING;
	public static final ResourceKey<Potion> LONG_FREEZING = PotionIds.LONG_FREEZING;
	*///?}

	private static ResourceKey<Potion> register(final String name) {
		return ResourceKey.create(Registries.POTION, EmbersAndIcicles.of(name));
	}
}
