package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.AbyssalDoorDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class AbyssalDoorDisplayModel extends GeoModel<AbyssalDoorDisplayItem> {
   public Identifier getAnimationResource(AbyssalDoorDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "abyssal_door");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "abyssal_door");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/abyssal_door.png");
   }
}
