//? neoforge {
/*package cc.cassian.effects.neoforge;

import cc.cassian.effects.EmbersAndIcicles;
import cc.cassian.effects.events.CommonEvents;
import cc.cassian.effects.registry.ModEffects;
import cc.cassian.effects.registry.ModItems;
import cc.cassian.effects.registry.ModPotions;
import cc.cassian.effects.util.BrewingMix;
import cc.cassian.effects.util.LootModifications;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.*;
import net.neoforged.neoforge.registries.RegisterEvent;
//? if <26.4 {
import cc.cassian.effects.backport.FrozenCaves;
import cc.cassian.effects.entity.Frostbite;
import cc.cassian.effects.registry.ModEntityTypes;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
//?}
//? if <26.3 {
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
//?}
//? if <26 {
/^import net.neoforged.neoforge.event.village.WandererTradesEvent;
^///?}

@EventBusSubscriber
public class NeoForgeEntrypoint {
	@SubscribeEvent
	public static void register(RegisterEvent event) {
		if (event.getRegistryKey().equals(Registries.BLOCK)) {
			EmbersAndIcicles.onInitialize();
		}
	}

	@SubscribeEvent
	public static void registerLootTableModifications(LootTableLoadEvent event) {
		LootModifications.modify(event.getKey(), event.getTable(), event.getRegistries());
	}

	//? if <26.3 {
	@SubscribeEvent
	public static void register(RegisterBrewingRecipesEvent event) {
		for (BrewingMix addMix : BrewingMix.addMixes()) {
			if (addMix.base().isEmpty()) {
				event.getBuilder().addStartMix(addMix.reagent(), addMix.output());
			} else {
				event.getBuilder().addMix(addMix.base().get(), addMix.reagent(), addMix.output());
			}
		}
	}
	//?}

	//? if <26.4 {
	@SubscribeEvent
	public static void createAttributes(EntityAttributeCreationEvent event) {
		event.put(ModEntityTypes.FROSTBITE, Frostbite.createAttributes().build());
	}

	@SubscribeEvent
	public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
		event.register(ModEntityTypes.FROSTBITE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				ModEntityTypes::checkColdVariantSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}

	@SubscribeEvent
	public static void registerSpawnPlacements(ModifyDefaultComponentsEvent event) {
		if (EmbersAndIcicles.CONFIG.edibleIcicles)
			event.modify(ModItems.ICICLE, (builder, provider, item) -> CommonEvents.modifyIcicle(builder));
	}

	@SubscribeEvent
	public static void registerSpawnPlacements(AddPackFindersEvent event) {
		if (EmbersAndIcicles.CONFIG.betterIgloos) {
			event.addPackFinders(EmbersAndIcicles.of("resourcepacks/better_igloos"), PackType.SERVER_DATA, Component.literal("Better Igloos"), PackSource.BUILT_IN, true, Pack.Position.TOP);
		}
	}

	//? if <26 {
	/^@SubscribeEvent
	public static void addWanderingTrades(WandererTradesEvent event) {
		event.getGenericTrades().addAll(FrozenCaves.wanderingTraderTrades());
	}
	^///?}
	//?}
}
*///?}
