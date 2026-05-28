package com.ade.responsiuno.ui.screens

import android.content.Intent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import android.net.Uri
import androidx.compose.material.icons.filled.Code

@Composable
fun ProfilScreen() {
    val context = LocalContext.current

    val nama    = "Muhammad Daffa Ade Nugraha"
    val nim     = "L0124127"
    val prodi   = "Informatika - 2024"
    val fakultas = "Fakultas Teknologi Informasi dan Sains Data"
    val univ    = "Universitas Sebelas Maret"
    val email   = "daffa.ade23@student.uns.ac.id"
    val fotoUrl = "https://i.pinimg.com/736x/05/4c/9c/054c9cd9846f77907b3f1a5463e6c5cf.jpg"

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))

        // Foto
        if (fotoUrl.isNotEmpty()) {
            AsyncImage(model = fotoUrl, contentDescription = "Foto profil",
                modifier = Modifier.size(100.dp).clip(CircleShape), contentScale = ContentScale.Crop)
        } else {
            Surface(Modifier.size(100.dp).clip(CircleShape), color = MaterialTheme.colorScheme.primaryContainer) {
                Box(contentAlignment = Alignment.Center) {
                    Text("👤", style = MaterialTheme.typography.displaySmall)
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(nama, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(nim, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(24.dp))

        // Info card
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ProfilRow("Program Studi", prodi)
                HorizontalDivider()
                ProfilRow("Fakultas", fakultas)
                HorizontalDivider()
                ProfilRow("Universitas", univ)
                HorizontalDivider()
                ProfilRow("Email", email)
            }
        }

        Spacer(Modifier.height(24.dp))

        // Tombol Share
        Button(
            onClick = {
                val shareText = """
                    Data Diri Mahasiswa
                    Nama    : $nama
                    NIM     : $nim
                    Prodi   : $prodi
                    Fakultas: $fakultas
                    Univ    : $univ
                    Email   : $email
                """.trimIndent()
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }
                context.startActivity(Intent.createChooser(intent, "Bagikan data diri"))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Share, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Bagikan Data Diri")
        }
        Spacer(Modifier.height(80.dp))

        // tombol lihat saya di github
        OutlinedButton(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/daffaade"))
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Code, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Lihat Saya di GitHub")
        }
    }
}

@Composable
fun ProfilRow(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}