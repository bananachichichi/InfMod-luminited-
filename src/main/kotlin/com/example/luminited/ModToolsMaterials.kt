package com.example.luminited

import net.minecraft.item.ToolMaterial
import net.minecraft.recipe.Ingredient

object ModToolsMaterials
{
    enum class ModToolMaterials(private val dura: Int,
                                private val damage: Float,
                                private val enchant: Int,
                                private val minelvl: Int,
                                private val minespeed: Float,
                                private val repairitem: Ingredient) : ToolMaterial
    {
    LUMINIT(dura = 777, damage = 6f, enchant = 25, minelvl = 4, minespeed = 2.5f, repairitem = Ingredient.ofItems(ModItems.LUMINIT));


        override fun getDurability() = dura
        override fun getAttackDamage() = damage
        override fun getEnchantability() = enchant
        override fun getMiningLevel() = minelvl
        override fun getMiningSpeedMultiplier() = minespeed
        override fun getRepairIngredient() = repairitem
    }

    fun init()
    {

    }
}