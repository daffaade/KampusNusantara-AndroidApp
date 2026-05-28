import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.ade.responsiuno.model.Universitas
import com.ade.responsiuno.data.UniversitasData

class UniversitasViewModel : ViewModel() {
    private val _universities = MutableStateFlow(UniversitasData.list)
    val universities: StateFlow<List<Universitas>> = _universities.asStateFlow()

    fun getById(id: Int): Universitas? {
        return _universities.value.find { it.id == id }
    }
}