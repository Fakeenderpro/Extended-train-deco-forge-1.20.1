package net.kconlac.extraindeco.registry;

import com.simibubi.create.content.decoration.copycat.CopycatBlockEntity;
import net.kconlac.extraindeco.ExtraindecoMod;
import net.kconlac.extraindeco.blockentity.TicketMachineBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ExtraindecoMod.MODID);

	public static final RegistryObject<BlockEntityType<CopycatBlockEntity>> COPYCAT_SCHARFENBERG_COUPLER = BLOCK_ENTITIES.register("copycatscharfenbergcoupler",
			() -> BlockEntityType.Builder.of(
					(pos, state) -> new CopycatBlockEntity(ModBlockEntities.COPYCAT_SCHARFENBERG_COUPLER.get(), pos, state),
					ModBlocks.COPYCATSCHARFENBERGCOUPLER.get()).build(null));

	public static final RegistryObject<BlockEntityType<TicketMachineBlockEntity>> TICKETMACHINE = BLOCK_ENTITIES.register("ticketmachine",
			() -> BlockEntityType.Builder.of(
					TicketMachineBlockEntity::new,
					ModBlocks.TICKETMACHINE.get()).build(null));

	private ModBlockEntities() {
	}
}
