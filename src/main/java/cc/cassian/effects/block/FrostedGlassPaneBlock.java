package cc.cassian.effects.block;

import cc.cassian.effects.util.FrostyLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.state.BlockState;

public class FrostedGlassPaneBlock extends IronBarsBlock {
	public FrostedGlassPaneBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return true;
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		FrostyLogic.unFreeze(state, level, pos);
	}
}
