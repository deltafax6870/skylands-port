package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.AridRewardDispenserDisplayItem;
import net.mcreator.flyingstuff.block.model.AridRewardDispenserDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class AridRewardDispenserDisplayItemRenderer extends GeoItemRenderer<AridRewardDispenserDisplayItem> {
   public AridRewardDispenserDisplayItemRenderer() {
      super(new AridRewardDispenserDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
