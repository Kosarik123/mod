package ru.horror.deadnun.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntityTypes {
   private static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "deadnun");
   public static final RegistryObject<EntityType<DeadNunEntity>> DEAD_NUN = ENTITY_TYPES.register(
      "dead_nun",
      () -> EntityType.Builder.<DeadNunEntity>of(DeadNunEntity::new, MobCategory.MONSTER)
         .sized(0.9F, 1.4F).clientTrackingRange(8).updateInterval(3).build("dead_nun")
   );

   public static void register(IEventBus bus) {
      ENTITY_TYPES.register(bus);
   }

   private ModEntityTypes() {
   }
}
