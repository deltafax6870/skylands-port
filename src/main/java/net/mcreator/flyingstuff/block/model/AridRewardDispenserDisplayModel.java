package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.AridRewardDispenserDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class AridRewardDispenserDisplayModel extends GeoModel<AridRewardDispenserDisplayItem> {
   public Identifier getAnimationResource(AridRewardDispenserDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/gambling_machine_arid.png");
   }
}
