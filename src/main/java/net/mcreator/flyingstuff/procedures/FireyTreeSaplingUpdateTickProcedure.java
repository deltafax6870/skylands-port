package net.mcreator.flyingstuff.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public class FireyTreeSaplingUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double treetipe = 0.0;
      if (Mth.nextInt(RandomSource.create(), 1, 6) <= 1) {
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
