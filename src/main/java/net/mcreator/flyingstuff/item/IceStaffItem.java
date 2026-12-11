package net.mcreator.flyingstuff.item;

import java.util.List;
import net.mcreator.flyingstuff.entity.IcebombEntity;
import net.mcreator.flyingstuff.procedures.IceStaffPlayerFinishesUsingItemProcedure;
import net.minecraft.network.chat.Component;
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
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.level.Level;

public class IceStaffItem extends Item {
   public IceStaffItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.durability(100).rarity(Rarity.RARE));
   }

   public int getUseDuration(ItemStack itemstack, net.minecraft.world.entity.LivingEntity user) {
      return 72000;
   }

   public void appendHoverText(ItemStack itemstack, TooltipContext context, net.minecraft.world.item.component.TooltipDisplay display, java.util.function.Consumer<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, context, display, list, flag);
      list.accept(Component.literal("requires crystalized ice to use"));
   }

   public InteractionResult use(Level world, Player entity, InteractionHand hand) {
      InteractionResult ar = InteractionResult.FAIL;
      if (entity.getAbilities().instabuild || this.findAmmo(entity) != ItemStack.EMPTY) {
         ar = InteractionResult.SUCCESS;
         entity.startUsingItem(hand);
      }

      IceStaffPlayerFinishesUsingItemProcedure.execute(entity, entity.getItemInHand(hand));
      return ar;
   }

   public boolean releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
      boolean fired = false;
      if (!world.isClientSide() && entity instanceof ServerPlayer player) {
         ItemStack stack = this.findAmmo(player);
         if (player.getAbilities().instabuild || stack != ItemStack.EMPTY) {
            IcebombEntity projectile = IcebombEntity.shoot(world, entity, world.getRandom());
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
      ItemStack stack = ProjectileWeaponItem.getHeldProjectile(player, e -> e.getItem() == IcebombEntity.PROJECTILE_ITEM.getItem());
      if (stack == ItemStack.EMPTY) {
         for (int i = 0; i < player.getInventory().getNonEquipmentItems().size(); i++) {
            ItemStack teststack = (ItemStack)player.getInventory().getNonEquipmentItems().get(i);
            if (teststack != null && teststack.getItem() == IcebombEntity.PROJECTILE_ITEM.getItem()) {
               stack = teststack;
               break;
            }
         }
      }

      return stack;
   }
}
