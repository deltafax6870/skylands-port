package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.GoldenSkyLevel2ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class GoldenSkyLevel2ChestDisplayModel extends GeoModel<GoldenSkyLevel2ChestDisplayItem> {
   public Identifier getAnimationResource(GoldenSkyLevel2ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/level2chest.png");
   }
}
