package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.client.model.ModelAutomaton;
import net.mcreator.flyingstuff.entity.SkyAutomatonEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class SkyAutomatonRenderer extends MobRenderer<SkyAutomatonEntity, LivingEntityRenderState, ModelAutomaton<LivingEntityRenderState>> {
   public SkyAutomatonRenderer(Context context) {
      super(context, new ModelAutomaton(context.bakeLayer(ModelAutomaton.LAYER_LOCATION)), 0.5F);
   }

   public Identifier getTextureLocation(LivingEntityRenderState state) {
      return Identifier.parse("flying_stuff:textures/entities/sky_automaton.png");
   }
   @Override
   public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
}
