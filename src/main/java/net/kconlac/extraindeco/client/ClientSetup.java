package net.kconlac.extraindeco.client;

import net.kconlac.extraindeco.registry.ModBlockEntities;
import net.kconlac.extraindeco.registry.ModEntities;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.IEventBus;

public final class ClientSetup {

	public static void register(IEventBus modEventBus) {
		modEventBus.addListener(ClientSetup::registerRenderers);
		modEventBus.addListener(CopycatScharfenbergCouplerModelHook::onModifyBakingResult);
	}

	private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(ModEntities.SEAT.get(), NoopRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntities.TICKETMACHINE.get(), TicketMachineRenderer::new);
	}

	private ClientSetup() {
	}
}
