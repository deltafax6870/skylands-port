package net.mcreator.flyingstuff.item;

import net.mcreator.flyingstuff.procedures.VerdantSwordOfTheSkyLivingEntityIsHitWithToolProcedure;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;

public class VerdantSwordOfTheSkyItem extends Item {
   public VerdantSwordOfTheSkyItem(net.minecraft.world.item.Item.Properties properties) {
      super(

         properties.sword(new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 169, 2.0F, 6.0F, 21, net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM, net.minecraft.resources.Identifier.fromNamespaceAndPath("flying_stuff", "repairs/verdant_sword_of_the_sky"))), 0.0F, 0.0F)
            .fireResistant()
            .attributes(
               ItemAttributeModifiers.builder()
                  .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 9.0, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                  .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.35F, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                  .build()
            )
      );
   }

   public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      super.hurtEnemy(itemstack, entity, sourceentity);
      VerdantSwordOfTheSkyLivingEntityIsHitWithToolProcedure.execute(entity);
   }
   public boolean isFoil(ItemStack itemstack) {
      return true;
   }
}
