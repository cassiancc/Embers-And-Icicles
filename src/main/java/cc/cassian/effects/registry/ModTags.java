package cc.cassian.effects.registry;

import cc.cassian.effects.EmbersAndIcicles;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
	public static final TagKey<Block> SPELEOTHEMS = block("speleothems");
	public static final TagKey<Block> MELTS_ICICLE_ABOVE = block("melts_icicle_above");
	public static final TagKey<Block> ICE_CAVE_ORE_REPLACEABLES = block("ice_cave_ore_replaceables");
	public static final TagKey<Block> ICE_CREVASSE_REPLACEABLES = block("ice_crevasse_replaceables");
	public static final TagKey<Block> TRIGGERS_AMBIENT_ICE_CRYSTAL_SOUNDS = block("triggers_ambient_ice_crystal_sounds");

	public static final TagKey<Item> FROSTBITE_PREFERRED_WEAPONS = item("frostbite_preferred_weapons");
	public static final TagKey<Item> KNOCKS_BACK_PLAYERS_EVEN_WITH_ZERO_DAMAGE = item("knocks_back_players_even_with_zero_damage");

	public static final TagKey<EntityType<?>> DOES_NOT_BREAK_BRITTLE_ICE = entity("does_not_break_brittle_ice");

	public static final TagKey<Biome> SPAWNS_COLD_VARIANTS_UNDERGROUND = biome("spawns_cold_variants_underground");

	public static final TagKey<Potion> AFFECTS_BLOCKS = potion("affects_blocks");
	public static final TagKey<Potion> FREEZES_BLOCKS = potion("freezes_blocks");
	public static final TagKey<Potion> BURNS_BLOCKS = potion("burns_blocks");

	private static TagKey<Block> block(String name) {
		return TagKey.create(Registries.BLOCK, EmbersAndIcicles.of(name));
	}

	private static TagKey<Item> item(String name) {
		return TagKey.create(Registries.ITEM, EmbersAndIcicles.of(name));
	}

	private static TagKey<EntityType<?>> entity(String name) {
		return TagKey.create(Registries.ENTITY_TYPE, EmbersAndIcicles.of(name));
	}

	private static TagKey<Biome> biome(String name) {
		return TagKey.create(Registries.BIOME, EmbersAndIcicles.of(name));
	}

	private static TagKey<Potion> potion(String name) {
		return TagKey.create(Registries.POTION, EmbersAndIcicles.of(name));
	}

}
