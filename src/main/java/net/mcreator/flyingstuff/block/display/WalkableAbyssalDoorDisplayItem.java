package net.mcreator.flyingstuff.block.display;

import java.util.function.Consumer;
import net.mcreator.flyingstuff.block.renderer.WalkableAbyssalDoorDisplayItemRenderer;
import com.geckolib.renderer.GeoItemRenderer;
import com.geckolib.animatable.client.GeoRenderProvider;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.block.Block;
import com.geckolib.animatable.GeoItem;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.state.AnimationTest;
import com.geckolib.animation.object.PlayState;
import com.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import com.geckolib.util.GeckoLibUtil;

public class WalkableAbyssalDoorDisplayItem extends BlockItem implements GeoItem {
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public WalkableAbyssalDoorDisplayItem(Block block, Properties settings) {
      super(block, settings);
   }

   private PlayState predicate(AnimationTest<WalkableAbyssalDoorDisplayItem> event) {
      return PlayState.CONTINUE;
   }

   public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
      consumer.accept(new GeoRenderProvider() {
         private final GeoItemRenderer<?> renderer = new WalkableAbyssalDoorDisplayItemRenderer();

         public GeoItemRenderer<?> getGeoItemRenderer() {
            return this.renderer;
         }
      });
   }

   public void registerControllers(ControllerRegistrar data) {
      data.add(new AnimationController[]{new AnimationController<WalkableAbyssalDoorDisplayItem>( "controller", 0, this::predicate)});
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }
}
