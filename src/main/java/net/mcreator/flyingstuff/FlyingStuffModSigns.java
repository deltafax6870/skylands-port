package net.mcreator.flyingstuff;

import net.custom.flyingstuff.blocks.mHangingSignBlock;
import net.custom.flyingstuff.blocks.mStandingSignBlock;
import net.custom.flyingstuff.blocks.mWallHangingSignBlock;
import net.custom.flyingstuff.blocks.mWallSignBlock;
import net.custom.flyingstuff.blocks.signs.ModHangingSignBlockEntity;
import net.custom.flyingstuff.blocks.signs.ModSignBlockEntity;
import net.custom.flyingstuff.entity.ModBoatEntity;
import net.custom.flyingstuff.entity.ModChestBoatEntity;
import net.custom.flyingstuff.item.ModBoatItem;
import net.custom.flyingstuff.util.WoodTypes;
import net.mcreator.flyingstuff.init.FlyingStuffModBlockEntities;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.mcreator.flyingstuff.init.FlyingStuffModEntities;
import net.mcreator.flyingstuff.init.FlyingStuffModItems;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@EventBusSubscriber(
)
public class FlyingStuffModSigns {
   public static final DeferredHolder<Block, Block> GOLDEN_LEAVES_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("golden_leaves_sign", properties -> new mStandingSignBlock(WoodTypes.GOLDEN_LEAVES, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
   public static final DeferredHolder<Block, Block> GOLDEN_LEAVES_WALL_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("golden_leaves_wall_sign", properties -> new mWallSignBlock(WoodTypes.GOLDEN_LEAVES, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
   public static final DeferredHolder<Block, Block> GOLDEN_LEAVES_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("golden_leaves_hanging_sign", properties -> new mHangingSignBlock(WoodTypes.GOLDEN_LEAVES, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
   public static final DeferredHolder<Block, Block> GOLDEN_LEAVES_WALL_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock(
         "golden_leaves_hanging_wall_sign", properties -> new mWallHangingSignBlock(WoodTypes.GOLDEN_LEAVES, properties)
      , () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));
   public static final DeferredHolder<Block, Block> GLACIATED_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("glaciated_sign", properties -> new mStandingSignBlock(WoodTypes.GLACIATED, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
   public static final DeferredHolder<Block, Block> GLACIATED_WALL_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("glaciated_wall_sign", properties -> new mWallSignBlock(WoodTypes.GLACIATED, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
   public static final DeferredHolder<Block, Block> GLACIATED_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("glaciated_hanging_sign", properties -> new mHangingSignBlock(WoodTypes.GLACIATED, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
   public static final DeferredHolder<Block, Block> GLACIATED_WALL_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("glaciated_hanging_wall_sign", properties -> new mWallHangingSignBlock(WoodTypes.GLACIATED, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));
   public static final DeferredHolder<Block, Block> LAVIC_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("lavic_sign", properties -> new mStandingSignBlock(WoodTypes.LAVIC, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
   public static final DeferredHolder<Block, Block> LAVIC_WALL_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("lavic_wall_sign", properties -> new mWallSignBlock(WoodTypes.LAVIC, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
   public static final DeferredHolder<Block, Block> LAVIC_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("lavic_hanging_sign", properties -> new mHangingSignBlock(WoodTypes.LAVIC, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
   public static final DeferredHolder<Block, Block> LAVIC_WALL_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("lavic_hanging_wall_sign", properties -> new mWallHangingSignBlock(WoodTypes.LAVIC, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));
   public static final DeferredHolder<Block, Block> INKY_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("inky_sign", properties -> new mStandingSignBlock(WoodTypes.INKY, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
   public static final DeferredHolder<Block, Block> INKY_WALL_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("inky_wall_sign", properties -> new mWallSignBlock(WoodTypes.INKY, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
   public static final DeferredHolder<Block, Block> INKY_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("inky_hanging_sign", properties -> new mHangingSignBlock(WoodTypes.INKY, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
   public static final DeferredHolder<Block, Block> INKY_WALL_HANGING_SIGN = FlyingStuffModBlocks.REGISTRY
      .registerBlock("inky_hanging_wall_sign", properties -> new mWallHangingSignBlock(WoodTypes.INKY, properties), () -> net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ModSignBlockEntity>> MOD_SIGN = FlyingStuffModBlockEntities.REGISTRY
      .register(
         "mod_sign",
         () -> new BlockEntityType<>(
                  ModSignBlockEntity::new,
                  new Block[]{
                     (Block)GOLDEN_LEAVES_SIGN.get(),
                     (Block)GOLDEN_LEAVES_WALL_SIGN.get(),
                     (Block)GLACIATED_SIGN.get(),
                     (Block)GLACIATED_WALL_SIGN.get(),
                     (Block)LAVIC_SIGN.get(),
                     (Block)LAVIC_WALL_SIGN.get(),
                     (Block)INKY_SIGN.get(),
                     (Block)INKY_WALL_SIGN.get()
                  }
               )
      );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ModHangingSignBlockEntity>> MOD_HANGING_SIGN = FlyingStuffModBlockEntities.REGISTRY
      .register(
         "mod_hanging_sign",
         () -> new BlockEntityType<>(
                  ModHangingSignBlockEntity::new,
                  new Block[]{
                     (Block)GOLDEN_LEAVES_HANGING_SIGN.get(),
                     (Block)GOLDEN_LEAVES_WALL_HANGING_SIGN.get(),
                     (Block)GLACIATED_HANGING_SIGN.get(),
                     (Block)GLACIATED_WALL_HANGING_SIGN.get(),
                     (Block)LAVIC_HANGING_SIGN.get(),
                     (Block)LAVIC_WALL_HANGING_SIGN.get(),
                     (Block)INKY_HANGING_SIGN.get(),
                     (Block)INKY_WALL_HANGING_SIGN.get()
                  }
               )
      );
   public static final DeferredHolder<EntityType<?>, EntityType<ModBoatEntity>> MOD_BOAT = FlyingStuffModEntities.REGISTRY
      .register(
         "mod_boat", () -> net.minecraft.world.entity.EntityType.Builder.<ModBoatEntity>of(ModBoatEntity::new, MobCategory.MISC).sized(1.375F, 0.5625F).build(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, net.minecraft.resources.Identifier.fromNamespaceAndPath("flying_stuff", "mod_boat")))
      );
   public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoatEntity>> MOD_CHEST_BOAT = FlyingStuffModEntities.REGISTRY
      .register(
         "mod_chest_boat",
         () -> net.minecraft.world.entity.EntityType.Builder.<ModChestBoatEntity>of(ModChestBoatEntity::new, MobCategory.MISC).sized(1.375F, 0.5625F).build(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, net.minecraft.resources.Identifier.fromNamespaceAndPath("flying_stuff", "mod_chest_boat")))
      );
   public static final DeferredHolder<Item, Item> GOLDEN_LEAVES_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "golden_leaves_sign",
         properties -> new SignItem((Block)GOLDEN_LEAVES_SIGN.get(), (Block)GOLDEN_LEAVES_WALL_SIGN.get(), properties.stacksTo(16))
      );
   public static final DeferredHolder<Item, Item> GOLDEN_LEAVES_HANGING_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "golden_leaves_hanging_sign",
         properties -> new HangingSignItem(
               (Block)GOLDEN_LEAVES_HANGING_SIGN.get(),
               (Block)GOLDEN_LEAVES_WALL_HANGING_SIGN.get(),
               properties.stacksTo(16)
            )
      );
   public static final DeferredHolder<Item, Item> GLACIATED_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "glaciated_sign",
         properties -> new SignItem((Block)GLACIATED_SIGN.get(), (Block)GLACIATED_WALL_SIGN.get(), properties.stacksTo(16))
      );
   public static final DeferredHolder<Item, Item> GLACIATED_HANGING_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "glaciated_hanging_sign",
         properties -> new HangingSignItem(
               (Block)GLACIATED_HANGING_SIGN.get(), (Block)GLACIATED_WALL_HANGING_SIGN.get(), properties.stacksTo(16)
            )
      );
   public static final DeferredHolder<Item, Item> LAVIC_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "lavic_sign", properties -> new SignItem((Block)LAVIC_SIGN.get(), (Block)LAVIC_WALL_SIGN.get(), properties.stacksTo(16))
      );
   public static final DeferredHolder<Item, Item> LAVIC_HANGING_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "lavic_hanging_sign",
         properties -> new HangingSignItem(
               (Block)LAVIC_HANGING_SIGN.get(), (Block)LAVIC_WALL_HANGING_SIGN.get(), properties.stacksTo(16)
            )
      );
   public static final DeferredHolder<Item, Item> INKY_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "inky_sign", properties -> new SignItem((Block)INKY_SIGN.get(), (Block)INKY_WALL_SIGN.get(), properties.stacksTo(16))
      );
   public static final DeferredHolder<Item, Item> INKY_HANGING_SIGN_ITEM = FlyingStuffModItems.REGISTRY
      .registerItem(
         "inky_hanging_sign",
         properties -> new HangingSignItem(
               (Block)INKY_HANGING_SIGN.get(), (Block)INKY_WALL_HANGING_SIGN.get(), properties.stacksTo(16)
            )
      );
   public static final DeferredHolder<Item, Item> GOLDEN_LEAVES_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("golden_leaves_boat", properties -> new ModBoatItem(false, ModBoatEntity.Type.GOLDEN_LEAVES, properties));
   public static final DeferredHolder<Item, Item> GOLDEN_LEAVES_CHEST_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("golden_leaves_chest_boat", properties -> new ModBoatItem(true, ModBoatEntity.Type.GOLDEN_LEAVES, properties));
   public static final DeferredHolder<Item, Item> GLACIATED_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("glaciated_boat", properties -> new ModBoatItem(false, ModBoatEntity.Type.GLACIATED, properties));
   public static final DeferredHolder<Item, Item> GLACIATED_CHEST_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("glaciated_chest_boat", properties -> new ModBoatItem(true, ModBoatEntity.Type.GLACIATED, properties));
   public static final DeferredHolder<Item, Item> LAVIC_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("lavic_boat", properties -> new ModBoatItem(false, ModBoatEntity.Type.LAVIC, properties));
   public static final DeferredHolder<Item, Item> LAVIC_CHEST_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("lavic_chest_boat", properties -> new ModBoatItem(true, ModBoatEntity.Type.LAVIC, properties));
   public static final DeferredHolder<Item, Item> INKY_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("inky_boat", properties -> new ModBoatItem(false, ModBoatEntity.Type.INKY, properties));
   public static final DeferredHolder<Item, Item> INKY_CHEST_BOAT = FlyingStuffModItems.REGISTRY
      .registerItem("inky_chest_boat", properties -> new ModBoatItem(true, ModBoatEntity.Type.INKY, properties));

   public static void register(IEventBus eventBus) {
   }

   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      new FlyingStuffModSigns();
   }

   @EventBusSubscriber
   private static class ForgeBusEvents {
      @SubscribeEvent
      public static void serverLoad(ServerStartingEvent event) {
      }
      @SubscribeEvent
      public static void clientLoad(FMLClientSetupEvent event) {
         Sheets.addWoodType(WoodTypes.GOLDEN_LEAVES);
         Sheets.addWoodType(WoodTypes.GLACIATED);
         Sheets.addWoodType(WoodTypes.LAVIC);
         Sheets.addWoodType(WoodTypes.INKY);
      }
   }
}
