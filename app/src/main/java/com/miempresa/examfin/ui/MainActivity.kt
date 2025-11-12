package com.miempresa.examfin

import com.miempresa.examfin.data.local.CursoDatabase
import com.miempresa.examfin.repository.CursoRepository


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.miempresa.examfin.data.remote.RetrofitClient
import com.miempresa.examfin.viewmodel.CursoViewModel
import com.miempresa.examfin.viewmodel.CursoViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = CursoDatabase.getDatabase(this)
        val repo = CursoRepository(db.cursoDao(), RetrofitClient.apiService)

        setContent {
            MaterialTheme {
                AppScreen(repo)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(repo: CursoRepository) {
    val vm: CursoViewModel = viewModel(factory = CursoViewModelFactory(repo))
    val cursos by vm.cursos.collectAsState()
    val loading by vm.loading.collectAsState()
    val mensaje by vm.mensaje.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Cursos TECSUP") })
        }
    ) { pad ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(16.dp)
        ) {
            // Botón Sincronizar
            Button(
                onClick = { vm.sincronizar() },
                modifier = Modifier.fillMaxWidth(),
                enabled = !loading
            ) {
                if (loading) CircularProgressIndicator(Modifier.size(20.dp))
                Text(if (loading) "Cargando..." else "🔄 Sincronizar")
            }

            Spacer(Modifier.height(8.dp))

            // Mensaje
            if (mensaje.isNotEmpty()) {
                Text(mensaje)
                Spacer(Modifier.height(8.dp))
            }

            // Lista
            if (cursos.isEmpty()) {
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    Text("No hay cursos. Presiona Sincronizar")
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(cursos) { curso ->
                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp)) {
                                Text(curso.nombre, style = MaterialTheme.typography.titleMedium)
                                Text("Docente: ${curso.docente}")
                                Row {
                                    Text("Créditos: ${curso.creditos}")
                                    Spacer(Modifier.width(16.dp))
                                    Text("Ciclo: ${curso.ciclo}")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}