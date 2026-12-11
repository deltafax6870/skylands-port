package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.client.model.Modelfvex;
import net.mcreator.flyingstuff.entity.FriendlyVexEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class FriendlyVexRenderer extends MobRenderer<FriendlyVexEntity, LivingEntityRenderState, Modelfvex<LivingEntityRenderState>> {
   public FriendlyVexRenderer(Context context) {
      super(context, new Modelfvex(context.bakeLayer(Modelfvex.LAYER_LOCATION)), 0.5F);
   }

   public Identifier getTextureLocation(LivingEntityRenderState state) {
      return Identifier.parse("flying_stuff:textures/entities/friendlyvex.png");
   }
   @Override
   public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
}
