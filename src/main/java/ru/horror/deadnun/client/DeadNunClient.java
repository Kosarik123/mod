package ru.horror.deadnun.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.horror.deadnun.DeadNunMod;
import ru.horror.deadnun.client.model.DeadNunModel;
import ru.horror.deadnun.client.model.ModEntityModelLayers;
import ru.horror.deadnun.client.renderer.DeadNunRenderer;
import ru.horror.deadnun.entity.ModEntityTypes;

@Mod.EventBusSubscriber(modid = DeadNunMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class DeadNunClient {
   private DeadNunClient() {
   }

   @SubscribeEvent
   public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
      event.registerEntityRenderer(ModEntityTypes.DEAD_NUN.get(), DeadNunRenderer::new);
   }

   @SubscribeEvent
   public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
      event.registerLayerDefinition(ModEntityModelLayers.DEAD_NUN, DeadNunModel::createBodyLayer);
   }
}
