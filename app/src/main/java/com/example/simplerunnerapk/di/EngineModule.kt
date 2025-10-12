package com.example.simplerunnerapk.di

import com.example.simplerunnerapk.presentation.game.GameActivity
import com.example.simplerunnerapk.infrastructure.engine.EntityManager
import com.example.simplerunnerapk.infrastructure.engine.GameEngine
import com.example.simplerunnerapk.infrastructure.engine.InputHandler
import com.example.simplerunnerapk.infrastructure.system.CollisionSystem
import com.example.simplerunnerapk.infrastructure.system.MovementSystem
import com.example.simplerunnerapk.infrastructure.system.ScoreSystem
import com.example.simplerunnerapk.infrastructure.system.SpawnSystem
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.android.scopes.ActivityScoped

@Module
@InstallIn(ActivityComponent::class)
object EngineModule {
    @Provides
    @ActivityScoped
    fun provideEntityManager(): EntityManager {
        return EntityManager()
    }

    @Provides
    @ActivityScoped
    fun provideSpawnSystem(activity: GameActivity, entityManager: EntityManager): SpawnSystem {
        return SpawnSystem(activity, entityManager)
    }

    @Provides
    @ActivityScoped
    fun provideCollisionSystem(activity: GameActivity, entityManager: EntityManager): CollisionSystem {
        return CollisionSystem(activity, entityManager)
    }

    @Provides
    @ActivityScoped
    fun provideMovementSystem(activity: GameActivity, entityManager: EntityManager): MovementSystem {
        return MovementSystem(activity, entityManager)
    }

    @Provides
    @ActivityScoped
    fun provideScoreSystem(activity: GameActivity): ScoreSystem {
        return ScoreSystem(activity)
    }

    @Provides
    @ActivityScoped
    fun provideGameEngine(
        activity: GameActivity,
        entityManager: EntityManager,
        spawnSystem: SpawnSystem,
        collisionSystem: CollisionSystem,
        movementSystem: MovementSystem,
        scoreSystem: ScoreSystem
    ): GameEngine {
        return GameEngine(activity, entityManager, spawnSystem, collisionSystem, movementSystem, scoreSystem)
    }

    @Provides
    @ActivityScoped
    fun provideInputHandler(gameEngine: GameEngine): InputHandler {
        return InputHandler(gameEngine)
    }
}