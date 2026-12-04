package cc.cassian.effects.util;

import cc.cassian.effects.EmbersAndIcicles;
import cc.cassian.effects.references.ModPotionIds;
import cc.cassian.effects.registry.ModTags;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import static cc.cassian.effects.registry.ModBlocks.*;
import static net.minecraft.world.level.block.Blocks.*;

public class FrostyLogic {
	public static void freeze(BlockState state, ServerLevel level, BlockPos pos) {
		if (level.isClientSide()) return;

		if (isFrozenEnvironment(level, pos) && level.getRandom().nextFloat() <= 0.1F) {
			level.setBlock(pos, FROSTED.get(state.getBlock()).withPropertiesOf(state).trySetValue(BlockStateProperties.PERSISTENT, false), Block.UPDATE_ALL);
		}
	}

	public static void unFreeze(BlockState state, ServerLevel level, BlockPos pos) {
		if (level.isClientSide()) return;

		if (isUnFrozenEnvironment(level, pos) && level.getRandom().nextFloat() <= 0.1F) {
			level.setBlock(pos, UNFROSTED.get(state.getBlock()).withPropertiesOf(state), Block.UPDATE_ALL);
		}
	}

	private static boolean isFrozenEnvironment(ServerLevel level, BlockPos pos) {
		//~ if <26 'level.isDarkOutside'->'level.isNight'
		return level.isDarkOutside() && level.isRaining() && level.getBiome(pos).value().coldEnoughToSnow(pos
				//? if >26
				, level.getSeaLevel()
		);
	}

	private static boolean isUnFrozenEnvironment(ServerLevel level, BlockPos pos) {
		return level.getBrightness(LightLayer.SKY, pos) > 7 || level.getBrightness(LightLayer.BLOCK, pos) > 7;
	}

	public static boolean canFreeze(BlockState state) {
		return EmbersAndIcicles.CONFIG.frostedBlocks && FROSTED.containsKey(state.getBlock());
	}

	public static boolean canUnFreeze(BlockState state) {
		return EmbersAndIcicles.CONFIG.frostedBlocks && UNFROSTED.containsKey(state.getBlock());
	}

	public static void affectBlocksWithPotion(Level level, ItemStack potionItem, HitResult hitResult) {
		if (level.isClientSide()) return;
		Optional<Holder<Potion>> optionalPotion = potionItem.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).potion();
		if (optionalPotion.isPresent() && (optionalPotion.orElseThrow().is(ModTags.AFFECTS_BLOCKS))) {
			BlockPos hitLocation = BlockPos.containing(hitResult.getLocation());
			BlockPos.betweenClosedStream(new AABB(hitLocation).inflate(2)).forEach(pos -> {
				var state = level.getBlockState(pos);
				var potion = optionalPotion.orElseThrow();
				if (potion.is(ModTags.FREEZES_BLOCKS) && FrostyLogic.canFreeze(state)) {
					level.setBlock(pos, FROSTED.get(state.getBlock()).withPropertiesOf(state), Block.UPDATE_ALL);
				}
				if (potion.is(ModTags.BURNS_BLOCKS) && FrostyLogic.canUnFreeze(state)) {
					level.setBlock(pos, UNFROSTED.get(state.getBlock()).withPropertiesOf(state), Block.UPDATE_ALL);
				}
			});
		}
	}

	public static final BiMap<Block, Block> FROSTED = ImmutableBiMap.<Block, Block>builder()
			.put(GLASS, FROSTED_GLASS)
			.put(GLASS_PANE, FROSTED_GLASS_PANE)
			.put(WATER, FROSTED_ICE)
			.build();
	public static final BiMap<Block, Block> UNFROSTED = FROSTED.inverse();
}
