package dev.mcpfabric.forge;

import dev.mcpfabric.platform.Platform;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;
import java.util.List;

final class ForgePlatform implements Platform {
	private final String modVersion;
	private final boolean client;

	ForgePlatform(String modVersion, Dist dist) {
		this.modVersion = modVersion;
		this.client = dist.isClient();
	}

	@Override
	public String loader() {
		return "forge";
	}

	@Override
	public Path configDir() {
		return FMLPaths.CONFIGDIR.get();
	}

	@Override
	public boolean isClient() {
		return client;
	}

	@Override
	public String minecraftVersion() {
		return ModList.get().getModContainerById("minecraft")
				.map(c -> c.getModInfo().getVersion().toString())
				.orElse("unknown");
	}

	@Override
	public String modVersion() {
		return modVersion;
	}

	@Override
	public List<ModInfo> mods() {
		return ModList.get().getMods().stream()
				.map(m -> new ModInfo(m.getModId(), m.getDisplayName(), m.getVersion().toString()))
				.toList();
	}
}
