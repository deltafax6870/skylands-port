package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.OpenGlaciatedSkyLvl2ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class OpenGlaciatedSkyLvl2ChestDisplayModel extends GeoModel<OpenGlaciatedSkyLvl2ChestDisplayItem> {
   public Identifier getAnimationResource(OpenGlaciatedSkyLvl2ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/lavic_lvl2_chest_open.png");
   }
}
