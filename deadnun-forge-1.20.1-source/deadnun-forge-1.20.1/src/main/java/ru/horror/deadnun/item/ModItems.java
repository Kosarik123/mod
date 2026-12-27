package ru.horror.deadnun.item;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.horror.deadnun.entity.ModEntityTypes;

public final class ModItems {
   private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "deadnun");
   // Белый цвет = своя текстура яйца не перекрашивается
   public static final RegistryObject<Item> DEAD_NUN_SPAWN_EGG = ITEMS.register(
      "dead_nun_spawn_egg", () -> new ForgeSpawnEggItem(ModEntityTypes.DEAD_NUN, 0xFFFFFF, 0xFFFFFF, new Item.Properties())
   );

   private ModItems() {
   }

   public static void register(IEventBus bus) {
      ITEMS.register(bus);
      bus.addListener(ModItems::addCreative);
   }

   private static void addCreative(BuildCreativeModeTabContentsEvent event) {
      if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
         event.accept(DEAD_NUN_SPAWN_EGG.get());
      }
   }
}
