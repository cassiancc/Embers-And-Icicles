package cc.cassian.effects.events;

import cc.cassian.asphodel.Platform;
import cc.cassian.asphodel.events.ResourcePackEvent;
import cc.cassian.effects.EmbersAndIcicles;
import cc.cassian.effects.registry.ModBlocks;
import cc.cassian.effects.registry.ModEffects;
import cc.cassian.effects.registry.ModEntityTypes;
import cc.cassian.effects.registry.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
//? if >26 {
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
//?}
//? if <26.4 {
import cc.cassian.effects.entity.Frostbite;
//?}

public class CommonEvents {
	public static void setup() {
		//? if <26.4 {
		EmbersAndIcicles.EVENTS.modifyCreativeTabs(CreativeModeTabs.BUILDING_BLOCKS, event -> {
			//? if >=26.2 {
			Item packedIceAnchor = Items.SULFUR_BRICK_WALL;
			 //?} else {
			/*Item packedIceAnchor = Items.CUT_RED_SANDSTONE_SLAB;
			*///?}
			if (!Platform.INSTANCE.isModLoaded("windswept")) {
				event.addAfter(packedIceAnchor.getDefaultInstance(), Items.PACKED_ICE);
			}
			event.addAfter(Items.PACKED_ICE,
					ModItems.PACKED_ICE_BRICKS,
					ModItems.PACKED_ICE_BRICK_STAIRS,
					ModItems.PACKED_ICE_BRICK_SLAB,
					ModItems.PACKED_ICE_BRICK_WALL,
					ModItems.CHISELED_PACKED_ICE,
					ModItems.SNOW_BRICKS,
					ModItems.SNOW_BRICK_STAIRS,
					ModItems.SNOW_BRICK_SLAB,
					ModItems.SNOW_BRICK_WALL,
					Items.CALCITE,
					ModItems.CALCITE_PILLAR,
					ModItems.CALCITE_STAIRS,
					ModItems.CALCITE_SLAB,
					ModItems.CALCITE_WALL,
					ModItems.POLISHED_CALCITE,
					ModItems.POLISHED_CALCITE_STAIRS,
					ModItems.POLISHED_CALCITE_SLAB,
					ModItems.POLISHED_CALCITE_WALL,
					ModItems.POLISHED_CALCITE_BRICKS,
					ModItems.POLISHED_CALCITE_BRICK_STAIRS,
					ModItems.POLISHED_CALCITE_BRICK_SLAB,
					ModItems.POLISHED_CALCITE_BRICK_WALL);
		});
		EmbersAndIcicles.EVENTS.modifyCreativeTabs(CreativeModeTabs.INGREDIENTS, event -> {
			event.addAfter(Items.SNOWBALL, ModItems.ICE_BALL);
		});
		EmbersAndIcicles.EVENTS.modifyCreativeTabs(CreativeModeTabs.COMBAT, event -> {
			event.addAfter(Items.SNOWBALL, ModItems.ICE_BALL);
		});
		EmbersAndIcicles.EVENTS.modifyCreativeTabs(CreativeModeTabs.NATURAL_BLOCKS, event -> {
			event.addAfter(Items.BLUE_ICE,
					ModItems.BRITTLE_ICE, ModItems.ICICLE, ModItems.ICE_CRYSTAL);
		});
		EmbersAndIcicles.EVENTS.modifyCreativeTabs(CreativeModeTabs.SPAWN_EGGS, event -> {
			event.addAfter(Items.DROWNED_SPAWN_EGG, ModItems.FROSTBITE_SPAWN_EGG);
		});
		EmbersAndIcicles.EVENTS.modifyCreativeTabs(CreativeModeTabs.TOOLS_AND_UTILITIES, event -> {
			event.add(ModItems.MUSIC_DISC_FLURRY);
		});
		//?}
		EmbersAndIcicles.EVENTS.modifyCreativeTabs(CreativeModeTabs.NATURAL_BLOCKS, event->{
			event.add(ModBlocks.FROSTED_GLASS);
			event.add(ModBlocks.FROSTED_GLASS_PANE);
		});
		if (EmbersAndIcicles.CONFIG.edibleIcicles)
			EmbersAndIcicles.EVENTS.modifyDefaultComponents(ModItems.ICICLE, (defaultComponentAccess
			) -> {
				var builder = defaultComponentAccess.builder();
				MobEffectInstance effect = new MobEffectInstance(ModEffects.FREEZING, 2400);
				//? if >26
				builder.set(DataComponents.CONSUMABLE, Consumable.builder().onConsume(new ApplyStatusEffectsConsumeEffect(effect)).build());
				//? if <26
				//builder.set(DataComponents.FOOD, new FoodProperties.Builder().effect(effect, 1).build());
			});
		//? if <26.4 {
		EmbersAndIcicles.EVENTS.registerAttributeSupplier(ModEntityTypes.FROSTBITE, Frostbite.createAttributes().build());
		//?}
		if (EmbersAndIcicles.CONFIG.betterIgloos)
			EmbersAndIcicles.EVENTS.registerDataPack(EmbersAndIcicles.of("better_igloos"),  Component.literal("Better Igloos"), ResourcePackEvent.ActivationType.ALWAYS_ENABLED);
	}
}
