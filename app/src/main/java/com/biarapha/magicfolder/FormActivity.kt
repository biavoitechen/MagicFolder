@file:OptIn(ExperimentalMaterial3Api::class)
package com.biarapha.magicfolder
import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
class FormActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); enableEdgeToEdge()
        setContent { FormScreen(onSave = { name ->
            val msg = Repository.greet(name); Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }) }
    }
}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable fun FormScreen(onSave: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    Scaffold(topBar = { TopAppBar(title = { Text("Formulário") }) }) {
        Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Seu nome") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Button(onClick = { onSave(name) }, modifier = Modifier.fillMaxWidth()) { Text("Salvar") }
            Surface(tonalElevation = 2.dp) { Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) { Text("Pré-visualização", style = MaterialTheme.typography.titleMedium); Text(if (name.isBlank()) "—" else name) } } }
        }
    }
}
@Preview @Composable fun PreviewForm() { FormScreen(onSave = { }) }