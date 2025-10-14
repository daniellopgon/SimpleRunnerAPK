package com.example.simplerunnerapk.config

object GameConstants {
    // Database
    const val DATABASE_NAME = "BurglarRunner"
    const val DATABASE_VERSION = 1

    // Game Engine
    const val GAME_SPEED = 50
    const val GAME_LOOP_DELAY_MS = 16L

    // Player
    const val PLAYER_SIZE = 400
    const val PLAYER_INITIAL_X = 250f
    const val PLAYER_INITIAL_Y = 500f
    const val PLAYER_JUMP_HEIGHT = 200

    // Obstacles
    const val OBSTACLE_SIZE = 250
    const val OBSTACLE_COLLISION_RADIUS = 10
    const val OBSTACLE_SPAWN_LIMIT = 1
    const val OBSTACLE_SPAWN_CHANCE = 90

    // Coins
    const val COIN_SIZE = 250
    const val COIN_COLLISION_RADIUS = 10
    const val COIN_SPAWN_LIMIT = 1
    const val COIN_SPAWN_CHANCE = 90

    // Spawning
    const val SPAWN_SPEED = 25
    const val SPAWN_RANDOM_RANGE = 100
}