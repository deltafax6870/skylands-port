package net.mcreator.flyingstuff.item;

import net.mcreator.flyingstuff.entity.EyeOftsProjectileEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow.Pickup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;

public class EyeOfTheSkyItem extends Item {
   public EyeOfTheSkyItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.stacksTo(64).fireResistant().rarity(Rarity.RARE));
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
            EyeOftsProjectileEntity projectile = EyeOftsProjectileEntity.shoot(world, entity, world.getRandom());
            fired = true;
            if (player.getAbilities().instabuild) {
               projectile.pickup = Pickup.CREATIVE_ONLY;
            } else if (stack.isDamageableItem()) {
               if (world instanceof ServerLevel serverLevel) {
                  stack.hurtAndBreak(1, serverLevel, player, _broken -> {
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
      ItemStack stack = ProjectileWeaponItem.getHeldProjectile(player, e -> e.getItem() == EyeOftsProjectileEntity.PROJECTILE_ITEM.getItem());
      if (stack == ItemStack.EMPTY) {
         for (int i = 0; i < player.getInventory().getNonEquipmentItems().size(); i++) {
            ItemStack teststack = (ItemStack)player.getInventory().getNonEquipmentItems().get(i);
            if (teststack != null && teststack.getItem() == EyeOftsProjectileEntity.PROJECTILE_ITEM.getItem()) {
               stack = teststack;
               break;
            }
         }
      }

      return stack;
   }
}
