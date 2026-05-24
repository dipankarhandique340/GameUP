package com.civclicker.game.data.model

data class Upgrade(
    val id: String,
    val name: String,
    val description: String,
    val era: Era,
    val cost: Double,
    val multiplier: Double,
    val targetBuildingId: String?
) {
    companion object {
        val ALL: List<Upgrade> = listOf(
            // Stone Age
            Upgrade(
                id = "sharp_sticks",
                name = "Sharp Sticks",
                description = "Gatherers work twice as fast",
                era = Era.STONE_AGE,
                cost = 100.0,
                multiplier = 2.0,
                targetBuildingId = "gatherer"
            ),
            Upgrade(
                id = "fire",
                name = "Fire",
                description = "All production increased by 50%",
                era = Era.STONE_AGE,
                cost = 500.0,
                multiplier = 1.5,
                targetBuildingId = null
            ),
            // Bronze Age
            Upgrade(
                id = "irrigation",
                name = "Irrigation",
                description = "Farms produce twice as much",
                era = Era.BRONZE_AGE,
                cost = 2_000.0,
                multiplier = 2.0,
                targetBuildingId = "farm"
            ),
            Upgrade(
                id = "bronze_tools",
                name = "Bronze Tools",
                description = "Mines produce twice as much",
                era = Era.BRONZE_AGE,
                cost = 5_000.0,
                multiplier = 2.0,
                targetBuildingId = "mine"
            ),
            // Iron Age
            Upgrade(
                id = "steel_alloy",
                name = "Steel Alloy",
                description = "Workshops produce triple output",
                era = Era.IRON_AGE,
                cost = 50_000.0,
                multiplier = 3.0,
                targetBuildingId = "workshop"
            ),
            Upgrade(
                id = "apprentices",
                name = "Apprentices",
                description = "All production increased by 50%",
                era = Era.IRON_AGE,
                cost = 100_000.0,
                multiplier = 1.5,
                targetBuildingId = null
            ),
            // Medieval
            Upgrade(
                id = "printing_press",
                name = "Printing Press",
                description = "Libraries produce triple output",
                era = Era.MEDIEVAL,
                cost = 300_000.0,
                multiplier = 3.0,
                targetBuildingId = "library"
            ),
            Upgrade(
                id = "gothic_arch",
                name = "Gothic Architecture",
                description = "Cathedrals produce twice as much",
                era = Era.MEDIEVAL,
                cost = 500_000.0,
                multiplier = 2.0,
                targetBuildingId = "cathedral"
            ),
            // Renaissance
            Upgrade(
                id = "banking_system",
                name = "Banking System",
                description = "Banks produce triple output",
                era = Era.RENAISSANCE,
                cost = 2_000_000.0,
                multiplier = 3.0,
                targetBuildingId = "bank"
            ),
            Upgrade(
                id = "scientific_method",
                name = "Scientific Method",
                description = "All production doubled",
                era = Era.RENAISSANCE,
                cost = 5_000_000.0,
                multiplier = 2.0,
                targetBuildingId = null
            ),
            // Industrial
            Upgrade(
                id = "assembly_line",
                name = "Assembly Line",
                description = "Factories produce triple output",
                era = Era.INDUSTRIAL,
                cost = 20_000_000.0,
                multiplier = 3.0,
                targetBuildingId = "factory"
            ),
            Upgrade(
                id = "steam_power",
                name = "Steam Power",
                description = "All production doubled",
                era = Era.INDUSTRIAL,
                cost = 50_000_000.0,
                multiplier = 2.0,
                targetBuildingId = null
            ),
            // Modern
            Upgrade(
                id = "computers",
                name = "Computers",
                description = "Labs produce triple output",
                era = Era.MODERN,
                cost = 200_000_000.0,
                multiplier = 3.0,
                targetBuildingId = "lab"
            ),
            Upgrade(
                id = "internet",
                name = "Internet",
                description = "All production doubled",
                era = Era.MODERN,
                cost = 500_000_000.0,
                multiplier = 2.0,
                targetBuildingId = null
            ),
            // Space Age
            Upgrade(
                id = "warp_drive",
                name = "Warp Drive",
                description = "Space Stations produce triple output",
                era = Era.SPACE_AGE,
                cost = 5_000_000_000.0,
                multiplier = 3.0,
                targetBuildingId = "space_station"
            ),
            Upgrade(
                id = "singularity",
                name = "Singularity",
                description = "All production tripled",
                era = Era.SPACE_AGE,
                cost = 50_000_000_000.0,
                multiplier = 3.0,
                targetBuildingId = null
            )
        )
    }
}
