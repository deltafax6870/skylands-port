package net.mcreator.flyingstuff.block.model;

import net.mcreator.flyingstuff.block.entity.LavicRewardDispenserTileEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.model.GeoModel;

public class LavicRewardDispenserBlockModel extends GeoModel<LavicRewardDispenserTileEntity> {
   public Identifier getAnimationResource(LavicRewardDispenserTileEntity animatable) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getModelResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "gambling_machine");
   }

   public Identifier getTextureResource(GeoRenderState state) {
      return Identifier.fromNamespaceAndPath("flying_stuff", "textures/block/gambling_machine_lavic.png");
   }
}
