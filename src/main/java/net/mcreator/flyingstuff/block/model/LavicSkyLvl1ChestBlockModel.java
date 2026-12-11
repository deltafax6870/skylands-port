package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.LavicSkyLvl1ChestTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class LavicSkyLvl1ChestBlockModel extends GeoModel<LavicSkyLvl1ChestTileEntity> {
   public Identifier getAnimationResource(LavicSkyLvl1ChestTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "golden_sky_chest_lvl1");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/lavic_lvl1_chest.png");
   }
}
