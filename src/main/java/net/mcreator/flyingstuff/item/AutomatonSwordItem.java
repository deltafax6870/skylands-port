package net.mcreator.flyingstuff.item;

import net.mcreator.flyingstuff.procedures.AutomatonSwordLivingEntityIsHitWithToolProcedure;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class AutomatonSwordItem extends Item {
   public AutomatonSwordItem(net.minecraft.world.item.Item.Properties properties) {
      super(

         properties.sword(new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 1.0F, 2.0F, 10, net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM, net.minecraft.resources.Identifier.fromNamespaceAndPath("flying_stuff", "repairs/automaton_sword"))), 0.0F, 0.0F)
            .attributes(
               ItemAttributeModifiers.builder()
                  .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 5.0, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                  .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.5, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                  .build()
            )
      );
   }

   public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      super.hurtEnemy(itemstack, entity, sourceentity);
      AutomatonSwordLivingEntityIsHitWithToolProcedure.execute(entity);
   }
}
