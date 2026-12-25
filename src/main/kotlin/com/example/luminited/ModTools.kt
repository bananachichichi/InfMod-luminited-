package com.example.luminited

import net.minecraft.item.Item
import net.minecraft.item.SwordItem
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry

object ModTools
{
    val LUMINIT_SWORD = registerSword("luminit_sword", SwordItem(ModToolsMaterials.ModToolMaterials.LUMINIT,3, 5f, Item.Settings().maxCount(64)))

    private fun registerSword(name: String, swordItem: SwordItem): SwordItem
    {
        return Registry.register(Registries.ITEM, Luminited.id(name), swordItem)
    }

    fun init()
    {

    }
}