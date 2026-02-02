package com.example.notas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notas.datos.BaseDeDatosNotas
import com.example.notas.datos.RepositorioNotas
import com.example.notas.ui.NotasViewModel
import com.example.notas.ui.NotasViewModelFactory
import com.example.notas.ui.PantallaEditarNota
import com.example.notas.ui.PantallaListaNotas
import com.example.notas.ui.theme.NotasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val baseDeDatos = BaseDeDatosNotas.obtenerBaseDeDatos(this)
        val repositorio = RepositorioNotas(baseDeDatos.notaDao())
        val factory = NotasViewModelFactory(repositorio)

        setContent {
            NotasTheme {
                val navController = rememberNavController()
                val viewModel: NotasViewModel = viewModel(factory = factory)
                
                NavHost(navController = navController, startDestination = "lista") {
                    composable("lista") {
                        val notas by viewModel.todasLasNotas.collectAsState(initial = emptyList())
                        PantallaListaNotas(
                            notas = notas,
                            alSeleccionarNota = { id ->
                                viewModel.seleccionarNota(id)
                                navController.navigate("editar")
                            },
                            alEliminarNota = { nota ->
                                viewModel.eliminarNota(nota)
                            }
                        )
                    }
                    composable("editar") {
                        val notaActual by viewModel.notaActual.collectAsState()
                        PantallaEditarNota(
                            nota = notaActual,
                            alCambiarTitulo = { viewModel.actualizarTitulo(it) },
                            alCambiarContenido = { viewModel.actualizarContenido(it) },
                            alGuardar = { viewModel.guardarNota() },
                            alRegresar = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
