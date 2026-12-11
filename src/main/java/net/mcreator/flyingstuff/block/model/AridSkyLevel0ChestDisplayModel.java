package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.AridSkyLevel0ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class AridSkyLevel0ChestDisplayModel extends GeoModel<AridSkyLevel0ChestDisplayItem> {
   public Identifier getAnimationResource(AridSkyLevel0ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/arid_chest_0.png");
   }
}
