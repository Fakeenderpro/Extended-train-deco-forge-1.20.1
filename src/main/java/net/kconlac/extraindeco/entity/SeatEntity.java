package net.kconlac.extraindeco.entity;

import net.kconlac.extraindeco.registry.ModBlocks;
import net.kconlac.extraindeco.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class SeatEntity extends Entity {

	public SeatEntity(EntityType<? extends SeatEntity> type, Level level) {
		super(type, level);
		this.noPhysics = true;
		this.setNoGravity(true);
	}

	public SeatEntity(Level level, BlockPos pos, double seatHeight, float yaw) {
		this(ModEntities.SEAT.get(), level);
		this.setPos(pos.getX() + 0.5, pos.getY() + seatHeight, pos.getZ() + 0.5);
		this.setYRot(yaw);
		this.yRotO = yaw;
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide())
			return;
		if (this.getPassengers().isEmpty() || !this.level().getBlockState(this.blockPosition()).is(ModBlocks.STATIONBENCH.get()))
			this.discard();
	}

	@Override
	public double getPassengersRidingOffset() {
		return 0.35;
	}

	@Override
	public boolean isPickable() {
		return false;
	}

	@Override
	public boolean canBeCollidedWith() {
		return false;
	}

	@Override
	public boolean isPushable() {
		return false;
	}

	@Override
	protected void defineSynchedData() {
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag tag) {
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag tag) {
	}
}
