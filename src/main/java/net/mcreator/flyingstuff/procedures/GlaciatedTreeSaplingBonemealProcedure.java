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

public class GlaciatedTreeSaplingBonemealProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.BONE_MEAL) {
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

         if (Mth.nextInt(RandomSource.create(), 1, 8) <= 1 && world instanceof ServerLevel _serverworld) {
            StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("flying_stuff", "ice_tree"));
            if (template != null) {
               template.placeInWorld(
                  _serverworld,
                  BlockPos.containing(x - 4.0, y, z - 5.0),
                  BlockPos.containing(x - 4.0, y, z - 5.0),
                  new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                  _serverworld.random,
                  3
               );
            }
         }
      }
   }
}
