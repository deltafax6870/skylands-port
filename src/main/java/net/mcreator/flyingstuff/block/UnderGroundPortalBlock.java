package net.mcreator.flyingstuff.block;

import java.util.Optional;
import net.mcreator.flyingstuff.world.teleporter.UnderGroundPortalShape;
import net.mcreator.flyingstuff.world.teleporter.UnderGroundTeleporter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class UnderGroundPortalBlock extends NetherPortalBlock {
   public UnderGroundPortalBlock() {
      super(
         Properties.of().noCollission().randomTicks().pushReaction(PushReaction.BLOCK).strength(-1.0F).sound(SoundType.GLASS).lightLevel(s -> 0).noLootTable()
      );
   }

   public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
   }

   public static void portalSpawn(Level world, BlockPos pos) {
      Optional<UnderGroundPortalShape> optional = UnderGroundPortalShape.findEmptyPortalShape(world, pos, Axis.X);
      if (optional.isPresent()) {
         optional.get().createPortalBlocks();
      }
   }

   @OnlyIn(Dist.CLIENT)
   public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
      for (int i = 0; i < 4; i++) {
         double px = (double)((float)pos.getX() + random.nextFloat());
         double py = (double)((float)pos.getY() + random.nextFloat());
         double pz = (double)((float)pos.getZ() + random.nextFloat());
         double vx = ((double)random.nextFloat() - 0.5) / 2.0;
         double vy = ((double)random.nextFloat() - 0.5) / 2.0;
         double vz = ((double)random.nextFloat() - 0.5) / 2.0;
         int j = random.nextInt(4) - 1;
         if (world.getBlockState(pos.west()).getBlock() != this && world.getBlockState(pos.east()).getBlock() != this) {
            px = (double)pos.getX() + 0.5 + 0.25 * (double)j;
            vx = (double)(random.nextFloat() * 2.0F * (float)j);
         } else {
            pz = (double)pos.getZ() + 0.5 + 0.25 * (double)j;
            vz = (double)(random.nextFloat() * 2.0F * (float)j);
         }

         world.addParticle(ParticleTypes.WHITE_ASH, px, py, pz, vx, vy, vz);
      }
   }

   public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
      if (!entity.level().isClientSide()) {
         if (entity.isOnPortalCooldown()) {
            entity.setPortalCooldown();
         } else if (entity.level().dimension() != ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("flying_stuff:under_ground"))) {
            entity.setPortalCooldown();
            this.teleportToDimension(entity, pos, ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("flying_stuff:under_ground")));
         } else {
            entity.setPortalCooldown();
            this.teleportToDimension(entity, pos, Level.OVERWORLD);
         }
      }
   }

   private void teleportToDimension(Entity entity, BlockPos pos, ResourceKey<Level> destinationType) {
      ServerLevel server = entity.getServer().getLevel(destinationType);
      if (entity.canChangeDimensions(entity.level(), server)) {
         entity.changeDimension(new UnderGroundTeleporter(server, pos).getTransition(entity));
      }
   }
}
