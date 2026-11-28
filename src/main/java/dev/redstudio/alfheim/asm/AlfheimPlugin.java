package dev.redstudio.alfheim.asm;

import com.google.common.collect.ImmutableList;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import zone.rong.mixinbooter.Context;
import zone.rong.mixinbooter.IEarlyMixinLoader;
import zone.rong.mixinbooter.IMixinConfigHijacker;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static dev.redstudio.alfheim.ProjectConstants.*;

/// @author Luna Mira Lage (Desoroxxx)
/// @since 1.0
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.TransformerExclusions("dev.redstudio." + ID + ".asm")
public final class AlfheimPlugin implements IFMLLoadingPlugin, IEarlyMixinLoader, IMixinConfigHijacker {

	@Override
	public String[] getASMTransformerClass() {
		return null;
	}

	@Override
	public String getModContainerClass() {
		return null;
	}

	@Override
	public String getSetupClass() {
		return null;
	}

	@Override
	public void injectData(final Map<String, Object> data) {
	}

	@Override
	public String getAccessTransformerClass() {
		return null;
	}

	@Override
	public List<String> getMixinConfigs() {
		return ImmutableList.of("mixins." + ID + ".json", "mixins." + ID + ".lightmap.json");
	}

	@Override
	public boolean shouldMixinConfigQueue(final String mixinConfig) {
		switch (mixinConfig) {
			case "mixins." + ID + ".json":
				return !isCubicChunksInstalled();
			case "mixins." + ID + ".lightmap.json":
				return !isNothiriumInstalled();
			default:
				return true;
		}
	}

	/// Checks if Nothirium is installed.
	///
	/// This runs before mods are loaded, so Loader.isModLoaded cannot be used. The class checked is a plain interface, which loads no Minecraft class early.
	///
	/// Alfheim behaves the same whether or not Nothirium is present: this only chooses which copy of an identical method is applied.
	///
	/// @return True if Nothirium is installed, false otherwise.
	public static boolean isNothiriumInstalled() {
		try {
			Class.forName("meldexun.nothirium.util.function.ObjInt2IntFunction");
		} catch (final ClassNotFoundException ignored) {
			return false;
		}

		return true;
	}

	/// Checks if Cubic Chunks is installed.
	///
	/// @return True if Cubic Chunks is installed, false otherwise.
	public static boolean isCubicChunksInstalled() {
		try {
			Class.forName("io.github.opencubicchunks.cubicchunks.core.asm.CubicChunksCoreContainer");
		} catch (final ClassNotFoundException ignored) {
			return false;
		}

		LOGGER.warn("Cubic Chunks was detected, it uses it's own lighting engine, {} will not load", NAME);
		return true;
	}

	@Override
	public Set<String> getHijackedMixinConfigs() {
		return Collections.singleton("mixins.phosphor.json");
	}

	@Override
	public Set<String> getHijackedMixinConfigs(final Context context) {
		if (!context.isModPresent("phosphor-lighting")) {
			return Collections.emptySet();
		}

		LOGGER.warn("Phosphor/Hesperus was detected, {} replaces them entirely, will now attempt hijacking, you should remove Phosphor/Hesperus", NAME);
		return getHijackedMixinConfigs();
	}
}
