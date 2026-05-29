import com.example.week4.repository_room_refactor.data.SNSPost
import com.example.week4.repository_room_refactor.data.SNSPostRepositoryInterface
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SnsPostUiState(
    val posts: List<SNSPost> = emptyList()
)

class SnsPostViewModel(
    private val repository: SNSPostRepositoryInterface
) : ViewModel() {

    val uiState: StateFlow<SnsPostUiState> =
        repository.getAllPosts()
            .map { posts ->
                SnsPostUiState(posts = posts)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = SnsPostUiState()
            )

    fun insertPost(content: String, user: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val post = SNSPost(
                content = content,
                createdAt = System.currentTimeMillis(),
                user = user
            )

            repository.insertPost(post)
        }
    }

    fun updatePost(post: SNSPost) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.updatePost(post)
        }
    }

    fun deletePost(post: SNSPost) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deletePost(post)
        }
    }

}