package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.client.model.ModelAutomaton_boss;
import net.mcreator.flyingstuff.entity.GlaciatedSkyAutomatonEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class GlaciatedSkyAutomatonRenderer extends MobRenderer<GlaciatedSkyAutomatonEntity, LivingEntityRenderState, ModelAutomaton_boss<LivingEntityRenderState>> {
   public GlaciatedSkyAutomatonRenderer(Context context) {
      super(context, new ModelAutomaton_boss(context.bakeLayer(ModelAutomaton_boss.LAYER_LOCATION)), 0.5F);
   }

   public Identifier getTextureLocation(LivingEntityRenderState state) {
      return Identifier.parse("flying_stuff:textures/entities/sky_automaton_ice.png");
   }
   @Override
   public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
}
