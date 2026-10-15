package net.mcreator.flyingstuff.procedures;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent.ComputeFogColor;

@EventBusSubscriber({Dist.CLIENT})
public class UndergroundFogColorProcedure {
   public static ComputeFogColor provider = null;

   public static void setColor(float level, int color) {
      if (!(level <= 0.0F)) {
         if (level >= 1.0F) {
            provider.setRed((float)(color >> 16 & 0xFF) / 255.0F);
            provider.setGreen((float)(color >> 8 & 0xFF) / 255.0F);
            provider.setBlue((float)(color & 0xFF) / 255.0F);
         } else {
            level = Mth.clamp(level, 0.0F, 1.0F);
            provider.setRed(Mth.clamp(Mth.lerp(level, Mth.clamp(provider.getRed(), 0.0F, 1.0F), (float)(color >> 16 & 0xFF) / 255.0F), 0.0F, 1.0F));
            provider.setGreen(Mth.clamp(Mth.lerp(level, Mth.clamp(provider.getGreen(), 0.0F, 1.0F), (float)(color >> 8 & 0xFF) / 255.0F), 0.0F, 1.0F));
            provider.setBlue(Mth.clamp(Mth.lerp(level, Mth.clamp(provider.getBlue(), 0.0F, 1.0F), (float)(color & 0xFF) / 255.0F), 0.0F, 1.0F));
         }
      }
   }

   @SubscribeEvent
   public static void computeFogColor(ComputeFogColor event) {
      provider = event;
      ClientLevel level = Minecraft.getInstance().level;
      Entity entity = provider.getCamera().getEntity();
      if (level != null && entity != null) {
         Vec3 entPos = entity.getPosition((float)provider.getPartialTick());
         execute(provider, level);
      }
   }

   public static void execute(LevelAccessor world) {
      execute(null, world);
   }

   private static void execute(@Nullable Event event, LevelAccessor world) {
      if ((world instanceof Level _lvl ? _lvl.dimension() : (world instanceof WorldGenLevel _wgl ? _wgl.getLevel().dimension() : Level.OVERWORLD))
         == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("flying_stuff:under_ground"))) {
         setColor(200.0F, -14144208);
      }
   }
}
