package com.example.notas.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.notas.datos.Nota

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListaNotas(
    notas: List<Nota>,
    alSeleccionarNota: (Int?) -> Unit,
    alEliminarNota: (Nota) -> Unit
) {
    var textoBusqueda by remember { mutableStateOf("") }
    var notaAEliminar by remember { mutableStateOf<Nota?>(null) }

    val notasFiltradas = if (textoBusqueda.isEmpty()) {
        notas
    } else {
        notas.filter { 
            it.titulo.contains(textoBusqueda, ignoreCase = true) || 
            it.contenido.contains(textoBusqueda, ignoreCase = true) 
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { alSeleccionarNota(null) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = MaterialTheme.shapes.large
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Nota", modifier = Modifier.size(30.dp))
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                TextField(
                    value = textoBusqueda,
                    onValueChange = { textoBusqueda = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Buscar notas...", color = Color.LightGray) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.LightGray) },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(notasFiltradas) { nota ->
                    ElementoNota(
                        nota = nota,
                        alHacerClick = { alSeleccionarNota(nota.id) },
                        alMantenerPresionado = { notaAEliminar = nota }
                    )
                }
            }
        }

        notaAEliminar?.let { nota ->
            AlertDialog(
                onDismissRequest = { notaAEliminar = null },
                title = { Text("¿Eliminar nota?") },
                text = { Text("¿Estás seguro de que quieres eliminar esta nota?") },
                confirmButton = {
                    TextButton(onClick = {
                        alEliminarNota(nota)
                        notaAEliminar = null
                    }) {
                        Text("Eliminar", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { notaAEliminar = null }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaEditarNota(
    nota: Nota?,
    alCambiarTitulo: (String) -> Unit,
    alCambiarContenido: (String) -> Unit,
    alGuardar: () -> Unit,
    alRegresar: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = alRegresar) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                actions = {
                    TextButton(onClick = {
                        alGuardar()
                        alRegresar()
                    }) {
                        Text(
                            "Guardar", 
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
        ) {
            TextField(
                value = nota?.titulo ?: "",
                onValueChange = alCambiarTitulo,
                placeholder = { 
                    Text(
                        "Título", 
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.LightGray
                    ) 
                },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                textStyle = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = nota?.contenido ?: "",
                onValueChange = alCambiarContenido,
                placeholder = { 
                    Text(
                        "Escribe tu nota aquí...",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.LightGray
                    ) 
                },
                modifier = Modifier.fillMaxSize(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                textStyle = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
