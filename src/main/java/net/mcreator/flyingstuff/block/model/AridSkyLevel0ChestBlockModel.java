package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.AridSkyLevel0ChestTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class AridSkyLevel0ChestBlockModel extends GeoModel<AridSkyLevel0ChestTileEntity> {
   public Identifier getAnimationResource(AridSkyLevel0ChestTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/arid_chest_0.png");
   }
}
