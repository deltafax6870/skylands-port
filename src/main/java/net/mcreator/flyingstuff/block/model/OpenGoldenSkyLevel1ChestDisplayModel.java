package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.OpenGoldenSkyLevel1ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class OpenGoldenSkyLevel1ChestDisplayModel extends GeoModel<OpenGoldenSkyLevel1ChestDisplayItem> {
   public Identifier getAnimationResource(OpenGoldenSkyLevel1ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/chest_active.png");
   }
}
