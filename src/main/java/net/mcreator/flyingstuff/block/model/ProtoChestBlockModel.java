package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.ProtoChestTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class ProtoChestBlockModel extends GeoModel<ProtoChestTileEntity> {
   public Identifier getAnimationResource(ProtoChestTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "proto_chest");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "proto_chest");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/protochest.png");
   }
}
