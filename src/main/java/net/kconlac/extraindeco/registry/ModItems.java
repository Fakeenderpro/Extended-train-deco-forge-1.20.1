package net.kconlac.extraindeco.registry;

import net.kconlac.extraindeco.ExtraindecoMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ExtraindecoMod.MODID);

	public static final RegistryObject<Item> TRAIN_TABLE = ITEMS.register("train_table",
			() -> new BlockItem(ModBlocks.TRAIN_TABLE.get(), new Item.Properties()));

	public static final RegistryObject<Item> IRONPOLE = ITEMS.register("ironpole",
			() -> new Item(new Item.Properties()));

	public static final RegistryObject<Item> TRAINBIN = ITEMS.register("trainbin",
			() -> new BlockItem(ModBlocks.TRAINBIN.get(), new Item.Properties()));

	public static final RegistryObject<Item> LUGGAGERACK = ITEMS.register("luggagerack",
			() -> new BlockItem(ModBlocks.LUGGAGERACK.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGNBASE = ITEMS.register("platformsignbase",
			() -> new BlockItem(ModBlocks.PLATFORMSIGNBASE.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_1 = ITEMS.register("platformsign_1",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_1.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_2 = ITEMS.register("platformsign_2",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_3 = ITEMS.register("platformsign_3",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_3.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_4 = ITEMS.register("platformsign_4",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_4.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_5 = ITEMS.register("platformsign_5",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_5.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_6 = ITEMS.register("platformsign_6",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_6.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_7 = ITEMS.register("platformsign_7",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_7.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_8 = ITEMS.register("platformsign_8",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_8.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_9 = ITEMS.register("platformsign_9",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_9.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_10 = ITEMS.register("platformsign_10",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_10.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_1T = ITEMS.register("platformsign_1t",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_1T.get(), new Item.Properties()));

	public static final RegistryObject<Item> PLATFORMSIGN_2T = ITEMS.register("platformsign_2t",
			() -> new BlockItem(ModBlocks.PLATFORMSIGN_2T.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBBLUE = ITEMS.register("sbbblue",
			() -> new BlockItem(ModBlocks.SBBBLUE.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBDOORRED = ITEMS.register("sbbdoorred",
			() -> new BlockItem(ModBlocks.SBBDOORRED.get(), new Item.Properties()));

	public static final RegistryObject<Item> ICDAYLINE_1 = ITEMS.register("icdayline_1",
			() -> new BlockItem(ModBlocks.ICDAYLINE_1.get(), new Item.Properties()));

	public static final RegistryObject<Item> ICDAYLINE_2 = ITEMS.register("icdayline_2",
			() -> new BlockItem(ModBlocks.ICDAYLINE_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> ICDAYLINE_3 = ITEMS.register("icdayline_3",
			() -> new BlockItem(ModBlocks.ICDAYLINE_3.get(), new Item.Properties()));

	public static final RegistryObject<Item> ICDAYLINE_4 = ITEMS.register("icdayline_4",
			() -> new BlockItem(ModBlocks.ICDAYLINE_4.get(), new Item.Properties()));

	public static final RegistryObject<Item> TRENITALIALOGO_1 = ITEMS.register("trenitalialogo_1",
			() -> new BlockItem(ModBlocks.TRENITALIALOGO_1.get(), new Item.Properties()));

	public static final RegistryObject<Item> TRENITALIALOGOSMALL = ITEMS.register("trenitalialogosmall",
			() -> new BlockItem(ModBlocks.TRENITALIALOGOSMALL.get(), new Item.Properties()));

	public static final RegistryObject<Item> TRENITALIALOGO_2 = ITEMS.register("trenitalialogo_2",
			() -> new BlockItem(ModBlocks.TRENITALIALOGO_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> TRENITALIALOGO_3 = ITEMS.register("trenitalialogo_3",
			() -> new BlockItem(ModBlocks.TRENITALIALOGO_3.get(), new Item.Properties()));

	public static final RegistryObject<Item> TRENITALIALOGO_4 = ITEMS.register("trenitalialogo_4",
			() -> new BlockItem(ModBlocks.TRENITALIALOGO_4.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBLOGO = ITEMS.register("sbblogo",
			() -> new BlockItem(ModBlocks.SBBLOGO.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBLOGO_2 = ITEMS.register("sbblogo_2",
			() -> new BlockItem(ModBlocks.SBBLOGO_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBLOGO_3 = ITEMS.register("sbblogo_3",
			() -> new BlockItem(ModBlocks.SBBLOGO_3.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBLOGO_4 = ITEMS.register("sbblogo_4",
			() -> new BlockItem(ModBlocks.SBBLOGO_4.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBRABE_514 = ITEMS.register("sbbrabe_514",
			() -> new BlockItem(ModBlocks.SBBRABE_514.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBRABE_5142 = ITEMS.register("sbbrabe_5142",
			() -> new BlockItem(ModBlocks.SBBRABE_5142.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBRABE_5143 = ITEMS.register("sbbrabe_5143",
			() -> new BlockItem(ModBlocks.SBBRABE_5143.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBRABE_5144 = ITEMS.register("sbbrabe_5144",
			() -> new BlockItem(ModBlocks.SBBRABE_5144.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBFLIRTLOGO_1 = ITEMS.register("sbbflirtlogo_1",
			() -> new BlockItem(ModBlocks.SBBFLIRTLOGO_1.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBFLIRTLOGO_2 = ITEMS.register("sbbflirtlogo_2",
			() -> new BlockItem(ModBlocks.SBBFLIRTLOGO_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBFLIRTLOGO_3 = ITEMS.register("sbbflirtlogo_3",
			() -> new BlockItem(ModBlocks.SBBFLIRTLOGO_3.get(), new Item.Properties()));

	public static final RegistryObject<Item> SBBFLIRTLOGO_4 = ITEMS.register("sbbflirtlogo_4",
			() -> new BlockItem(ModBlocks.SBBFLIRTLOGO_4.get(), new Item.Properties()));

	public static final RegistryObject<Item> DBLOGO_1 = ITEMS.register("dblogo_1",
			() -> new BlockItem(ModBlocks.DBLOGO_1.get(), new Item.Properties()));

	public static final RegistryObject<Item> DBLOGO_2 = ITEMS.register("dblogo_2",
			() -> new BlockItem(ModBlocks.DBLOGO_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> DPR = ITEMS.register("dpr",
			() -> new BlockItem(ModBlocks.DPR.get(), new Item.Properties()));

	public static final RegistryObject<Item> SIGNAL = ITEMS.register("signal",
			() -> new BlockItem(ModBlocks.SIGNAL.get(), new Item.Properties()));

	public static final RegistryObject<Item> SIGNAL_2 = ITEMS.register("signal_2",
			() -> new BlockItem(ModBlocks.SIGNAL_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> SCHARFENBERGCOUPLER = ITEMS.register("scharfenbergcoupler",
			() -> new BlockItem(ModBlocks.SCHARFENBERGCOUPLER.get(), new Item.Properties()));

	public static final RegistryObject<Item> SHORTSCHARFENBERGCOUPLER = ITEMS.register("shortscharfenbergcoupler",
			() -> new BlockItem(ModBlocks.SHORTSCHARFENBERGCOUPLER.get(), new Item.Properties()));

	public static final RegistryObject<Item> STATIONBENCH = ITEMS.register("stationbench",
			() -> new BlockItem(ModBlocks.STATIONBENCH.get(), new Item.Properties()));

	public static final RegistryObject<Item> TICKETMACHINE = ITEMS.register("ticketmachine",
			() -> new BlockItem(ModBlocks.TICKETMACHINE.get(), new Item.Properties()));

	public static final RegistryObject<Item> DISPLAY = ITEMS.register("display",
			() -> new Item(new Item.Properties()));

	public static final RegistryObject<Item> COPYCATSCHARFENBERGCOUPLER = ITEMS.register("copycatscharfenbergcoupler",
			() -> new BlockItem(ModBlocks.COPYCATSCHARFENBERGCOUPLER.get(), new Item.Properties()));

	public static final RegistryObject<Item> XMPR_1 = ITEMS.register("xmpr_1",
			() -> new BlockItem(ModBlocks.XMPR_1.get(), new Item.Properties()));

	public static final RegistryObject<Item> XMPR_2 = ITEMS.register("xmpr_2",
			() -> new BlockItem(ModBlocks.XMPR_2.get(), new Item.Properties()));

	public static final RegistryObject<Item> XMPRBLUE = ITEMS.register("xmprblue",
			() -> new BlockItem(ModBlocks.XMPRBLUE.get(), new Item.Properties()));

	public static final RegistryObject<Item> YELLOWLINE = ITEMS.register("yellowline",
			() -> new BlockItem(ModBlocks.YELLOWLINE.get(), new Item.Properties()));

	public static final RegistryObject<Item> BRAILLEINDUCTION = ITEMS.register("brailleinduction",
			() -> new BlockItem(ModBlocks.BRAILLEINDUCTION.get(), new Item.Properties()));

	public static final RegistryObject<Item> BRAILLECAUTION = ITEMS.register("braillecaution",
			() -> new BlockItem(ModBlocks.BRAILLECAUTION.get(), new Item.Properties()));

	public static final RegistryObject<Item> BRAILLECAUTIONFULL = ITEMS.register("braillecautionfull",
			() -> new BlockItem(ModBlocks.BRAILLECAUTIONFULL.get(), new Item.Properties()));

	private ModItems() {
	}
}
