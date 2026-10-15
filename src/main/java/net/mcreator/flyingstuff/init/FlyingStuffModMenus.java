package net.mcreator.flyingstuff.init;

import net.mcreator.flyingstuff.world.inventory.GoldenChestMenu;
import net.mcreator.flyingstuff.world.inventory.ProtoChestGuiMenu;
import net.mcreator.flyingstuff.world.inventory.St0Menu;
import net.mcreator.flyingstuff.world.inventory.St1Menu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FlyingStuffModMenus {
   public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.MENU, "flying_stuff");
   public static final DeferredHolder<MenuType<?>, MenuType<GoldenChestMenu>> GOLDEN_CHEST = REGISTRY.register(
      "golden_chest", () -> IMenuTypeExtension.create(GoldenChestMenu::new)
   );
   public static final DeferredHolder<MenuType<?>, MenuType<St0Menu>> ST_0 = REGISTRY.register("st_0", () -> IMenuTypeExtension.create(St0Menu::new));
   public static final DeferredHolder<MenuType<?>, MenuType<St1Menu>> ST_1 = REGISTRY.register("st_1", () -> IMenuTypeExtension.create(St1Menu::new));
   public static final DeferredHolder<MenuType<?>, MenuType<ProtoChestGuiMenu>> PROTO_CHEST_GUI = REGISTRY.register(
      "proto_chest_gui", () -> IMenuTypeExtension.create(ProtoChestGuiMenu::new)
   );
}
