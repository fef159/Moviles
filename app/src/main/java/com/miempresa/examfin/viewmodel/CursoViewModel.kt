package com.miempresa.examfin.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.miempresa.examfin.data.local.CursoEntity
import com.miempresa.examfin.repository.CursoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class CursoViewModel(private val repo: CursoRepository) : ViewModel() {

    private val _cursos = MutableStateFlow<List<CursoEntity>>(emptyList())
    val cursos: StateFlow<List<CursoEntity>> = _cursos

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje

    init {
        cargar()
    }

    fun cargar() {
        viewModelScope.launch {
            _cursos.value = repo.getCursosLocal()
        }
    }

    fun sincronizar() {
        viewModelScope.launch {
            _loading.value = true
            val result = repo.sincronizar()
            _cursos.value = result.getOrNull() ?: emptyList()
            _mensaje.value = if (result.isSuccess) "✓ Sincronizado" else "✗ Error"
            _loading.value = false
        }
    }

    fun limpiarMensaje() {
        _mensaje.value = ""
    }
}

class CursoViewModelFactory(private val repo: CursoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CursoViewModel(repo) as T
    }
}