package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.OpenGlaciatedSkyLevel1ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class OpenGlaciatedSkyLevel1ChestDisplayModel extends GeoModel<OpenGlaciatedSkyLevel1ChestDisplayItem> {
   public Identifier getAnimationResource(OpenGlaciatedSkyLevel1ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/glaciated_chest0_open.png");
   }
}
