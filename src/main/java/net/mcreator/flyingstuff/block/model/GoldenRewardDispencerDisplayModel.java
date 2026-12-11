package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.GoldenRewardDispencerDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class GoldenRewardDispencerDisplayModel extends GeoModel<GoldenRewardDispencerDisplayItem> {
   public Identifier getAnimationResource(GoldenRewardDispencerDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/gambling_machine.png");
   }
}
