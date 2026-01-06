package com.example.widgetflow.data

import kotlinx.coroutines.delay

/**
 * Fake API for generating banner data.
 * Uses instanceId to return different dummy data for different widget instances.
 */
object BannerDataGenerator {
    
    /**
     * Simulates fetching banner data for a given widget instance.
     * Different instanceIds return different data sets.
     *
     * @param instanceId The unique identifier for the widget instance
     * @return List of banner configurations for this instance
     */
    suspend fun getBanner(instanceId: String): List<BannerConfig> {
        // Simulate network delay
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

