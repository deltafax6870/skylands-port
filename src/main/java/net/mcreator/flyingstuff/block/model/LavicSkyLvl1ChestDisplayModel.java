package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.display.LavicSkyLvl1ChestDisplayItem;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class LavicSkyLvl1ChestDisplayModel extends GeoModel<LavicSkyLvl1ChestDisplayItem> {
   public Identifier getAnimationResource(LavicSkyLvl1ChestDisplayItem animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/lavic_lvl1_chest.png");
   }
}
