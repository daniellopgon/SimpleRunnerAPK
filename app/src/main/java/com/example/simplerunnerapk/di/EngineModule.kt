import com.example.simplerunnerapk.infrastructure.engine.EntityManager
import com.example.simplerunnerapk.infrastructure.engine.InputHandler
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
    fun provideSpawnSystem(entityManager: EntityManager): SpawnSystem {
        return SpawnSystem(entityManager)
    }

    @Provides
    @ActivityScoped
    fun provideCollisionSystem(entityManager: EntityManager): CollisionSystem {
        return CollisionSystem(entityManager)
    }

    @Provides
    @ActivityScoped
    fun provideMovementSystem(entityManager: EntityManager): MovementSystem {
        return MovementSystem(entityManager)
    }

    @Provides
    @ActivityScoped
    fun provideScoreSystem(): ScoreSystem {
        return ScoreSystem()
    }

    @Provides
    @ActivityScoped
    fun provideGameEngine(
        entityManager: EntityManager,
        spawnSystem: SpawnSystem,
        collisionSystem: CollisionSystem,
        movementSystem: MovementSystem,
        scoreSystem: ScoreSystem
    ): GameEngine {
        return GameEngine(entityManager, spawnSystem, collisionSystem, movementSystem, scoreSystem)
    }

    @Provides
    @ActivityScoped
    fun provideInputHandler(gameEngine: GameEngine): InputHandler {
        return InputHandler(gameEngine)
    }
}