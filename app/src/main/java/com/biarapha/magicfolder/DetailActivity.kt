@file:OptIn(ExperimentalMaterial3Api::class)
package com.biarapha.magicfolder
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); enableEdgeToEdge()
        val id = intent.getIntExtra("id", -1); val title = intent.getStringExtra("title") ?: "Sem título"; val desc = intent.getStringExtra("desc") ?: "Sem descrição"
        setContent { DetailScreen(id, title, desc) }
    }
}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable fun DetailScreen(id: Int, title: String, desc: String) {
    Scaffold(topBar = { TopAppBar(title = { Text("Detalhe") }) }) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Surface(shadowElevation = 4.dp, tonalElevation = 2.dp) { Card(Modifier.padding(16.dp)) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("ID: ${id}", fontWeight = FontWeight.Bold); Text(title, style = MaterialTheme.typography.titleLarge); Text(desc)
                Button(onClick = { }, modifier = Modifier.align(Alignment.End)) { Text("OK") }
            } } }
        }
    }
}
@Preview @Composable fun PreviewDetail() { DetailScreen(1, "Item 1", "Preview") }