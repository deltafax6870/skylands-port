package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.OpenAridSkyLevel2ChestTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class OpenAridSkyLevel2ChestBlockModel extends GeoModel<OpenAridSkyLevel2ChestTileEntity> {
   public Identifier getAnimationResource(OpenAridSkyLevel2ChestTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/arid_chest_1_open.png");
   }
}
