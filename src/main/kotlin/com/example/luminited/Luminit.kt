package com.example.luminited

import net.fabricmc.api.ModInitializer
import net.minecraft.util.Identifier

object Luminited : ModInitializer {
	const val MOD_ID: String = "luminited"

	override fun onInitialize()
	{
		ModItemGroups.init()
		ModItems.init()
		ModTools.init()
		ModTools.init()
	}

	fun id(path: String): Identifier
		= Identifier(MOD_ID, path)
}
