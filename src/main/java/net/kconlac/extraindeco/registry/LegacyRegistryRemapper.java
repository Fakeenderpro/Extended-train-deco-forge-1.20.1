package net.kconlac.extraindeco.registry;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import com.mojang.logging.LogUtils;
import net.kconlac.extraindeco.ExtraindecoMod;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.MissingMappingsEvent;
import org.slf4j.Logger;

public final class LegacyRegistryRemapper {
	private static final Logger LOGGER = LogUtils.getLogger();

	private static final Set<String> LEGACY_NAMESPACES = Set.of(ExtraindecoMod.MODID);

	private static final Map<String, String> ALIASES = Map.ofEntries(
			Map.entry("d_blogo_1", "dblogo_1"),
			Map.entry("d_blogo_2", "dblogo_2"),
			Map.entry("icdayline1", "icdayline_1"),
			Map.entry("platformsign_1_t", "platformsign_1t"),
			Map.entry("platformsign_2_t", "platformsign_2t"),
			Map.entry("sb_bblue", "sbbblue"),
			Map.entry("sb_bdoorred", "sbbdoorred"),
			Map.entry("sb_bflirtlogo_1", "sbbflirtlogo_1"),
			Map.entry("sb_bflirtlogo_2", "sbbflirtlogo_2"),
			Map.entry("sb_bflirtlogo_3", "sbbflirtlogo_3"),
			Map.entry("sb_bflirtlogo_4", "sbbflirtlogo_4"),
			Map.entry("sb_blogo", "sbblogo"),
			Map.entry("sbbra_be_514", "sbbrabe_514"),
			Map.entry("sbbra_be_5142", "sbbrabe_5142"),
			Map.entry("sbbra_be_5143", "sbbrabe_5143"),
			Map.entry("sbbra_be_5144", "sbbrabe_5144"),
			Map.entry("trenitalialogo1", "trenitalialogo_1"));

	public static void onMissingMappings(MissingMappingsEvent event) {
		remap(event, ForgeRegistries.Keys.BLOCKS, ForgeRegistries.BLOCKS);
		remap(event, ForgeRegistries.Keys.ITEMS, ForgeRegistries.ITEMS);
		remap(event, ForgeRegistries.Keys.BLOCK_ENTITY_TYPES, ForgeRegistries.BLOCK_ENTITY_TYPES);
		remap(event, ForgeRegistries.Keys.ENTITY_TYPES, ForgeRegistries.ENTITY_TYPES);
	}

	private static <T> void remap(MissingMappingsEvent event, ResourceKey<? extends Registry<T>> key, IForgeRegistry<T> registry) {
		Map<String, ResourceLocation> index = null;
		for (MissingMappingsEvent.Mapping<T> mapping : event.getAllMappings(key)) {
			ResourceLocation old = mapping.getKey();
			if (!LEGACY_NAMESPACES.contains(old.getNamespace()))
				continue;
			if (index == null)
				index = index(registry);
			ResourceLocation target = resolve(old.getPath(), registry, index);
			if (target == null) {
				LOGGER.warn("No replacement found for legacy {} {}", key.location(), old);
				mapping.warn();
				continue;
			}
			mapping.remap(registry.getValue(target));
			LOGGER.info("Converted legacy {} {} -> {}", key.location(), old, target);
		}
	}

	private static <T> ResourceLocation resolve(String oldPath, IForgeRegistry<T> registry, Map<String, ResourceLocation> index) {
		String path = ALIASES.getOrDefault(oldPath, oldPath);
		ResourceLocation direct = new ResourceLocation(ExtraindecoMod.MODID, path);
		if (registry.containsKey(direct))
			return direct;
		return index.get(normalize(path));
	}

	private static <T> Map<String, ResourceLocation> index(IForgeRegistry<T> registry) {
		Map<String, ResourceLocation> index = new HashMap<>();
		for (ResourceLocation id : registry.getKeys()) {
			if (id.getNamespace().equals(ExtraindecoMod.MODID))
				index.putIfAbsent(normalize(id.getPath()), id);
		}
		return index;
	}

	private static String normalize(String path) {
		return path.replace("_", "").replace("-", "").toLowerCase(Locale.ROOT);
	}

	private LegacyRegistryRemapper() {
	}
}
