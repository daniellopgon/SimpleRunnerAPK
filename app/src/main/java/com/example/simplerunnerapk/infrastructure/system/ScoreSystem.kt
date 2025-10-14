class ScoreSystem {
    private var onScoreUpdate: ((Int) -> Unit)? = null

    fun setCallback(onScoreUpdate: (Int) -> Unit) {
        this.onScoreUpdate = onScoreUpdate
    }

    fun updateScore(score: Int) {
        onScoreUpdate?.invoke(score)
    }
}