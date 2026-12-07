package net.kconlac.extraindeco.registry;

import net.kconlac.extraindeco.ExtraindecoMod;
import net.kconlac.extraindeco.entity.SeatEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ExtraindecoMod.MODID);

	public static final RegistryObject<EntityType<SeatEntity>> SEAT = ENTITIES.register("seat",
			() -> EntityType.Builder.<SeatEntity>of(SeatEntity::new, MobCategory.MISC)
					.sized(0.01f, 0.01f)
					.noSummon()
					.noSave()
					.fireImmune()
					.clientTrackingRange(8)
					.updateInterval(20)
					.build("seat"));

	private ModEntities() {
	}
}
