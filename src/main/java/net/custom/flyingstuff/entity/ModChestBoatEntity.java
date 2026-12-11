package net.custom.flyingstuff.entity;

import net.mcreator.flyingstuff.FlyingStuffModSigns;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class ModChestBoatEntity extends ChestBoat {
   private static final EntityDataAccessor<Integer> DATA_ID_TYPE = SynchedEntityData.defineId(ChestBoat.class, EntityDataSerializers.INT);

   public ModChestBoatEntity(EntityType<? extends ChestBoat> pEntityType, Level pLevel) {
      this(pEntityType, pLevel, new java.util.concurrent.atomic.AtomicReference<>());
   }

   private ModChestBoatEntity(EntityType<? extends ChestBoat> entityType, Level level,
         java.util.concurrent.atomic.AtomicReference<ModChestBoatEntity> owner) {
      super(entityType, level, () -> owner.get().getVariantDropItem());
      owner.set(this);
   }

   public ModChestBoatEntity(Level level, double pX, double pY, double pZ) {
      this((EntityType<? extends ChestBoat>)FlyingStuffModSigns.MOD_CHEST_BOAT.get(), level);
      this.setPos(pX, pY, pZ);
      this.xo = pX;
      this.yo = pY;
      this.zo = pZ;
   }

   public Item getVariantDropItem() {
      switch (this.getModVariant()) {
         case GOLDEN_LEAVES:
            FlyingStuffModSigns.GOLDEN_LEAVES_CHEST_BOAT.get();
         default:
            return super.getDropItem();
      }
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
}
