package com.example.ordereat_giuseppesaavedra.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ordereat_giuseppesaavedra.ViewModel.MenuViewModel
import PlatoPrincipal

@Composable
fun MenuScreen(viewModel : MenuViewModel) {

    val platos by viewModel.platos.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Text("Menu del Restaurant", style = MaterialTheme.typography.titleLarge)
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp)
        ){
            items(platos) {plato -> PlatoItem(
                plato = plato,
                onAgregarAlCarrito = {viewModel.agregarPlatoAlCarrito(plato)}
            )}
        }
    }
    Button(onClick = { /* Navegar a la pantalla del carrito */}) {
        Text("Ver Carrito")
    }
}

@Composable
fun PlatoItem(plato: PlatoPrincipal, onAgregarAlCarrito: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(plato.nombre, style = MaterialTheme.typography.bodyLarge)
            Text("$${plato.precio}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
        Button(onClick = onAgregarAlCarrito) {
            Text("Añadir")
        }
    }
}