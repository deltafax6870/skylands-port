package net.custom.flyingstuff.entity;

import java.util.function.IntFunction;
import net.mcreator.flyingstuff.FlyingStuffModSigns;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.ByIdMap.OutOfBoundsStrategy;
import net.minecraft.util.StringRepresentable.EnumCodec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class ModBoatEntity extends Boat {
   private static final EntityDataAccessor<Integer> DATA_ID_TYPE = SynchedEntityData.defineId(ModBoatEntity.class, EntityDataSerializers.INT);

   public ModBoatEntity(EntityType<? extends Boat> pEntityType, Level pLevel) {
      this(pEntityType, pLevel, new java.util.concurrent.atomic.AtomicReference<>());
   }

   private ModBoatEntity(EntityType<? extends Boat> entityType, Level level,
         java.util.concurrent.atomic.AtomicReference<ModBoatEntity> owner) {
      super(entityType, level, () -> owner.get().getVariantDropItem());
      owner.set(this);
   }

   public ModBoatEntity(Level level, double pX, double pY, double pZ) {
      this((EntityType<? extends Boat>)FlyingStuffModSigns.MOD_BOAT.get(), level);
      this.setPos(pX, pY, pZ);
      this.xo = pX;
      this.yo = pY;
      this.zo = pZ;
   }

   public Item getVariantDropItem() {
      return switch (this.getModVariant()) {
         case GOLDEN_LEAVES -> (Item)FlyingStuffModSigns.GOLDEN_LEAVES_BOAT.get();
         case GLACIATED -> (Item)FlyingStuffModSigns.GLACIATED_BOAT.get();
         case LAVIC -> (Item)FlyingStuffModSigns.LAVIC_BOAT.get();
         case INKY -> (Item)FlyingStuffModSigns.INKY_BOAT.get();
      };
   }

   public void setVariant(ModBoatEntity.Type pVariant) {
      this.entityData.set(DATA_ID_TYPE, pVariant.ordinal());
   }

   public ModBoatEntity.Type getModVariant() {
      return ModBoatEntity.Type.byId((Integer)this.entityData.get(DATA_ID_TYPE));
   }

   protected void defineSynchedData(Builder builder) {
      super.defineSynchedData(builder);
      builder.define(DATA_ID_TYPE, ModBoatEntity.Type.GOLDEN_LEAVES.ordinal());
   }

   protected void addAdditionalSaveData(net.minecraft.world.level.storage.ValueOutput pCompound) {
      super.addAdditionalSaveData(pCompound);
      pCompound.putString("Type", this.getModVariant().getSerializedName());
   }

   protected void readAdditionalSaveData(net.minecraft.world.level.storage.ValueInput pCompound) {
      super.readAdditionalSaveData(pCompound);
      if (pCompound.getString("Type").isPresent()) {
         this.setVariant(ModBoatEntity.Type.byName(pCompound.getStringOr("Type", "")));
      }
   }

   public static enum Type implements StringRepresentable {
      GOLDEN_LEAVES((Block)FlyingStuffModBlocks.F_IERY_PLANKS.get(), "goldenleaves"),
      GLACIATED((Block)FlyingStuffModBlocks.GLACIATED_PLANKS.get(), "glaciated"),
      LAVIC((Block)FlyingStuffModBlocks.LAVIC_PLANKS.get(), "lavic"),
      INKY((Block)FlyingStuffModBlocks.INKY_PLANKS.get(), "inky");

      private final String name;
      private final Block planks;
      public static final EnumCodec<ModBoatEntity.Type> CODEC = StringRepresentable.fromEnum(ModBoatEntity.Type::values);
      private static final IntFunction<ModBoatEntity.Type> BY_ID = ByIdMap.continuous(Enum::ordinal, values(), OutOfBoundsStrategy.ZERO);

      private Type(Block pPlanks, String pName) {
         this.name = pName;
         this.planks = pPlanks;
      }

      public String getSerializedName() {
         return this.name;
      }

      public String getName() {
         return this.name;
      }

      public Block getPlanks() {
         return this.planks;
      }

      @Override
      public String toString() {
         return this.name;
      }

      public static ModBoatEntity.Type byId(int pId) {
         return BY_ID.apply(pId);
      }

      public static ModBoatEntity.Type byName(String pName) {
         return (ModBoatEntity.Type)CODEC.byName(pName, GOLDEN_LEAVES);
      }
   }
}
