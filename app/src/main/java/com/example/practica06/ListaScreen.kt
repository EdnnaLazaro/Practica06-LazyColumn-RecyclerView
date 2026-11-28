package com.example.practica06

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.compose.foundation.shape.RoundedCornerShape

// Pantalla que permite alternar entre dos tipos de listas.
@Composable
fun ListaScreen() {
    val context = LocalContext.current
    // Conserva los contactos durante las recomposiciones.
    val contactos = remember { obtenerContactos() }
    // Configura el adaptador y el mensaje al seleccionar un contacto.
    val adapter = remember {
        ContactoAdapter { contacto ->
            Toast.makeText(
                context,
                "Seleccionaste a ${contacto.nombre}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Controla qué implementación de lista se muestra.
    var mostrarRecyclerView = remember { androidx.compose.runtime.mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        Text(
            text = "Práctica 06 - Contactos",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1565C0),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Botones para cambiar el tipo de lista.
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { mostrarRecyclerView.value = false },
                modifier = Modifier.weight(1f)
            ) {
                Text("LazyColumn")
            }
            Button(
                onClick = { mostrarRecyclerView.value = true },
                modifier = Modifier.weight(1f)
            ) {
                Text("RecyclerView")
            }
        }

        // Integra RecyclerView en Compose mediante AndroidView.
        if (mostrarRecyclerView.value) {
            AndroidView(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                factory = { viewContext ->
                    RecyclerView(viewContext).apply {
                        layoutManager = LinearLayoutManager(viewContext)
                        setHasFixedSize(true)
                        this.adapter = adapter
                    }
                },
                // Actualiza el adaptador con los contactos disponibles.
                update = { recyclerView ->
                    if (recyclerView.adapter !== adapter) {
                        recyclerView.adapter = adapter
                    }
                    adapter.submitList(contactos)
                }
            )
        } else {
            // Muestra los contactos con la lista nativa de Compose.
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(contactos, key = { it.id }) { contacto ->
                    ContactoItem(contacto)
                }
            }
        }
    }
}

// Tarjeta de contacto con nombre, teléfono y acción de selección.
@Composable
fun ContactoItem(contacto: Contacto) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                Toast.makeText(
                    context,
                    "Seleccionaste a ${contacto.nombre}",
                    Toast.LENGTH_SHORT
                ).show()
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE3F2FD)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = contacto.nombre,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )
            Text(
                text = "Tel: ${contacto.telefono}",
                fontSize = 16.sp,
                color = Color.DarkGray
            )
        }
    }
}
