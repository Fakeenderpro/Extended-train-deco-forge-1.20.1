package net.kconlac.extraindeco;

import net.kconlac.extraindeco.client.ClientSetup;
import net.kconlac.extraindeco.event.BenchSittingHandler;
import net.kconlac.extraindeco.event.LegacyBinRotationHandler;
import net.kconlac.extraindeco.event.WrenchHandler;
import net.kconlac.extraindeco.registry.LegacyRegistryRemapper;
import net.kconlac.extraindeco.registry.ModBlockEntities;
import net.kconlac.extraindeco.registry.ModBlocks;
import net.kconlac.extraindeco.registry.ModCreativeTabs;
import net.kconlac.extraindeco.registry.ModEntities;
import net.kconlac.extraindeco.registry.ModItems;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(ExtraindecoMod.MODID)
public class ExtraindecoMod {
	public static final String MODID = "extraindeco";

	public ExtraindecoMod() {
		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

		ModBlocks.BLOCKS.register(modEventBus);
		ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
		ModItems.ITEMS.register(modEventBus);
		ModEntities.ENTITIES.register(modEventBus);
		ModCreativeTabs.CREATIVE_TABS.register(modEventBus);

		MinecraftForge.EVENT_BUS.addListener(BenchSittingHandler::onRightClickBench);
		MinecraftForge.EVENT_BUS.addListener(LegacyBinRotationHandler::onChunkLoad);
		MinecraftForge.EVENT_BUS.addListener(LegacyBinRotationHandler::onLevelTick);
		MinecraftForge.EVENT_BUS.addListener(LegacyRegistryRemapper::onMissingMappings);
		MinecraftForge.EVENT_BUS.addListener(WrenchHandler::onWrenchRotate);
		MinecraftForge.EVENT_BUS.addListener(WrenchHandler::onWrenchRemove);

		if (FMLEnvironment.dist == Dist.CLIENT)
			ClientSetup.register(modEventBus);
	}
}
