package net.kconlac.extraindeco.registry;

import net.kconlac.extraindeco.ExtraindecoMod;
import net.kconlac.extraindeco.block.BlockShapes;
import net.kconlac.extraindeco.block.CopycatScharfenbergCouplerBlock;
import net.kconlac.extraindeco.block.FacingBlock;
import net.kconlac.extraindeco.block.FlatFacingBlock;
import net.kconlac.extraindeco.block.ShapedFacingBlock;
import net.kconlac.extraindeco.block.TicketMachineBlock;
import net.kconlac.extraindeco.block.WaterloggedFacingBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, ExtraindecoMod.MODID);

	public static final RegistryObject<Block> TRAIN_TABLE = BLOCKS.register("train_table",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.TRAIN_TABLE));

	public static final RegistryObject<Block> TRAINBIN = BLOCKS.register("trainbin",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.TRAIN_BIN));

	public static final RegistryObject<Block> LUGGAGERACK = BLOCKS.register("luggagerack",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.LUGGAGE_RACK));

	public static final RegistryObject<Block> PLATFORMSIGNBASE = BLOCKS.register("platformsignbase",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_1 = BLOCKS.register("platformsign_1",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_2 = BLOCKS.register("platformsign_2",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_3 = BLOCKS.register("platformsign_3",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_4 = BLOCKS.register("platformsign_4",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_5 = BLOCKS.register("platformsign_5",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_6 = BLOCKS.register("platformsign_6",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_7 = BLOCKS.register("platformsign_7",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_8 = BLOCKS.register("platformsign_8",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_9 = BLOCKS.register("platformsign_9",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_10 = BLOCKS.register("platformsign_10",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_1T = BLOCKS.register("platformsign_1t",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> PLATFORMSIGN_2T = BLOCKS.register("platformsign_2t",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.PLATFORM_SIGN));

	public static final RegistryObject<Block> SBBBLUE = BLOCKS.register("sbbblue",
			() -> new Block(solid().requiresCorrectToolForDrops()));

	public static final RegistryObject<Block> SBBDOORRED = BLOCKS.register("sbbdoorred",
			() -> new Block(solid()));

	public static final RegistryObject<Block> ICDAYLINE_1 = BLOCKS.register("icdayline_1",
			() -> new FacingBlock(solid().requiresCorrectToolForDrops()));

	public static final RegistryObject<Block> ICDAYLINE_2 = BLOCKS.register("icdayline_2",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> ICDAYLINE_3 = BLOCKS.register("icdayline_3",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> ICDAYLINE_4 = BLOCKS.register("icdayline_4",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> TRENITALIALOGO_1 = BLOCKS.register("trenitalialogo_1",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> TRENITALIALOGOSMALL = BLOCKS.register("trenitalialogosmall",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> TRENITALIALOGO_2 = BLOCKS.register("trenitalialogo_2",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> TRENITALIALOGO_3 = BLOCKS.register("trenitalialogo_3",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> TRENITALIALOGO_4 = BLOCKS.register("trenitalialogo_4",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBLOGO = BLOCKS.register("sbblogo",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBLOGO_2 = BLOCKS.register("sbblogo_2",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBLOGO_3 = BLOCKS.register("sbblogo_3",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBLOGO_4 = BLOCKS.register("sbblogo_4",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBRABE_514 = BLOCKS.register("sbbrabe_514",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBRABE_5142 = BLOCKS.register("sbbrabe_5142",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBRABE_5143 = BLOCKS.register("sbbrabe_5143",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBRABE_5144 = BLOCKS.register("sbbrabe_5144",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBFLIRTLOGO_1 = BLOCKS.register("sbbflirtlogo_1",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBFLIRTLOGO_2 = BLOCKS.register("sbbflirtlogo_2",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBFLIRTLOGO_3 = BLOCKS.register("sbbflirtlogo_3",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> SBBFLIRTLOGO_4 = BLOCKS.register("sbbflirtlogo_4",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> DBLOGO_1 = BLOCKS.register("dblogo_1",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> DBLOGO_2 = BLOCKS.register("dblogo_2",
			() -> new FacingBlock(solid()));

	public static final RegistryObject<Block> DPR = BLOCKS.register("dpr",
			() -> new Block(solid()));

	public static final RegistryObject<Block> SIGNAL = BLOCKS.register("signal",
			() -> new WaterloggedFacingBlock(thin(), BlockShapes.SIGNAL));

	public static final RegistryObject<Block> SIGNAL_2 = BLOCKS.register("signal_2",
			() -> new ShapedFacingBlock(thin(), BlockShapes.SIGNAL_2));

	public static final RegistryObject<Block> SCHARFENBERGCOUPLER = BLOCKS.register("scharfenbergcoupler",
			() -> new ShapedFacingBlock(thin().sound(SoundType.NETHERITE_BLOCK), BlockShapes.SCHARFENBERG_COUPLER));

	public static final RegistryObject<Block> SHORTSCHARFENBERGCOUPLER = BLOCKS.register("shortscharfenbergcoupler",
			() -> new ShapedFacingBlock(thin().sound(SoundType.NETHERITE_BLOCK), BlockShapes.SHORT_SCHARFENBERG_COUPLER));

	public static final RegistryObject<Block> STATIONBENCH = BLOCKS.register("stationbench",
			() -> new ShapedFacingBlock(thin(), BlockShapes.STATION_BENCH));

	public static final RegistryObject<Block> TICKETMACHINE = BLOCKS.register("ticketmachine",
			() -> new TicketMachineBlock(thin(), BlockShapes.TICKET_MACHINE));

	public static final RegistryObject<Block> COPYCATSCHARFENBERGCOUPLER = BLOCKS.register("copycatscharfenbergcoupler",
			() -> new CopycatScharfenbergCouplerBlock(thin().sound(SoundType.GRAVEL)));

	public static final RegistryObject<Block> XMPR_1 = BLOCKS.register("xmpr_1",
			() -> new Block(solid()));

	public static final RegistryObject<Block> XMPR_2 = BLOCKS.register("xmpr_2",
			() -> new Block(solid().requiresCorrectToolForDrops()));

	public static final RegistryObject<Block> XMPRBLUE = BLOCKS.register("xmprblue",
			() -> new Block(solid().requiresCorrectToolForDrops()));

	public static final RegistryObject<Block> YELLOWLINE = BLOCKS.register("yellowline",
			() -> new FlatFacingBlock(thin(), BlockShapes.YELLOW_LINE));

	public static final RegistryObject<Block> BRAILLEINDUCTION = BLOCKS.register("brailleinduction",
			() -> new FlatFacingBlock(thin(), BlockShapes.BRAILLE));

	public static final RegistryObject<Block> BRAILLECAUTION = BLOCKS.register("braillecaution",
			() -> new FlatFacingBlock(thin(), BlockShapes.BRAILLE));

	public static final RegistryObject<Block> BRAILLECAUTIONFULL = BLOCKS.register("braillecautionfull",
			() -> new ShapedFacingBlock(thin(), BlockShapes.BRAILLE));

	private static BlockBehaviour.Properties solid() {
		return BlockBehaviour.Properties.of().strength(1f, 10f);
	}

	private static BlockBehaviour.Properties thin() {
		return solid().noOcclusion().isRedstoneConductor((state, level, pos) -> false);
	}

	private ModBlocks() {
	}
}
