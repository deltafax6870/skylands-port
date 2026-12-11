package net.mcreator.flyingstuff.init;

import net.mcreator.flyingstuff.block.entity.AbyssalDoorTileEntity;
import net.mcreator.flyingstuff.block.entity.AridRewardDispenserTileEntity;
import net.mcreator.flyingstuff.block.entity.AridSkyLevel0ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.AridSkyLevel2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.GlaciatedRewardDispenserTileEntity;
import net.mcreator.flyingstuff.block.entity.GlaciatedSkyLevel1ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.GlaciatedSkyLevel2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.GoldenRewardDispencerTileEntity;
import net.mcreator.flyingstuff.block.entity.GoldenSkyLevel1ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.GoldenSkyLevel2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.LavicRewardDispenserTileEntity;
import net.mcreator.flyingstuff.block.entity.LavicSkyLvl1ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.LavicSkyLvl2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenAridSkyLevel0ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenAridSkyLevel2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenGlaciatedSkyLevel1ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenGlaciatedSkyLevel2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenGlaciatedSkyLvl2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenGoldenSkyLevel1ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenGoldenSkyLevel2ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.OpenLavicSkyLvl1ChestTileEntity;
import net.mcreator.flyingstuff.block.entity.ProtoChestTileEntity;
import net.mcreator.flyingstuff.block.entity.WalkableAbyssalDoorTileEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityType.BlockEntitySupplier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FlyingStuffModBlockEntities {
   public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, "flying_stuff");
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GoldenSkyLevel1ChestTileEntity>> GOLDEN_SKY_LEVEL_1_CHEST = REGISTRY.register(
      "golden_sky_level_1_chest",
      () -> new BlockEntityType<GoldenSkyLevel1ChestTileEntity>(GoldenSkyLevel1ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.GOLDEN_SKY_LEVEL_1_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenGoldenSkyLevel1ChestTileEntity>> OPEN_GOLDEN_SKY_LEVEL_1_CHEST = REGISTRY.register(
      "open_golden_sky_level_1_chest",
      () -> new BlockEntityType<OpenGoldenSkyLevel1ChestTileEntity>(OpenGoldenSkyLevel1ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_GOLDEN_SKY_LEVEL_1_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GoldenSkyLevel2ChestTileEntity>> GOLDEN_SKY_LEVEL_2_CHEST = REGISTRY.register(
      "golden_sky_level_2_chest",
      () -> new BlockEntityType<GoldenSkyLevel2ChestTileEntity>(GoldenSkyLevel2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.GOLDEN_SKY_LEVEL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenGoldenSkyLevel2ChestTileEntity>> OPEN_GOLDEN_SKY_LEVEL_2_CHEST = REGISTRY.register(
      "open_golden_sky_level_2_chest",
      () -> new BlockEntityType<OpenGoldenSkyLevel2ChestTileEntity>(OpenGoldenSkyLevel2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_GOLDEN_SKY_LEVEL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlaciatedSkyLevel1ChestTileEntity>> GLACIATED_SKY_LEVEL_1_CHEST = REGISTRY.register(
      "glaciated_sky_level_1_chest",
      () -> new BlockEntityType<GlaciatedSkyLevel1ChestTileEntity>(GlaciatedSkyLevel1ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.GLACIATED_SKY_LEVEL_1_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenGlaciatedSkyLevel1ChestTileEntity>> OPEN_GLACIATED_SKY_LEVEL_1_CHEST = REGISTRY.register(
      "open_glaciated_sky_level_1_chest",
      () -> new BlockEntityType<OpenGlaciatedSkyLevel1ChestTileEntity>(OpenGlaciatedSkyLevel1ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_GLACIATED_SKY_LEVEL_1_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlaciatedSkyLevel2ChestTileEntity>> GLACIATED_SKY_LEVEL_2_CHEST = REGISTRY.register(
      "glaciated_sky_level_2_chest",
      () -> new BlockEntityType<GlaciatedSkyLevel2ChestTileEntity>(GlaciatedSkyLevel2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.GLACIATED_SKY_LEVEL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenGlaciatedSkyLevel2ChestTileEntity>> OPEN_GLACIATED_SKY_LEVEL_2_CHEST = REGISTRY.register(
      "open_glaciated_sky_level_2_chest",
      () -> new BlockEntityType<OpenGlaciatedSkyLevel2ChestTileEntity>(OpenGlaciatedSkyLevel2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_GLACIATED_SKY_LEVEL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LavicSkyLvl1ChestTileEntity>> LAVIC_SKY_LVL_1_CHEST = REGISTRY.register(
      "lavic_sky_lvl_1_chest",
      () -> new BlockEntityType<LavicSkyLvl1ChestTileEntity>(LavicSkyLvl1ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.LAVIC_SKY_LVL_1_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenLavicSkyLvl1ChestTileEntity>> OPEN_LAVIC_SKY_LVL_1_CHEST = REGISTRY.register(
      "open_lavic_sky_lvl_1_chest",
      () -> new BlockEntityType<OpenLavicSkyLvl1ChestTileEntity>(OpenLavicSkyLvl1ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_LAVIC_SKY_LVL_1_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LavicSkyLvl2ChestTileEntity>> LAVIC_SKY_LVL_2_CHEST = REGISTRY.register(
      "lavic_sky_lvl_2_chest",
      () -> new BlockEntityType<LavicSkyLvl2ChestTileEntity>(LavicSkyLvl2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.LAVIC_SKY_LVL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenGlaciatedSkyLvl2ChestTileEntity>> OPEN_LAVIC_SKY_LVL_2_CHEST = REGISTRY.register(
      "open_lavic_sky_lvl_2_chest",
      () -> new BlockEntityType<OpenGlaciatedSkyLvl2ChestTileEntity>(OpenGlaciatedSkyLvl2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_LAVIC_SKY_LVL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AridSkyLevel0ChestTileEntity>> ARID_SKY_LEVEL_0_CHEST = REGISTRY.register(
      "arid_sky_level_0_chest",
      () -> new BlockEntityType<AridSkyLevel0ChestTileEntity>(AridSkyLevel0ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.ARID_SKY_LEVEL_0_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenAridSkyLevel0ChestTileEntity>> OPEN_ARID_SKY_LEVEL_0_CHEST = REGISTRY.register(
      "open_arid_sky_level_0_chest",
      () -> new BlockEntityType<OpenAridSkyLevel0ChestTileEntity>(OpenAridSkyLevel0ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_ARID_SKY_LEVEL_0_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AridSkyLevel2ChestTileEntity>> ARID_SKY_LEVEL_2_CHEST = REGISTRY.register(
      "arid_sky_level_2_chest",
      () -> new BlockEntityType<AridSkyLevel2ChestTileEntity>(AridSkyLevel2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.ARID_SKY_LEVEL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OpenAridSkyLevel2ChestTileEntity>> OPEN_ARID_SKY_LEVEL_2_CHEST = REGISTRY.register(
      "open_arid_sky_level_2_chest",
      () -> new BlockEntityType<OpenAridSkyLevel2ChestTileEntity>(OpenAridSkyLevel2ChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.OPEN_ARID_SKY_LEVEL_2_CHEST.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GoldenRewardDispencerTileEntity>> GOLDEN_REWARD_DISPENCER = REGISTRY.register(
      "golden_reward_dispencer",
      () -> new BlockEntityType<GoldenRewardDispencerTileEntity>(GoldenRewardDispencerTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.GOLDEN_REWARD_DISPENCER.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlaciatedRewardDispenserTileEntity>> GLACIATED_REWARD_DISPENSER = REGISTRY.register(
      "glaciated_reward_dispenser",
      () -> new BlockEntityType<GlaciatedRewardDispenserTileEntity>(GlaciatedRewardDispenserTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.GLACIATED_REWARD_DISPENSER.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LavicRewardDispenserTileEntity>> LAVIC_REWARD_DISPENSER = REGISTRY.register(
      "lavic_reward_dispenser",
      () -> new BlockEntityType<LavicRewardDispenserTileEntity>(LavicRewardDispenserTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.LAVIC_REWARD_DISPENSER.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AridRewardDispenserTileEntity>> ARID_REWARD_DISPENSER = REGISTRY.register(
      "arid_reward_dispenser",
      () -> new BlockEntityType<AridRewardDispenserTileEntity>(AridRewardDispenserTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.ARID_REWARD_DISPENSER.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AbyssalDoorTileEntity>> ABYSSAL_DOOR = REGISTRY.register(
      "abyssal_door", () -> new BlockEntityType<AbyssalDoorTileEntity>(AbyssalDoorTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.ABYSSAL_DOOR.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WalkableAbyssalDoorTileEntity>> WALKABLE_ABYSSAL_DOOR = REGISTRY.register(
      "walkable_abyssal_door",
      () -> new BlockEntityType<WalkableAbyssalDoorTileEntity>(WalkableAbyssalDoorTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.WALKABLE_ABYSSAL_DOOR.get()})
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ProtoChestTileEntity>> PROTO_CHEST = REGISTRY.register(
      "proto_chest", () -> new BlockEntityType<ProtoChestTileEntity>(ProtoChestTileEntity::new, new Block[]{(Block)FlyingStuffModBlocks.PROTO_CHEST.get()})
   );

   private static DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> register(
      String registryname, DeferredHolder<Block, Block> block, BlockEntitySupplier<?> supplier
   ) {
      return REGISTRY.register(registryname, () -> new BlockEntityType<>(supplier, new Block[]{(Block)block.get()}));
   }
}
