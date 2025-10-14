import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplerunnerapk.domain.usecase.SaveScoreUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class GameViewModel @Inject constructor(
    private val saveScoreUseCase: SaveScoreUseCase
) : ViewModel() {

    private val _gameEnded = MutableStateFlow(false)
    val gameEnded: StateFlow<Boolean> = _gameEnded

    fun endGameAndSaveScore(playerName: String, score: Int) {
        viewModelScope.launch {
            saveScoreUseCase(playerName, score)
            _gameEnded.value = true
        }
    }
}