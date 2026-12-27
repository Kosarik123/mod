package ru.horror.deadnun;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import ru.horror.deadnun.entity.DeadNunEntity;
import ru.horror.deadnun.entity.ModEntityTypes;
import ru.horror.deadnun.entity.NunDirector;
import ru.horror.deadnun.item.ModItems;

@Mod(DeadNunMod.MOD_ID)
public final class DeadNunMod {
   public static final String MOD_ID = "deadnun";

   public static ResourceLocation id(String path) {
      return new ResourceLocation(MOD_ID, path);
   }

   public DeadNunMod() {
      IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
      ModEntityTypes.register(bus);
      ModItems.register(bus);
      MinecraftForge.EVENT_BUS.addListener(NunDirector::onBreak);
      MinecraftForge.EVENT_BUS.addListener(NunDirector::onPlayerTick);
      bus.addListener((EntityAttributeCreationEvent event) ->
         event.put(ModEntityTypes.DEAD_NUN.get(), DeadNunEntity.createAttributes().build()));
      bus.addListener((SpawnPlacementRegisterEvent event) ->
         event.register(
            ModEntityTypes.DEAD_NUN.get(),
            SpawnPlacements.Type.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            Monster::checkMonsterSpawnRules,
            SpawnPlacementRegisterEvent.Operation.REPLACE
         ));
   }
}
