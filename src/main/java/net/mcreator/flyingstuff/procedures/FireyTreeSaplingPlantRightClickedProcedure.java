package net.mcreator.flyingstuff.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public class FireyTreeSaplingPlantRightClickedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         double treetipe = 0.0;
         if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.BONE_MEAL) {
            if (world instanceof ServerLevel _level) {
               _level.sendParticles(
                  ParticleTypes.HAPPY_VILLAGER,
                  Mth.nextDouble(RandomSource.create(), -1.0, 1.0) + x,
                  Mth.nextDouble(RandomSource.create(), -1.0, 1.0) + y,
                  Mth.nextDouble(RandomSource.create(), -1.0, 1.0) + z,
                  5,
                  Mth.nextDouble(RandomSource.create(), -1.0, 1.0),
                  Mth.nextDouble(RandomSource.create(), -1.0, 1.0),
                  Mth.nextDouble(RandomSource.create(), -1.0, 1.0),
                  0.1
               );
            }

            if (Mth.nextInt(RandomSource.create(), 1, 8) <= 1) {
               treetipe = (double)Mth.nextInt(RandomSource.create(), 1, 3);
               if (treetipe == 1.0) {
                  if (world instanceof ServerLevel _serverworld) {
                     StructureTemplate template = _serverworld.getStructureManager()
                        .getOrCreate(ResourceLocation.fromNamespaceAndPath("flying_stuff", "golden_leaves_tree0"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworld,
                           BlockPos.containing(x - 2.0, y, z - 1.0),
                           BlockPos.containing(x - 2.0, y, z - 1.0),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworld.random,
                           3
                        );
                     }
                  }
               } else if (treetipe == 2.0) {
                  if (world instanceof ServerLevel _serverworldx) {
                     StructureTemplate template = _serverworldx.getStructureManager()
                        .getOrCreate(ResourceLocation.fromNamespaceAndPath("flying_stuff", "golden_leaves_tree1"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldx,
                           BlockPos.containing(x - 2.0, y, z - 2.0),
                           BlockPos.containing(x - 2.0, y, z - 2.0),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldx.random,
                           3
                        );
                     }
                  }
               } else if (treetipe == 3.0 && world instanceof ServerLevel _serverworldxx) {
                  StructureTemplate template = _serverworldxx.getStructureManager()
                     .getOrCreate(ResourceLocation.fromNamespaceAndPath("flying_stuff", "golden_leaves_tree2"));
                  if (template != null) {
                     template.placeInWorld(
                        _serverworldxx,
                        BlockPos.containing(x - 3.0, y, z - 3.0),
                        BlockPos.containing(x - 3.0, y, z - 3.0),
                        new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                        _serverworldxx.random,
                        3
                     );
                  }
               }
            }
         }
      }
   }
}
