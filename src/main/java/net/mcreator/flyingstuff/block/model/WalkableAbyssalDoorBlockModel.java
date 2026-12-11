package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.WalkableAbyssalDoorTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class WalkableAbyssalDoorBlockModel extends GeoModel<WalkableAbyssalDoorTileEntity> {
   public Identifier getAnimationResource(WalkableAbyssalDoorTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "abyssal_door");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "abyssal_door");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/abyssal_door.png");
   }
}
