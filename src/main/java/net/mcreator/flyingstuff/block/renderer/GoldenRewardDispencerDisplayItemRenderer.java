package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.GoldenRewardDispencerDisplayItem;
import net.mcreator.flyingstuff.block.model.GoldenRewardDispencerDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class GoldenRewardDispencerDisplayItemRenderer extends GeoItemRenderer<GoldenRewardDispencerDisplayItem> {
   public GoldenRewardDispencerDisplayItemRenderer() {
      super(new GoldenRewardDispencerDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
