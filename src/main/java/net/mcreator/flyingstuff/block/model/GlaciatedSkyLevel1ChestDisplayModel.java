package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.GlaciatedSkyLevel1ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class GlaciatedSkyLevel1ChestDisplayModel extends GeoModel<GlaciatedSkyLevel1ChestDisplayItem> {
   public Identifier getAnimationResource(GlaciatedSkyLevel1ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/glaciated_chest0.png");
   }
}
