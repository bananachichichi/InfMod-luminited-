Minecraft learning mod
version: 1.20.1, fabric, kotlin
mod name: luminited
already did: empty item Luminit, food Geonit and another empty item Feonit. and item group named Luminited, and another item group Probably Luminited, Luminit sword and luminit tool material settings(as a different object LuminitToolMaterial)
what i want to do next: refactor the luminit tool material settings into ModToolMaterials instead of its own object, and make tools, then armor.

package: com.example.luminited
MOD_ID: luminited

paths:
main mod class: src/main/kotlin/com/example/luminited/Luminited.kt
items: src/main/kotlin/com/example/luminited/ModItems.kt
item groups: src/main/kotlin/com/example/luminited/ModItemGroups.kt
tools: src/main/kotlin/com/example/luminited/ModTools.kt
luminit tool material: src/main/kotlin/com/example/luminited/LuminitToolMaterial.kt
tool materials: src/main/kotlin/com/example/luminited/ModToolMaterials.kt
keys and names on different languages: src/main/resources/assets/luminited/lang
textures: src/main/resources/assets/luminited/textures/(item)
models: src/main/resources/assets/luminited/models/(item)

rules:
do not make a ready code without explicit request, instead of, help by giving examples, explain the mistakes, answer the questions .etc)
do not change something already working without request
