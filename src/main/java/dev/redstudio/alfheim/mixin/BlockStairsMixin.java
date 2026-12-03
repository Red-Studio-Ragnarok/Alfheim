package dev.redstudio.alfheim.mixin;

import dev.redstudio.alfheim.api.ILitBlock;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import org.spongepowered.asm.mixin.*;

import static net.minecraft.block.BlockStairs.EnumHalf.TOP;

/// @author Luna Mira Lage (Desoroxxx)
/// @since 1.0
@Mixin(BlockStairs.class)
public abstract class BlockStairsMixin extends BlockMixin implements ILitBlock {

	@Shadow @Final public static PropertyDirection FACING;
	@Shadow @Final public static PropertyEnum<BlockStairs.EnumHalf> HALF;

	@Override
	public boolean alfheim$useNeighborBrightness(final IBlockState blockState, final EnumFacing facing, final IBlockAccess blockAccess, final BlockPos blockPos) {
		return facing == (blockState.getValue(HALF) == TOP ? EnumFacing.DOWN : EnumFacing.UP) || facing == blockState.getValue(FACING).getOpposite();
	}
}
