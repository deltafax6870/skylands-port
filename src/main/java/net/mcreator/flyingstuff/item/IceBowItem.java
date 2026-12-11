package net.mcreator.flyingstuff.item;

import net.mcreator.flyingstuff.entity.IceArrowEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow.Pickup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;

public class IceBowItem extends Item {
   public IceBowItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.durability(128).rarity(Rarity.UNCOMMON));
   }

   public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
      return ItemUseAnimation.BOW;
   }

   public int getUseDuration(ItemStack itemstack, net.minecraft.world.entity.LivingEntity user) {
      return 72;
   }

   public InteractionResult use(Level world, Player entity, InteractionHand hand) {
      InteractionResult ar = InteractionResult.FAIL;
      if (entity.getAbilities().instabuild || this.findAmmo(entity) != ItemStack.EMPTY) {
         ar = InteractionResult.SUCCESS;
         entity.startUsingItem(hand);
      }

      return ar;
   }

   public boolean releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
      boolean fired = false;
      if (!world.isClientSide() && entity instanceof ServerPlayer player) {
         ItemStack stack = this.findAmmo(player);
         if (player.getAbilities().instabuild || stack != ItemStack.EMPTY) {
            IceArrowEntity projectile = IceArrowEntity.shoot(world, entity, world.getRandom());
            fired = true;
            itemstack.hurtAndBreak(1, entity, entity.getUsedItemHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            if (player.getAbilities().instabuild) {
               projectile.pickup = Pickup.CREATIVE_ONLY;
            } else if (stack.isDamageableItem()) {
               if (world instanceof ServerLevel _hurtLevel) {
                  stack.hurtAndBreak(1, _hurtLevel, player, _broken -> {
                  });
                  if (stack.isEmpty()) {
                     player.getInventory().removeItem(stack);
                  }
               }
            } else {
               stack.shrink(1);
               if (stack.isEmpty()) {
                  player.getInventory().removeItem(stack);
               }
            }
         }
      }

      return fired;
   }

   private ItemStack findAmmo(Player player) {
      ItemStack stack = ProjectileWeaponItem.getHeldProjectile(player, e -> e.getItem() == IceArrowEntity.PROJECTILE_ITEM.getItem());
      if (stack == ItemStack.EMPTY) {
         for (int i = 0; i < player.getInventory().getNonEquipmentItems().size(); i++) {
            ItemStack teststack = (ItemStack)player.getInventory().getNonEquipmentItems().get(i);
            if (teststack != null && teststack.getItem() == IceArrowEntity.PROJECTILE_ITEM.getItem()) {
               stack = teststack;
               break;
            }
         }
      }

      return stack;
   }
}
