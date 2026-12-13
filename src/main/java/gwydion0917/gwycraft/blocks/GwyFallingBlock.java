package gwydion0917.gwycraft.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

/**
 * Colored falling block (sand, glowy sand). Extends vanilla FallingBlock.
 * 1.20.3+: FallingBlock is abstract over codec(), so a simple codec is required.
 */
public class GwyFallingBlock extends FallingBlock {

    public static final MapCodec<GwyFallingBlock> CODEC = simpleCodec(GwyFallingBlock::new);

    public GwyFallingBlock(Properties props) {
        super(props);
    }

    @Override
    protected MapCodec<? extends FallingBlock> codec() {
        return CODEC;
    }

    /** Falling-dust particle color; FallingBlock made this abstract in 1.21.2. Opaque black = old default. */
    @Override
    public int getDustColor(BlockState state, BlockGetter level, BlockPos pos) {
        return 0xFF000000;
    }

    @Override
    public MapColor defaultMapColor() {
        return MapColor.SAND;
    }
}
