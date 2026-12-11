package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.GlaciatedRewardDispenserDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class GlaciatedRewardDispenserDisplayModel extends GeoModel<GlaciatedRewardDispenserDisplayItem> {
   public Identifier getAnimationResource(GlaciatedRewardDispenserDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/gambling_machine_ice.png");
   }
}
