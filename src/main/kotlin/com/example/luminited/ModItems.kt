package com.example.luminited

import net.fabricmc.fabric.api.item.v1.FabricItemSettings
import net.minecraft.item.FoodComponent
import net.minecraft.item.Item
import net.minecraft.registry.Registries
import net.minecraft.util.Rarity
import net.minecraft.registry.Registry


object ModItems
{
    val LUMINIT = register("luminit", Item(FabricItemSettings().maxCount(1).rarity(Rarity.EPIC)))
    val GEONIT = register("geonit", Item(FabricItemSettings().food(FoodComponent.Builder().hunger(10).saturationModifier(1f).alwaysEdible().snack().build())))
    val FEONIT = register("feonit", Item(FabricItemSettings().maxDamage(5)))

    private fun register(name: String, item: Item): Item//создает приватный метод(может быть вызван только в рамках этого объекта) с именем регистер который первой переменной принимает имя только типа стринг, а вторым типом принимает параметры предмета только с типом айтем
    {
        return Registry.register(Registries.ITEM, Luminited.id(name), item) //тело метода, не очень понимаю зачем ретурн, но в общем оно региструирует предмет в реестр под типом айтем, и метод айди делает его идентификатором, аля luminited:luminit
    }

    fun init()//инит, чтобы объект очухался и начал работать
    {

    }
}