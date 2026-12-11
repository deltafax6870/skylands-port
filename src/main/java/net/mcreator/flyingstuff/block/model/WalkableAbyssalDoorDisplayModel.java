package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.WalkableAbyssalDoorDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class WalkableAbyssalDoorDisplayModel extends GeoModel<WalkableAbyssalDoorDisplayItem> {
   public Identifier getAnimationResource(WalkableAbyssalDoorDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "abyssal_door");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "abyssal_door");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/abyssal_door.png");
   }
}
