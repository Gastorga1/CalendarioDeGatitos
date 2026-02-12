package com.example.calendariogatito.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cat_customization")
data class CatCustomization(
    @PrimaryKey
    val id: Int = 1,
    val points: Int = 0,
    val selectedSkin: String = "default",
    val selectedHat: String? = null,
    val selectedAccessory: String? = null,
    val unlockedSkins: List<String> = listOf("default"),
    val unlockedHats: List<String> = emptyList(),
    val unlockedAccessories: List<String> = emptyList()
)

data class CatItem(
    val id: String,
    val name: String,
    val type: ItemType,
    val cost: Int,
    val imageResource: String
)

enum class ItemType {
    SKIN,
    HAT,
    ACCESSORY
}

object CatStore {
    val skins = listOf(
        CatItem("default", "Gatito Normal", ItemType.SKIN, 0, "cat_default"),
        CatItem("orange", "Gatito Naranja", ItemType.SKIN, 500, "cat_orange"),
        CatItem("black", "Gatito Negro", ItemType.SKIN, 500, "cat_black"),
        CatItem("siamese", "Gatito Siamés", ItemType.SKIN, 1000, "cat_siamese"),
        CatItem("tabby", "Gatito Atigrado", ItemType.SKIN, 1000, "cat_tabby")
    )
    
    val hats = listOf(
        CatItem("party", "Gorro de Fiesta", ItemType.HAT, 300, "hat_party"),
        CatItem("wizard", "Sombrero de Mago", ItemType.HAT, 600, "hat_wizard"),
        CatItem("crown", "Corona", ItemType.HAT, 1500, "hat_crown"),
        CatItem("chef", "Gorro de Chef", ItemType.HAT, 400, "hat_chef")
    )
    
    val accessories = listOf(
        CatItem("bow", "Moño", ItemType.ACCESSORY, 250, "acc_bow"),
        CatItem("glasses", "Lentes", ItemType.ACCESSORY, 350, "acc_glasses"),
        CatItem("scarf", "Bufanda", ItemType.ACCESSORY, 400, "acc_scarf"),
        CatItem("bowtie", "Corbatín", ItemType.ACCESSORY, 500, "acc_bowtie")
    )
}
