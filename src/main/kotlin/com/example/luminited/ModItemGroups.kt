package com.example.luminited//местонахождение или же адрес файла, короче пакет

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup
import net.minecraft.item.ItemGroup
import net.minecraft.item.ItemStack
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.text.Text //импорты

object ModItemGroups // создание объекта, тоесть класса который такой только один может быть и в котором собственно все и происходит
{
    val ITEMGROUP: ItemGroup = Registry.register(Registries.ITEM_GROUP, Luminited.id("luminited_tab"), FabricItemGroup.builder().displayName(Text.translatable("itemGroup.luminited")).icon{ItemStack(ModItems.LUMINIT)}.entries {_, entries -> //создание переменной типа ItemGroup где сразу регестрируется в реестр в тип ITEM_GROUP, далее создавая ее адрес в реестре с помощью айди, ее айди luminited:luminited_tab, далее указывается ее имя, через ключ и ланг, и ее иконка через итемстак, и далее указываются предмеы которые будут во вкладке. не понял зачем в ентриес вот эта фигня displayContext, entries ->
        entries.add(ModItems.LUMINIT)//указание люминита во вкладку
        entries.add(ModItems.GEONIT)}.build())//указание геонита во вкладку и непосредственный билд для окончания билдера

    val ITEMGROUP2: ItemGroup = Registry.register(Registries.ITEM_GROUP, Luminited.id("luminited_tab2"), FabricItemGroup.builder().displayName(Text.translatable("itemGroup2.luminited")).icon{ ItemStack(ModItems.FEONIT)}.entries {_, entries ->//создание переменной типа ItemGroup которая сразу регается в реестр, в тип ITEM_GROUP, дальше через метод айди указывается ее "адрес" в реестре luminited:luminited_tab2, потом указывается имя с помощью ключа в ланг, ее иконка через итемстак, и предметы которые в ней будут присутствовать(во вкладке). не понял зачем в ентриес вот эта фигня displayContext, entries ->
        entries.add(ModItems.GEONIT)//указание что геонит будет во вкладке
        entries.add(ModItems.FEONIT)}.build())//укзаание что феонит будет во вкладке

    fun init() //инит, чтобы объект проснулся
    {

    }
}