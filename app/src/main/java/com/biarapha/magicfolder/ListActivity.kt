@file:OptIn(ExperimentalMaterial3Api::class)
package com.biarapha.magicfolder
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
class ListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); enableEdgeToEdge()
        setContent { ListScreen(items = Repository.getItems(), onOpen = { item ->
            val itn = Intent(this, DetailActivity::class.java); itn.putExtra("id", item.id); itn.putExtra("title", item.title); itn.putExtra("desc", item.desc); startActivity(itn)
        }) }
    }
}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable fun ListScreen(items: List<Item>, onOpen: (Item) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Lista (LazyColumn)") }) }) {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items) { item -> Card(Modifier.fillMaxWidth().clickable { onOpen(item) }) { Column(Modifier.padding(16.dp)) { Text(item.title, style = MaterialTheme.typography.titleMedium); Text(item.desc) } } }
        }
    }
}
@Preview @Composable fun PreviewList() { ListScreen(items = Repository.getItems(), onOpen = { }) }