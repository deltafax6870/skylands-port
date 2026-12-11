package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.OpenLavicSkyLvl1ChestTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class OpenLavicSkyLvl1ChestBlockModel extends GeoModel<OpenLavicSkyLvl1ChestTileEntity> {
   public Identifier getAnimationResource(OpenLavicSkyLvl1ChestTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/lavic_lvl1_chest_open.png");
   }
}
