package net.mcreator.flyingstuff.init;

import net.mcreator.flyingstuff.fluid.MoltenMetalFluid;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FlyingStuffModFluids {
   public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, "flying_stuff");
   public static final DeferredHolder<Fluid, FlowingFluid> MOLTEN_METAL = REGISTRY.register("molten_metal", () -> new MoltenMetalFluid.Source());
   public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_MOLTEN_METAL = REGISTRY.register(
      "flowing_molten_metal", () -> new MoltenMetalFluid.Flowing()
   );

   @EventBusSubscriber(
      value = {Dist.CLIENT}
   )
   public static class ClientSideHandler {
      @SubscribeEvent
      public static void registerModels(RegisterFluidModelsEvent event) {
         var model = new FluidModel.Unbaked(
               new Material(Identifier.fromNamespaceAndPath("flying_stuff", "block/molten_metal_still")),
               new Material(Identifier.fromNamespaceAndPath("flying_stuff", "block/molten_metal_flow")), null, null);
         event.register(model, MOLTEN_METAL, FLOWING_MOLTEN_METAL);
      }
   }
}
