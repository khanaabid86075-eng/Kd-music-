package com.kdmusic.player

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

data class Track(val title: String, val artist: String, val category: String, val streamUrl: String = "")

class MainActivity : ComponentActivity() {
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        player = ExoPlayer.Builder(this).build()
        setContent { KDMusicApp(
            onPlay = { track ->
                if (track.streamUrl.isNotBlank()) {
                    player?.setMediaItem(MediaItem.fromUri(track.streamUrl))
                    player?.prepare()
                    player?.play()
                }
            },
            onToggle = { if (player?.isPlaying == true) player?.pause() else player?.play() },
            onNext = { },
            onPrevious = { }
        ) }
    }

    override fun onDestroy() {
        player?.release()
        player = null
        super.onDestroy()
    }
}

@Composable
fun KDMusicApp(
    onPlay: (Track) -> Unit,
    onToggle: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit
) {
    val bg = Color(0xFF080A18)
    val tracks = remember {
        listOf(
            Track("Add your first song", "Paste a licensed audio URL to play", "YOUR LIBRARY"),
            Track("Bollywood Collection", "Indian music • Demo category", "BOLLYWOOD"),
            Track("Punjabi Hits", "Indian music • Demo category", "PUNJABI"),
            Track("Bhojpuri Beats", "Indian music • Demo category", "BHOJPURI"),
            Track("Haryanvi Vibes", "Indian music • Demo category", "HARYANVI")
        )
    }
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf(tracks.first()) }
    var url by remember { mutableStateOf("") }
    var playing by remember { mutableStateOf(false) }
    val filtered = tracks.filter { it.title.contains(query, true) || it.artist.contains(query, true) || it.category.contains(query, true) }

    Box(Modifier.fillMaxSize().background(bg)) {
        Box(Modifier.size(260.dp).offset(x = 190.dp, y = (-70).dp).blur(90.dp).background(Color(0xFF6236C9), CircleShape))
        Box(Modifier.size(240.dp).offset(x = (-100).dp, y = 300.dp).blur(100.dp).background(Color(0xFF087DAD), CircleShape))
        Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(22.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("KD MUSIC", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                    Text("YOUR SOUND. YOUR WORLD.", color = Color(0xFFAAA6C8), fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Box(Modifier.size(46.dp).background(Color.White.copy(.09f), CircleShape).border(1.dp, Color.White.copy(.18f), CircleShape), contentAlignment = Alignment.Center) {
                    Text("KD", color = Color(0xFFD9C8FF), fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(24.dp))
            OutlinedTextField(
                value = query, onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search Indian songs, artists...", color = Color(0xFF9B98B2)) },
                leadingIcon = { Icon(Icons.Default.Search, null, tint = Color(0xFFC7A8FF)) },
                singleLine = true,
                shape = RoundedCornerShape(22.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFF9A70FF), unfocusedBorderColor = Color.White.copy(.14f),
                    cursorColor = Color(0xFFBDA0FF), focusedContainerColor = Color.White.copy(.07f),
                    unfocusedContainerColor = Color.White.copy(.06f)
                )
            )
            Spacer(Modifier.height(22.dp))
            Text("MADE FOR INDIA", color = Color(0xFFB9A0FF), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(8.dp))
            Text("Find your next favourite.", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Bollywood", "Punjabi", "Bhojpuri", "Haryanvi").forEach {
                    Box(Modifier.weight(1f).background(Color.White.copy(.07f), RoundedCornerShape(14.dp)).border(1.dp, Color.White.copy(.10f), RoundedCornerShape(14.dp)).padding(vertical = 12.dp), contentAlignment = Alignment.Center) {
                        Text(it, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(if (query.isBlank()) "Discover music" else "Search results", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("${filtered.size} items", color = Color(0xFF9692AE), fontSize = 11.sp)
            }
            Spacer(Modifier.height(8.dp))
            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(9.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
                items(filtered) { track ->
                    Row(
                        Modifier.fillMaxWidth().background(Color.White.copy(.065f), RoundedCornerShape(18.dp))
                            .border(1.dp, Color.White.copy(.10f), RoundedCornerShape(18.dp))
                            .clickable { selected = track; onPlay(track) }.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(48.dp).background(Brush.linearGradient(listOf(Color(0xFF7545D8), Color(0xFF147FA5))), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                            Text("♫", color = Color.White, fontSize = 24.sp)
                        }
                        Column(Modifier.weight(1f).padding(start = 12.dp)) {
                            Text(track.title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Text(track.artist, color = Color(0xFFA8A4BC), fontSize = 11.sp)
                        }
                        Icon(Icons.Default.FavoriteBorder, null, tint = Color(0xFFC6B0FF))
                    }
                }
            }
            Column(Modifier.fillMaxWidth().background(Color(0xFF24213B).copy(.92f), RoundedCornerShape(22.dp)).border(1.dp, Color.White.copy(.15f), RoundedCornerShape(22.dp)).padding(12.dp)) {
                Text("NOW PLAYING", color = Color(0xFFC3A9FF), fontSize = 9.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(selected.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(selected.artist, color = Color(0xFFAAA6C0), fontSize = 11.sp)
                    }
                    IconButton(onClick = onPrevious) { Icon(Icons.Default.SkipPrevious, null, tint = Color.White) }
                    IconButton(onClick = { onToggle(); playing = !playing }) {
                        Icon(if (playing) Icons.Default.Pause else Icons.Default.PlayArrow, null, tint = Color.White, modifier = Modifier.size(30.dp))
                    }
                    IconButton(onClick = onNext) { Icon(Icons.Default.SkipNext, null, tint = Color.White) }
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), horizontalArrangement = Arrangement.SpaceAround) {
                Icon(Icons.Default.Home, null, tint = Color(0xFFC7A8FF))
                Icon(Icons.Default.Search, null, tint = Color(0xFF89859F))
                Icon(Icons.Default.LibraryMusic, null, tint = Color(0xFF89859F))
            }
        }
    }
}
