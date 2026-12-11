package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.client.model.ModelAutomatondesert;
import net.mcreator.flyingstuff.entity.AridSkyAutomatonEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class AridSkyAutomatonRenderer extends MobRenderer<AridSkyAutomatonEntity, LivingEntityRenderState, ModelAutomatondesert<LivingEntityRenderState>> {
   public AridSkyAutomatonRenderer(Context context) {
      super(context, new ModelAutomatondesert(context.bakeLayer(ModelAutomatondesert.LAYER_LOCATION)), 0.5F);
   }

   public Identifier getTextureLocation(LivingEntityRenderState state) {
      return Identifier.parse("flying_stuff:textures/entities/desertic_sky_automaton.png");
   }
   @Override
   public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
}
