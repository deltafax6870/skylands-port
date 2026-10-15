package net.mcreator.flyingstuff.item;

import net.mcreator.flyingstuff.procedures.PearlecentSwordOfTheSkyLivingEntityIsHitWithToolProcedure;
import net.mcreator.flyingstuff.procedures.PearlecentSwordOfTheSkyRightclickedOnBlockProcedure;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class PearlecentSwordOfTheSkyItem extends SwordItem {
   public PearlecentSwordOfTheSkyItem() {
      super(
         new Tier() {
            public int getUses() {
               return 169;
            }

            public float getSpeed() {
               return 2.0F;
            }

            public float getAttackDamageBonus() {
               return 6.0F;
            }

            public TagKey<Block> getIncorrectBlocksForDrops() {
               return BlockTags.INCORRECT_FOR_STONE_TOOL;
            }

            public int getEnchantmentValue() {
               return 21;
            }

            public Ingredient getRepairIngredient() {
               return Ingredient.of();
            }
         },
         new Properties()
            .fireResistant()
            .attributes(
               ItemAttributeModifiers.builder()
                  .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 9.0, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                  .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.35F, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                  .build()
            )
      );
   }

   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
      PearlecentSwordOfTheSkyLivingEntityIsHitWithToolProcedure.execute(entity);
      return retval;
   }

   public InteractionResult useOn(UseOnContext context) {
      super.useOn(context);
      PearlecentSwordOfTheSkyRightclickedOnBlockProcedure.execute(
         context.getLevel(),
         (double)context.getClickedPos().getX(),
         (double)context.getClickedPos().getY(),
         (double)context.getClickedPos().getZ(),
         context.getPlayer(),
         context.getItemInHand()
      );
      return InteractionResult.SUCCESS;
   }
}
