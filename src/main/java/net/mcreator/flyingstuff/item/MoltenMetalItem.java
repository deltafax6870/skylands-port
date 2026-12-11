package net.mcreator.flyingstuff.item;

import net.mcreator.flyingstuff.init.FlyingStuffModFluids;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.material.Fluid;

public class MoltenMetalItem extends BucketItem {
   public MoltenMetalItem(net.minecraft.world.item.Item.Properties properties) {
      super((Fluid)FlyingStuffModFluids.MOLTEN_METAL.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1).rarity(Rarity.COMMON));
   }
}
