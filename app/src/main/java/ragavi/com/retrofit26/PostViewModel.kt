package ragavi.com.retrofit26

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class PostViewModel: ViewModel() {
    var postState by mutableStateOf< DataPost?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    init {
        fetchPost()
    }

    fun fetchPost() {
        viewModelScope.launch {
            isLoading = true
            try {
                postState = ApiService.instance.getPost()
            } catch (e: Exception) {
                // Manejar error
            } finally {
                isLoading = false
            }
        }
    }
}