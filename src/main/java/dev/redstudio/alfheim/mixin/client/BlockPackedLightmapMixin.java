package dev.redstudio.alfheim.mixin.client;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/// Loaded from its own configuration only when Nothirium is absent, because Nothirium overwrites this method with an identical implementation.
///
/// @author Luna Mira Lage (Desoroxxx)
@SideOnly(Side.CLIENT)
@Mixin(Block.class)
public abstract class BlockPackedLightmapMixin {

	/// @reason Part of non-full block lighting fix
	/// @author Luna Mira Lage (Desoroxxx)
	@Overwrite
	public int getPackedLightmapCoords(final IBlockState blockState, final IBlockAccess source, final BlockPos blockPos) {
		return source.getCombinedLight(blockPos, blockState.getLightValue(source, blockPos));
	}
}
