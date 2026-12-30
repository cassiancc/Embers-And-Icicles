//? fabric {
package cc.cassian.effects.fabric;

import cc.cassian.effects.EmbersAndIcicles;
import cc.cassian.effects.events.CommonEvents;
import cc.cassian.effects.registry.ModEffects;
import cc.cassian.effects.registry.ModItems;
import cc.cassian.effects.util.BrewingMix;
import cc.cassian.effects.util.LootModifications;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
//? if >26 {
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import static net.fabricmc.fabric.api.resource.v1.pack.PackActivationType.ALWAYS_ENABLED;
//?} else {
/*import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import static net.fabricmc.fabric.api.resource.ResourcePackActivationType.ALWAYS_ENABLED;
*///?}
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
//? if >26.1.2 {
import net.fabricmc.fabric.api.advancement.v1.AdvancementEvents;
import net.minecraft.advancements.predicates.MobEffectsPredicate;
import net.minecraft.advancements.triggers.EffectsChangedTrigger;
//?}
//? if <26.3 && >26 {
/*import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
*///?}
//? if <26.4 {
import cc.cassian.effects.backport.FrozenCaves;
import cc.cassian.effects.entity.Frostbite;
import cc.cassian.effects.mixin.backport.SpawnPlacementsInvoker;
import cc.cassian.effects.registry.ModEntityTypes;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
//~ if >=26.2 'EntityType;'->'EntityTypes;'
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
//?}

public class FabricEntrypoint implements ModInitializer {
	@Override
	public void onInitialize() {

 		EmbersAndIcicles.onInitialize();
		//? if >26.1.2 {
		AdvancementEvents.MODIFY.register((identifier, builder, advancementSource, provider) -> {
			String name = "embers_and_icicles";
			if (identifier.getNamespace().equals("minecraft") && (identifier.getPath().equals("nether/all_potions") || identifier.getPath().equals("nether/all_effects"))) {
				builder.addCriterion(name, EffectsChangedTrigger.TriggerInstance.hasEffects(
								MobEffectsPredicate.Builder.effects()
										//? if <26.4
										.and(ModEffects.FREEZING)
										.and(ModEffects.BURNING)
						)
				);
				builder.requireCriterion(name);
			}
		});
		//?}
		//? if <26.3 && >26 {
		/*FabricPotionBrewingBuilder.BUILD.register(builder -> {
			for (BrewingMix addMix : BrewingMix.addMixes()) {
				if (addMix.base().isEmpty()) {
					builder.addStartMix(addMix.reagent(), addMix.output());
				} else {
					builder.addMix(addMix.base().get(), addMix.reagent(), addMix.output());
				}
			}
		});
		*///?}
		//? if =1.21.1 {
		/*FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			for (BrewingMix addMix : BrewingMix.addMixes()) {
				if (addMix.base().isEmpty()) {
					builder.addStartMix(addMix.reagent(), addMix.output());
				} else {
					builder.addMix(addMix.base().get(), addMix.reagent(), addMix.output());
				}
			}
		});
		*///?}


		LootTableEvents.MODIFY.register((key, builder1, source, provider) -> {
			if (source.isBuiltin())
				LootModifications.modify(key, builder1, provider);
		});

		DefaultItemComponentEvents.MODIFY.register(context -> {
			if (EmbersAndIcicles.CONFIG.iceCubes) {
				context.modify(ModItems.ICE_BALL, (builder -> {
					builder.set(DataComponents.ITEM_NAME, Component.translatable("item.embers_and_icicles.ice_cube"));
				}));
			}
		});

		//? if <26.4 {
		registerFrozenCaves();
		//?}
		if (EmbersAndIcicles.CONFIG.edibleIcicles) {
			DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
				modifyContext.modify(ModItems.ICICLE, CommonEvents::modifyIcicle);
			});
		}
		if (EmbersAndIcicles.CONFIG.betterIgloos) {
			//~ if >26 'ResourceManagerHelper.registerBuiltinResourcePack'-> 'ResourceLoader.registerBuiltinPack'
			ResourceLoader.registerBuiltinPack(EmbersAndIcicles.of("better_igloos"), FabricLoader.getInstance().getModContainer(EmbersAndIcicles.MOD_ID).orElseThrow(), ALWAYS_ENABLED);
		}
	}

	//? if <26.4 {
	@SuppressWarnings("all")
	private static void registerFrozenCaves() {
		FabricDefaultAttributeRegistry.register(ModEntityTypes.FROSTBITE, Frostbite.createAttributes());
		SpawnPlacementsInvoker.embers$register(ModEntityTypes.FROSTBITE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				ModEntityTypes::checkColdVariantSpawnRules);
		FrozenCaves.FROSTBITE_SPAWNS.forEach((biome, weight) ->
				BiomeModifications.addSpawn(BiomeSelectors.includeByKey(biome), MobCategory.MONSTER, ModEntityTypes.FROSTBITE, weight, 4, 4));
		//~ if >=26.2 'EntityType.'->'EntityTypes.'
		BiomeModifications.addSpawn(BiomeSelectors.includeByKey(FrozenCaves.STRAY_SPAWNS), MobCategory.MONSTER, EntityTypes.STRAY, FrozenCaves.STRAY_SPAWN_WEIGHT, 4, 4);

		//? if <26
		//TradeOfferHelper.registerWanderingTraderOffers(1, factories -> factories.addAll(FrozenCaves.wanderingTraderTrades()));
	}
	//?}
}
//?}
