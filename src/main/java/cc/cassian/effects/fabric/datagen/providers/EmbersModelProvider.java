//? fabric {
//~ if <26 'FabricPackOutput'->'FabricDataOutput' {
package cc.cassian.effects.fabric.datagen.providers;

import cc.cassian.effects.EmbersAndIcicles;
import cc.cassian.effects.references.ModBlockItemIds;
import cc.cassian.effects.registry.ModBlocks;
import cc.cassian.effects.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//? if >26 {
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
//?} else {
/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;
*///?}
import net.minecraft.core.registries.BuiltInRegistries;
//~ if >=26.2 'cc.cassian.asphodel'->'net.minecraft'
import net.minecraft.references.BlockItemId;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.List;

import static cc.cassian.effects.registry.ModBlocks.*;

public class EmbersModelProvider extends FabricModelProvider {

	public EmbersModelProvider(FabricPackOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
		blockModelGenerators.createGlassBlocks(ModBlocks.FROSTED_GLASS, ModBlocks.FROSTED_GLASS_PANE);

		//? if <26.4 {
		List.of(PACKED_ICE_BRICKS, PACKED_ICE_BRICK_SLAB, PACKED_ICE_BRICK_STAIRS, SNOW_BRICKS, SNOW_BRICK_SLAB, SNOW_BRICK_STAIRS, CHISELED_PACKED_ICE, CALCITE_STAIRS, CALCITE_PILLAR, CALCITE_SLAB, POLISHED_CALCITE, POLISHED_CALCITE_SLAB, POLISHED_CALCITE_STAIRS, POLISHED_CALCITE_BRICKS, POLISHED_CALCITE_BRICK_SLAB, POLISHED_CALCITE_BRICK_STAIRS).forEach(b->delegateItemModel(blockModelGenerators, b));
		List.of(PACKED_ICE_BRICK_WALL, SNOW_BRICK_WALL, CALCITE_WALL, POLISHED_CALCITE_WALL, POLISHED_CALCITE_BRICK_WALL).forEach(b->delegateItemModel(blockModelGenerators, b, "_inventory"));
		List.of(BRITTLE_ICE).forEach(b->delegateItemModel(blockModelGenerators, b, "_0"));
		//?}
	}

	private static void delegateItemModel(BlockModelGenerators blockModelGenerators, Block blockItem) {
		//~ if >26 'delegateItemModel'->'registerSimpleItemModel'
		blockModelGenerators.registerSimpleItemModel(blockItem, blockItem.asphodel$identifier().withPrefix("block/"));
	}

	private static void delegateItemModel(BlockModelGenerators blockModelGenerators, Block blockItem, String suffix) {
		//~ if >26 'delegateItemModel'->'registerSimpleItemModel'
		blockModelGenerators.registerSimpleItemModel(blockItem, blockItem.asphodel$identifier().withPrefix("block/").withSuffix(suffix));
	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerators) {
		//? if <26.4
		itemModelGenerators.generateFlatItem(ModItems.MUSIC_DISC_FLURRY, ModelTemplates.MUSIC_DISC);
	}
}
//~}
//?}