package com.example.widgetflow.data

import kotlinx.coroutines.delay

object BannerDataGenerator {
    suspend fun getBanner(instanceId: String): List<BannerConfig> {
        delay(300)
        return when (instanceId) {
            "pokemon" -> listOf(
                BannerConfig("Pikachu", "Electric Type Pokémon"),
                BannerConfig("Charizard", "Fire/Flying Type Pokémon"),
                BannerConfig("Blastoise", "Water Type Pokémon")
            )
            "cars" -> listOf(
                BannerConfig("Tesla Model S", "Electric Luxury Sedan"),
                BannerConfig("BMW M3", "High-Performance Sports Car"),
                BannerConfig("Mercedes AMG", "Premium Performance Vehicle")
            )
            "bikes" -> listOf(
                BannerConfig("Yamaha R1", "Superbike"),
                BannerConfig("Ducati Panigale", "Italian Superbike"),
                BannerConfig("Kawasaki Ninja", "Sport Bike")
            )
            else -> listOf(
                BannerConfig("Default Banner", "Instance: $instanceId")
            )
        }
    }
}
