package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.GoldenSkyLevel2ChestTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class GoldenSkyLevel2ChestBlockModel extends GeoModel<GoldenSkyLevel2ChestTileEntity> {
   public Identifier getAnimationResource(GoldenSkyLevel2ChestTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/level2chest.png");
   }
}
