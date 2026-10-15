package net.mcreator.flyingstuff.procedures;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import net.mcreator.flyingstuff.FlyingStuffMod;
import net.mcreator.flyingstuff.util.CapabilityHelper;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

public class RewardDispenserProcedure {
   public static void execute(
      LevelAccessor world, double x, double y, double z, Entity entity, Item CelestiumType, String CelestiumPrefix, String RewardLootTable
   ) {
      if (entity != null && CelestiumPrefix != null && RewardLootTable != null) {
         if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == CelestiumType) {
            if ((new Object() {
               public int getAmount(LevelAccessor world, BlockPos pos, int slotid) {
                  AtomicInteger _retval = new AtomicInteger(0);
                  BlockEntity _ent = world.getBlockEntity(pos);
                  if (_ent != null) {
                     CapabilityHelper.blockItems(_ent, null).ifPresent(capability -> _retval.set(capability.getStackInSlot(slotid).getCount()));
                  }

                  return _retval.get();
               }
            }).getAmount(world, BlockPos.containing(x, y, z), 0) < 32) {
               int _value = 1;
               BlockPos _pos = BlockPos.containing(x, y, z);
               BlockState _bs = world.getBlockState(_pos);
               if (_bs.getBlock().getStateDefinition().getProperty("animation") instanceof IntegerProperty _integerProp
                  && _integerProp.getPossibleValues().contains(_value)) {
                  world.setBlock(_pos, (BlockState)_bs.setValue(_integerProp, _value), 3);
               }

               if ((entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).getCount() >= 32) {
                  BlockEntity _ent = world.getBlockEntity(BlockPos.containing(x, y, z));
                  if (_ent != null) {
                     int _slotid = 0;
                     ItemStack _setstack = new ItemStack(CelestiumType).copy();
                     _setstack.setCount(32);
                     CapabilityHelper.blockItems(_ent, null).ifPresent(capability -> {
                        if (capability instanceof IItemHandlerModifiable) {
                           ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                        }
                     });
                  }

                  (entity instanceof LivingEntity _livEntxxx ? _livEntxxx.getMainHandItem() : ItemStack.EMPTY)
                     .setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 32);
               } else {
                  BlockEntity _ent = world.getBlockEntity(BlockPos.containing(x, y, z));
                  if (_ent != null) {
                     int _slotid = 0;
                     ItemStack _setstack = new ItemStack(CelestiumType).copy();
                     _setstack.setCount(
                        (new Object() {
                              public int getAmount(LevelAccessor world, BlockPos pos, int slotid) {
                                 AtomicInteger _retval = new AtomicInteger(0);
                                 BlockEntity _ent = world.getBlockEntity(pos);
                                 if (_ent != null) {
                                    CapabilityHelper.blockItems(_ent, null).ifPresent(capability -> _retval.set(capability.getStackInSlot(slotid).getCount()));
                                 }

                                 return _retval.get();
                              }
                           }).getAmount(world, BlockPos.containing(x, y, z), 0)
                           + (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).getCount()
                     );
                     CapabilityHelper.blockItems(_ent, null).ifPresent(capability -> {
                        if (capability instanceof IItemHandlerModifiable) {
                           ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                        }
                     });
                  }

                  if (entity instanceof Player _player) {
                     ItemStack _stktoremove = new ItemStack(CelestiumType);
                     _player.getInventory()
                        .clearOrCountMatchingItems(
                           p -> _stktoremove.getItem() == p.getItem(),
                           (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).getCount(),
                           _player.inventoryMenu.getCraftSlots()
                        );
                  }
               }

               if ((new Object() {
                  public int getAmount(LevelAccessor world, BlockPos pos, int slotid) {
                     AtomicInteger _retval = new AtomicInteger(0);
                     BlockEntity _ent = world.getBlockEntity(pos);
                     if (_ent != null) {
                        CapabilityHelper.blockItems(_ent, null).ifPresent(capability -> _retval.set(capability.getStackInSlot(slotid).getCount()));
                     }

                     return _retval.get();
                  }
               }).getAmount(world, BlockPos.containing(x, y, z), 0) >= 32) {
                  int var21 = 2;
                  _pos = BlockPos.containing(x, y, z);
                  _bs = world.getBlockState(_pos);
                  if (_bs.getBlock().getStateDefinition().getProperty("animation") instanceof IntegerProperty _integerProp
                     && _integerProp.getPossibleValues().contains(Integer.valueOf(var21))) {
                     world.setBlock(_pos, (BlockState)_bs.setValue(_integerProp, Integer.valueOf(var21)), 3);
                  }

                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).setCount(0);
                  BlockEntity _entx = world.getBlockEntity(BlockPos.containing(x, y, z));
                  if (_entx != null) {
                     int _slotid = 0;
                     ItemStack _setstack = new ItemStack(CelestiumType).copy();
                     _setstack.setCount(0);
                     CapabilityHelper.blockItems(_entx, null).ifPresent(capability -> {
                        if (capability instanceof IItemHandlerModifiable) {
                           ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                        }
                     });
                  }

                  FlyingStuffMod.queueServerWork(
                     43,
                     () -> {
                        if (entity instanceof ServerPlayer _playerx) {
                           AdvancementHolder _adv = _playerx.server.getAdvancements().get(ResourceLocation.parse("flying_stuff:gambling"));
                           AdvancementProgress _ap = _playerx.getAdvancements().getOrStartProgress(_adv);
                           if (!_ap.isDone()) {
                              for (String criteria : _ap.getRemainingCriteria()) {
                                 _playerx.getAdvancements().award(_adv, criteria);
                              }
                           }
                        }

                        for (int index0 = 0; index0 < Mth.nextInt(RandomSource.create(), 2, 6); index0++) {
                           if (world instanceof ServerLevel _level) {
                              ItemEntity entityToSpawn = new ItemEntity(
                                 _level,
                                 x,
                                 y,
                                 z,
                                 new ItemStack(
                                    BuiltInRegistries.ITEM
                                       .getOrCreateTag(ItemTags.create(ResourceLocation.parse(RewardLootTable.toLowerCase(Locale.ENGLISH))))
                                       .getRandomElement(RandomSource.create())
                                       .<ItemLike>map(Holder::value)
                                       .orElse(Items.AIR)
                                 )
                              );
                              entityToSpawn.setPickUpDelay(5);
                              _level.addFreshEntity(entityToSpawn);
                           }
                        }
                     }
                  );
               }
            } else {
               int _valuex = 2;
               BlockPos _posx = BlockPos.containing(x, y, z);
               BlockState _bsx = world.getBlockState(_posx);
               if (_bsx.getBlock().getStateDefinition().getProperty("animation") instanceof IntegerProperty _integerProp
                  && _integerProp.getPossibleValues().contains(_valuex)) {
                  world.setBlock(_posx, (BlockState)_bsx.setValue(_integerProp, _valuex), 3);
               }

               (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).setCount(0);
               BlockEntity _entx = world.getBlockEntity(BlockPos.containing(x, y, z));
               if (_entx != null) {
                  int _slotid = 0;
                  ItemStack _setstack = new ItemStack(CelestiumType).copy();
                  _setstack.setCount(0);
                  CapabilityHelper.blockItems(_entx, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                     }
                  });
               }

               FlyingStuffMod.queueServerWork(
                  43,
                  () -> {
                     if (entity instanceof ServerPlayer _playerx) {
                        AdvancementHolder _adv = _playerx.server.getAdvancements().get(ResourceLocation.parse("flying_stuff:gambling"));
                        AdvancementProgress _ap = _playerx.getAdvancements().getOrStartProgress(_adv);
                        if (!_ap.isDone()) {
                           for (String criteria : _ap.getRemainingCriteria()) {
                              _playerx.getAdvancements().award(_adv, criteria);
                           }
                        }
                     }

                     for (int index1 = 0; index1 < Mth.nextInt(RandomSource.create(), 2, 6); index1++) {
                        if (world instanceof ServerLevel _level) {
                           ItemEntity entityToSpawn = new ItemEntity(
                              _level,
                              x,
                              y,
                              z,
                              new ItemStack(
                                 BuiltInRegistries.ITEM
                                    .getOrCreateTag(ItemTags.create(ResourceLocation.parse(RewardLootTable.toLowerCase(Locale.ENGLISH))))
                                    .getRandomElement(RandomSource.create())
                                    .<ItemLike>map(Holder::value)
                                    .orElse(Items.AIR)
                              )
                           );
                           entityToSpawn.setPickUpDelay(5);
                           _level.addFreshEntity(entityToSpawn);
                        }
                     }
                  }
               );
            }
         } else if (entity instanceof Player _player && !_player.level().isClientSide()) {
            _player.displayClientMessage(Component.literal("Needs " + (32 - (new Object() {
               public int getAmount(LevelAccessor world, BlockPos pos, int slotid) {
                  AtomicInteger _retval = new AtomicInteger(0);
                  BlockEntity _ent = world.getBlockEntity(pos);
                  if (_ent != null) {
                     CapabilityHelper.blockItems(_ent, null).ifPresent(capability -> _retval.set(capability.getStackInSlot(slotid).getCount()));
                  }

                  return _retval.get();
               }
            }).getAmount(world, BlockPos.containing(x, y, z), 0)) + CelestiumPrefix + "Celestium To Dispense Rewards"), true);
         }
      }
   }
}
