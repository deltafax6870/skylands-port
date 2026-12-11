package net.mcreator.flyingstuff;

import net.custom.flyingstuff.world.GoldenRegion;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import terrablender.api.Regions;

@EventBusSubscriber(
)
public class ModRegion {
   public ModRegion() {
      Regions.register(new GoldenRegion(Identifier.fromNamespaceAndPath("flying_stuff", "overworld"), 1));
   }

   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      new ModRegion();
   }

   @EventBusSubscriber
   private static class ForgeBusEvents {
      @SubscribeEvent
      public static void serverLoad(ServerStartingEvent event) {
      }
      @SubscribeEvent
      public static void clientLoad(FMLClientSetupEvent event) {
      }
   }
}
