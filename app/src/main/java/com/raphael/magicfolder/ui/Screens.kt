package com.raphael.magicfolder.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.raphael.magicfolder.data.CardItem
import com.raphael.magicfolder.vm.CardViewModel

@Composable
fun CardRow(
    c: CardItem,
    onEdit: (String) -> Unit,
    onToggleWishlist: (String, Boolean) -> Unit,
    onDelete: (String) -> Unit
) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp).clickable { onEdit(c.id) }) {
            Text(c.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Custo: ${c.manaCost}")
            Text("Tipo: ${c.type}")
            Text("Cores: ${c.colors.joinToString()}")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(if (c.inWishlist) "⭐ Na wishlist" else "—")
                Row {
                    TextButton(onClick = { onToggleWishlist(c.id, c.inWishlist) }) { Text("Wishlist") }
                    TextButton(onClick = { onDelete(c.id) }) { Text("Excluir") }
                }
            }
        }
    }
}

@Composable
fun EmptyStateCard(
    title: String,
    subtitle: String
) {
    ElevatedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun CardListScreen(
    vm: CardViewModel,
    onAdd: () -> Unit,
    onEdit: (String) -> Unit
) {
    val cards by vm.cards.collectAsState()
    val loading by vm.loading.collectAsState()

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("Coleção", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Total: " + cards.size.toString() + " cartas", style = MaterialTheme.typography.bodySmall)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { vm.load() }) { Text("Atualizar") }
                Button(onClick = onAdd) { Text("Adicionar") }
            }
        }
        Spacer(Modifier.height(8.dp))
        if (loading) {
            LinearProgressIndicator(Modifier.fillMaxWidth())
        }

        if (cards.isEmpty()) {
            EmptyStateCard("Sem itens cadastrados", "Use o botão Adicionar para criar sua primeira carta.")
            Spacer(Modifier.height(8.dp))
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cards) { c ->
                CardRow(
                    c = c,
                    onEdit = onEdit,
                    onToggleWishlist = { id, cur -> vm.toggleWishlist(id, cur) },
                    onDelete = { id -> vm.delete(id) }
                )
            }
        }
    }
}

@Composable
fun CardFormScreen(
    vm: CardViewModel,
    cardId: String?,
    onDone: () -> Unit
) {
    val cards by vm.cards.collectAsState()
    val editing = cards.find { it.id == cardId }

    var name by remember(cardId) { mutableStateOf(editing?.name ?: "") }
    var mana by remember(cardId) { mutableStateOf(editing?.manaCost ?: "") }
    var type by remember(cardId) { mutableStateOf(editing?.type ?: "") }
    var colorsText by remember(cardId) { mutableStateOf(editing?.colors?.joinToString(",") ?: "") }
    var inWishlist by remember(cardId) { mutableStateOf(editing?.inWishlist ?: false) }

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(if (cardId == null) "Nova carta" else "Editar carta", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = mana, onValueChange = { mana = it }, label = { Text("Custo de Mana") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = type, onValueChange = { type = it }, label = { Text("Tipo") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            value = colorsText,
            onValueChange = { colorsText = it },
            label = { Text("Cores (separadas por vírgula)") },
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            FilterChip(selected = inWishlist, onClick = { inWishlist = !inWishlist }, label = { Text("Wishlist") })
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                val colors = colorsText.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                if (cardId == null) {
                    vm.add(CardItem(name = name, manaCost = mana, type = type, colors = colors, inWishlist = inWishlist), onDone)
                } else {
                    vm.update(CardItem(id = cardId, name = name, manaCost = mana, type = type, colors = colors, inWishlist = inWishlist), onDone)
                }
            }) { Text("Salvar") }
            OutlinedButton(onClick = onDone) { Text("Cancelar") }
        }
    }
}

@Composable
fun WishlistScreen(
    vm: CardViewModel,
    onBack: () -> Unit,
    onEdit: (String) -> Unit
) {
    val cards by vm.cards.collectAsState()
    val list = cards.filter { it.inWishlist }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Wishlist", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            OutlinedButton(onClick = onBack) { Text("Voltar") }
        }
        Spacer(Modifier.height(8.dp))
        if (list.isEmpty()) {
            EmptyStateCard("Sem itens na wishlist ainda.", "Marque ⭐ na Coleção para aparecer aqui.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(list) { c ->
                    CardRow(
                        c = c,
                        onEdit = onEdit,
                        onToggleWishlist = { id, cur -> vm.toggleWishlist(id, cur) },
                        onDelete = { id -> vm.delete(id) }
                    )
                }
            }
        }
    }
}
