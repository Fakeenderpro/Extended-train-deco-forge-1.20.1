package net.kconlac.extraindeco.blockentity;

import net.kconlac.extraindeco.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class TicketMachineBlockEntity extends BlockEntity {
	public TicketMachineBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.TICKETMACHINE.get(), pos, state);
	}

	@Override
	public AABB getRenderBoundingBox() {
		return new AABB(getBlockPos()).inflate(0.5, 0.0, 0.5).expandTowards(0.0, 2.0, 0.0);
	}
}
