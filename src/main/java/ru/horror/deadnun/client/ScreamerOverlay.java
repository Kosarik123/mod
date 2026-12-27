package ru.horror.deadnun.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.horror.deadnun.DeadNunMod;
import ru.horror.deadnun.entity.DeadNunEntity;

/** Лицо на весь экран во время скримера. */
@Mod.EventBusSubscriber(modid = DeadNunMod.MOD_ID, value = Dist.CLIENT)
public final class ScreamerOverlay {
   private static final ResourceLocation FACE = DeadNunMod.id("textures/gui/screamer.png");

   private ScreamerOverlay() {
   }

   @SubscribeEvent
   public static void draw(RenderGuiEvent.Post event) {
      Minecraft mc = Minecraft.getInstance();
      if (mc.level == null || mc.player == null) {
         return;
      }
      for (Entity entity : mc.level.entitiesForRendering()) {
         if (entity instanceof DeadNunEntity nun && nun.getMood() == DeadNunEntity.SCREAM
            && nun.getVictimId() == mc.player.getId()) {
            GuiGraphics gui = event.getGuiGraphics();
            int width = event.getWindow().getGuiScaledWidth();
            int height = event.getWindow().getGuiScaledHeight();
            int size = (int)(Math.max(width, height) * 1.05F);
            long time = System.currentTimeMillis() / 50L;
            int x = (width - size) / 2 + (int)(time * 7L % 11L) - 5;
            int y = (height - size) / 2 + (int)(time * 5L % 9L) - 4;
            gui.fill(0, 0, width, height, 0xFF000000);
            gui.blit(FACE, x, y, size, size, 0.0F, 0.0F, 512, 512, 512, 512);
            return;
         }
      }
   }
}
