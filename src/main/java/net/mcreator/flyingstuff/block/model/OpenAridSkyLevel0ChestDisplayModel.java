package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.OpenAridSkyLevel0ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class OpenAridSkyLevel0ChestDisplayModel extends GeoModel<OpenAridSkyLevel0ChestDisplayItem> {
   public Identifier getAnimationResource(OpenAridSkyLevel0ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/arid_chest_0_open.png");
   }
}
