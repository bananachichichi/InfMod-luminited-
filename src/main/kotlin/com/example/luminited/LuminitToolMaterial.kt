package com.example.luminited

import net.minecraft.item.ToolMaterial
import net.minecraft.recipe.Ingredient

object LuminitToolMaterial : ToolMaterial
{
    override fun getDurability(): Int = 777

    override fun getAttackDamage(): Float = 6f

    override fun getEnchantability(): Int = 25

    override fun getMiningLevel(): Int = 4

    override fun getMiningSpeedMultiplier(): Float = 2.5f

    override fun getRepairIngredient(): Ingredient = Ingredient.ofItems(ModItems.LUMINIT)
}
