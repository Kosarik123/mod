package ru.horror.deadnun.client.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import ru.horror.deadnun.DeadNunMod;
import ru.horror.deadnun.client.model.DeadNunModel;
import ru.horror.deadnun.client.model.ModEntityModelLayers;
import ru.horror.deadnun.entity.DeadNunEntity;

public final class DeadNunRenderer extends MobRenderer<DeadNunEntity, DeadNunModel> {
   private static final ResourceLocation TEXTURE = DeadNunMod.id("textures/entity/dead_nun.png");

   public DeadNunRenderer(EntityRendererProvider.Context context) {
      super(context, new DeadNunModel(context.bakeLayer(ModEntityModelLayers.DEAD_NUN)), 0.55F);
   }

   @Override
   protected int getBlockLightLevel(DeadNunEntity entity, BlockPos pos) {
      return entity.getMood() == DeadNunEntity.SCREAM ? 15 : super.getBlockLightLevel(entity, pos);
   }

   @Override
   public ResourceLocation getTextureLocation(DeadNunEntity entity) {
      return TEXTURE;
   }
}
