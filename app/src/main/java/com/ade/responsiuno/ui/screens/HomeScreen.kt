package com.ade.responsiuno.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Text("Kampus Nusantara", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Jelajahi universitas terkemuka di Indonesia", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(20.dp))

        // Hero Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("🎓", fontSize = 40.sp)
                Spacer(Modifier.height(8.dp))
                Text("Temukan Kampus Impianmu", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("Aplikasi ini menyajikan informasi lengkap tentang universitas-universitas unggulan di seluruh Indonesia, mulai dari profil, sejarah, hingga keunggulan masing-masing kampus.",
                    style = MaterialTheme.typography.bodyMedium)
            }
        }

        Spacer(Modifier.height(24.dp))
        Text("Fitur Aplikasi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))

        val features = listOf(
            "📋" to "Daftar 12+ universitas terkemuka",
            "🔍" to "Detail lengkap tiap universitas",
            "📍" to "Informasi lokasi dan akreditasi",
            "📅" to "Sejarah pendirian kampus"
        )
        features.forEach { (icon, text) ->
            Row(Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(icon, fontSize = 20.sp)
                Spacer(Modifier.width(12.dp))
                Text(text, style = MaterialTheme.typography.bodyMedium)
            }
        }

        Spacer(Modifier.height(24.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Tentang App", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("Dibuat sebagai tugas akhir mata kuliah Pemrograman Mobile. Mengimplementasikan Jetpack Compose dengan ViewModel, Navigation, dan LazyColumn.",
                    style = MaterialTheme.typography.bodySmall)
            }
        }
        Spacer(Modifier.height(80.dp))
    }
}