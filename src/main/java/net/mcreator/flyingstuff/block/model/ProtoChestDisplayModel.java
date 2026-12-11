package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.ProtoChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class ProtoChestDisplayModel extends GeoModel<ProtoChestDisplayItem> {
   public Identifier getAnimationResource(ProtoChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "proto_chest");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "proto_chest");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/protochest.png");
   }
}
