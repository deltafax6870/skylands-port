package net.mcreator.flyingstuff.init;

import net.mcreator.flyingstuff.fluid.types.MoltenMetalFluidType;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries.Keys;

public class FlyingStuffModFluidTypes {
   public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(Keys.FLUID_TYPES, "flying_stuff");
   public static final DeferredHolder<FluidType, FluidType> MOLTEN_METAL_TYPE = REGISTRY.register("molten_metal", () -> new MoltenMetalFluidType());
}
