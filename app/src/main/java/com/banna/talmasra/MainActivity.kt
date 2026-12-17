package com.banna.talmasra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items as listItems
import androidx.compose.foundation.lazy.itemsIndexed as listItemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppRoot() }
    }
}

object C {
    val bg = Color(0xFF0B0F1A)
    val bg2 = Color(0xFF0B0F1A)
    val surface = Color(0xFF151B2B)
    val line = Color(0xFF232C42)
    val text = Color(0xFFF2F5FA)
    val muted = Color(0xFF98A2B3)
    val primary = Color(0xFF2DD4BF)
    val accent = Color(0xFF38BDF8)
    val onPrimary = Color(0xFF07121A)
    val radius = 6.dp
    val card = RoundedCornerShape(radius)
    val pill = RoundedCornerShape(50)
    val LIGHT = false
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val scheme = if (C.LIGHT) {
        lightColorScheme(
            primary = C.primary,
            onPrimary = C.onPrimary,
            secondary = C.accent,
            background = C.bg,
            onBackground = C.text,
            surface = C.surface,
            onSurface = C.text
        )
    } else {
        darkColorScheme(
            primary = C.primary,
            onPrimary = C.onPrimary,
            secondary = C.accent,
            background = C.bg,
            onBackground = C.text,
            surface = C.surface,
            onSurface = C.text
        )
    }
    MaterialTheme(colorScheme = scheme, content = content)
}

@Composable
fun AppRoot() {
    AppTheme {
        var tab by remember { mutableIntStateOf(0) }
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(C.bg, C.bg2)))
        ) {
            Scaffold(
                containerColor = Color.Transparent,
                bottomBar = { BottomBar(tab) { tab = it } }
            ) { pad ->
                AnimatedContent(
                    targetState = tab,
                    transitionSpec = { fadeIn(tween(220)) togetherWith fadeOut(tween(160)) },
                    label = "tab"
                ) { t ->
                    Box(Modifier.padding(pad).fillMaxSize()) {
                        when (t) {
                            0 -> HomeScreen()
                            1 -> BrowseScreen()
                            else -> AccountScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BottomBar(tab: Int, onPick: (Int) -> Unit) {
    Surface(color = C.surface, shadowElevation = 14.dp) {
        Row(
            Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            NavItem(D.NAV_HOME, 0, tab, onPick)
            NavItem(D.NAV_BROWSE, 1, tab, onPick)
            NavItem(D.NAV_ACCOUNT, 2, tab, onPick)
        }
    }
}

@Composable
fun RowScope.NavItem(label: String, index: Int, tab: Int, onPick: (Int) -> Unit) {
    val on = tab == index
    Column(
        Modifier
            .weight(1f)
            .clickable { onPick(index) }
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier
                .size(width = if (on) 26.dp else 8.dp, height = 4.dp)
                .clip(C.pill)
                .background(if (on) C.primary else Color.Transparent)
        )
        Spacer(Modifier.height(7.dp))
        Text(
            label,
            color = if (on) C.primary else C.muted,
            fontSize = 12.5.sp,
            fontWeight = if (on) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
fun HomeScreen() {
    var q by remember { mutableStateOf("") }
    var cat by remember { mutableIntStateOf(-1) }
    val filtered = D.ITEMS.filter { it ->
        val inText = q.isBlank() ||
            it.title.contains(q, ignoreCase = true) ||
            it.subtitle.contains(q, ignoreCase = true)
        val inCat = cat < 0 || it.category == D.CATS[cat].name
        inText && inCat
    }
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Hero() }
        item { SearchBox(q) { q = it } }
        item { Chips(cat) { cat = it } }
        if (filtered.isEmpty()) {
            item { EmptyBox() }
        }
        listItems(filtered) { ItemCard(it) }
        item {
            Text(
                D.FOOTER,
                color = C.muted,
                fontSize = 11.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun Hero() {
    Box(
        Modifier
            .fillMaxWidth()
            .clip(C.card)
            .background(Brush.linearGradient(listOf(C.primary, C.accent)))
            .padding(18.dp)
    ) {
        Column {
            Text(
                D.APP_NAME,
                color = C.onPrimary,
                fontSize = 25.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(Modifier.height(6.dp))
            Text(D.TAGLINE, color = C.onPrimary.copy(alpha = 0.88f), fontSize = 13.5.sp)
            Spacer(Modifier.height(14.dp))
            Box(
                Modifier
                    .clip(C.pill)
                    .background(C.onPrimary.copy(alpha = 0.18f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(D.BADGE, color = C.onPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBox(q: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = q,
        onValueChange = onChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = C.card,
        placeholder = { Text(D.SEARCH_HINT, color = C.muted, fontSize = 14.sp) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = C.primary,
            unfocusedBorderColor = C.line,
            focusedContainerColor = C.surface,
            unfocusedContainerColor = C.surface,
            focusedTextColor = C.text,
            unfocusedTextColor = C.text
        )
    )
}

@Composable
fun Chips(sel: Int, onPick: (Int) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Chip(D.ALL_LABEL, sel < 0) { onPick(-1) } }
        listItemsIndexed(D.CATS) { i, c -> Chip(c.name, sel == i) { onPick(i) } }
    }
}

@Composable
fun Chip(label: String, on: Boolean, onClick: () -> Unit) {
    Box(
        Modifier
            .clip(C.pill)
            .background(if (on) C.primary else C.surface)
            .border(1.dp, if (on) C.primary else C.line, C.pill)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            label,
            color = if (on) C.onPrimary else C.muted,
            fontSize = 13.sp,
            fontWeight = if (on) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
fun ItemCard(it: Item) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(C.card)
            .background(C.surface)
            .border(1.dp, C.line, C.card)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Brush.linearGradient(listOf(C.primary, C.accent))),
            contentAlignment = Alignment.Center
        ) {
            Text(
                it.title.take(1),
                color = C.onPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                it.title,
                color = C.text,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                it.subtitle,
                color = C.muted,
                fontSize = 12.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(Modifier.width(10.dp))
        Box(
            Modifier
                .clip(C.pill)
                .background(C.primary.copy(alpha = 0.14f))
                .padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            Text(it.tag, color = C.primary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun EmptyBox() {
    Box(
        Modifier
            .fillMaxWidth()
            .clip(C.card)
            .background(C.surface)
            .border(1.dp, C.line, C.card)
            .padding(28.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(D.EMPTY, color = C.muted, fontSize = 14.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun BrowseScreen() {
    var open by remember { mutableIntStateOf(-1) }
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
            Column(Modifier.padding(bottom = 2.dp)) {
                Text(
                    D.BROWSE_TITLE,
                    color = C.text,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(D.BROWSE_SUB, color = C.muted, fontSize = 13.sp)
            }
        }
        gridItems(D.CATS) { c ->
            val i = D.CATS.indexOf(c)
            Column(
                Modifier
                    .clip(C.card)
                    .background(C.surface)
                    .border(1.dp, C.line, C.card)
                    .clickable { open = i }
                    .padding(16.dp)
            ) {
                Box(
                    Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(C.primary.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        c.name.take(1),
                        color = C.primary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Spacer(Modifier.height(10.dp))
                Text(c.name, color = C.text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(2.dp))
                Text(
                    D.COUNT_LABEL.replace("@@N@@", D.ITEMS.count { it.category == c.name }.toString()),
                    color = C.muted,
                    fontSize = 12.5.sp
                )
            }
        }
    }
    if (open >= 0) {
        val c = D.CATS[open]
        AlertDialog(
            onDismissRequest = { open = -1 },
            title = { Text(c.name, fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    val list = D.ITEMS.filter { it.category == c.name }
                    if (list.isEmpty()) {
                        Text(D.EMPTY, color = C.muted)
                    }
                    list.forEach { it ->
                        Text(it.title + "  ·  " + it.tag, color = C.text, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { open = -1 }) { Text(D.OK, color = C.primary) }
            }
        )
    }
}

@Composable
fun AccountScreen() {
    var notif by remember { mutableStateOf(true) }
    var about by remember { mutableStateOf(false) }
    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(58.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(C.primary, C.accent))),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    D.APP_NAME.take(1),
                    color = C.onPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Spacer(Modifier.width(14.dp))
            Column {
                Text(D.APP_NAME, color = C.text, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(D.TAGLINE, color = C.muted, fontSize = 12.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
        Row(
            Modifier
                .fillMaxWidth()
                .clip(C.card)
                .background(C.surface)
                .border(1.dp, C.line, C.card)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(D.NOTIF_LABEL, color = C.text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Text(D.NOTIF_SUB, color = C.muted, fontSize = 12.5.sp)
            }
            Switch(
                checked = notif,
                onCheckedChange = { notif = it },
                colors = SwitchDefaults.colors(checkedThumbColor = C.onPrimary, checkedTrackColor = C.primary)
            )
        }
        Row(
            Modifier
                .fillMaxWidth()
                .clip(C.card)
                .background(C.surface)
                .border(1.dp, C.line, C.card)
                .clickable { about = true }
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(D.ABOUT_LABEL, color = C.text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Text(D.VERSION, color = C.muted, fontSize = 12.5.sp)
        }
        Spacer(Modifier.weight(1f))
        Text(
            D.FOOTER,
            color = C.muted,
            fontSize = 11.5.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
    if (about) {
        AlertDialog(
            onDismissRequest = { about = false },
            title = { Text(D.ABOUT_LABEL, fontWeight = FontWeight.Bold) },
            text = { Text(D.ABOUT_BODY, color = C.text) },
            confirmButton = { TextButton(onClick = { about = false }) { Text(D.OK, color = C.primary) } }
        )
    }
}
