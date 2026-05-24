package com.civclicker.game.data.model

data class Building(
    val id: String,
    val name: String,
    val description: String,
    val era: Era,
    val baseCost: Double,
    val baseProduction: Double,
    val costMultiplier: Double = 1.15,
    val iconEmoji: String
) {
    companion object {
        val ALL: List<Building> = listOf(
            Building(
                id = "gatherer",
                name = "Gatherer",
                description = "Gathers berries and roots",
                era = Era.STONE_AGE,
                baseCost = 10.0,
                baseProduction = 0.5,
                iconEmoji = "\uD83E\uDED0"
            ),
            Building(
                id = "hut",
                name = "Hut",
                description = "Shelters workers, increasing efficiency",
                era = Era.STONE_AGE,
                baseCost = 50.0,
                baseProduction = 2.0,
                iconEmoji = "\uD83D\uDED6"
            ),
            Building(
                id = "farm",
                name = "Farm",
                description = "Grows crops for the village",
                era = Era.BRONZE_AGE,
                baseCost = 200.0,
                baseProduction = 8.0,
                iconEmoji = "\uD83C\uDF3E"
            ),
            Building(
                id = "mine",
                name = "Mine",
                description = "Extracts valuable ores",
                era = Era.BRONZE_AGE,
                baseCost = 800.0,
                baseProduction = 30.0,
                iconEmoji = "\u26CF\uFE0F"
            ),
            Building(
                id = "workshop",
                name = "Workshop",
                description = "Crafts goods and tools",
                era = Era.IRON_AGE,
                baseCost = 5_000.0,
                baseProduction = 100.0,
                iconEmoji = "\uD83D\uDD28"
            ),
            Building(
                id = "library",
                name = "Library",
                description = "Generates knowledge",
                era = Era.MEDIEVAL,
                baseCost = 25_000.0,
                baseProduction = 400.0,
                iconEmoji = "\uD83D\uDCDA"
            ),
            Building(
                id = "cathedral",
                name = "Cathedral",
                description = "Inspires the population",
                era = Era.MEDIEVAL,
                baseCost = 100_000.0,
                baseProduction = 1_500.0,
                iconEmoji = "\u26EA"
            ),
            Building(
                id = "bank",
                name = "Bank",
                description = "Generates wealth",
                era = Era.RENAISSANCE,
                baseCost = 500_000.0,
                baseProduction = 6_000.0,
                iconEmoji = "\uD83C\uDFE6"
            ),
            Building(
                id = "factory",
                name = "Factory",
                description = "Mass produces goods",
                era = Era.INDUSTRIAL,
                baseCost = 5_000_000.0,
                baseProduction = 25_000.0,
                iconEmoji = "\uD83C\uDFED"
            ),
            Building(
                id = "lab",
                name = "Lab",
                description = "Researches advanced tech",
                era = Era.MODERN,
                baseCost = 50_000_000.0,
                baseProduction = 150_000.0,
                iconEmoji = "\uD83D\uDD2C"
            ),
            Building(
                id = "space_station",
                name = "Space Station",
                description = "Harvests cosmic energy",
                era = Era.SPACE_AGE,
                baseCost = 1_000_000_000.0,
                baseProduction = 1_000_000.0,
                iconEmoji = "\uD83D\uDEF8"
            ),
            Building(
                id = "dyson_sphere",
                name = "Dyson Sphere",
                description = "Captures a star's energy",
                era = Era.SPACE_AGE,
                baseCost = 50_000_000_000.0,
                baseProduction = 10_000_000.0,
                iconEmoji = "\u2600\uFE0F"
            )
        )
    }
}
