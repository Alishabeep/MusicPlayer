package com.example.musicplayer.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.musicplayer.model.Song

import com.example.musicplayer.ui.component.MiniPlayer
import com.example.musicplayer.ui.component.SongItem
@Composable
fun HomeScreen(
    songs: List<Song>,
    selectedSong: Song?,
    isPlaying: Boolean,
    onSongClick: (Song) -> Unit,
    onMiniPlayerClick: () -> Unit,
    onPlayPause: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF15121E))
            .padding(20.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Good Music, Good Mood.",
            color = Color.White,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Discover your favorite songs",
            color = Color.LightGray
        )
        Spacer(modifier = Modifier.height(28.dp))
        Text(
            text = "Your Playlist",

            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(
                items = songs,
                key = { it.id }
            ) { song ->
                SongItem(
                    song = song,
                    onClick = {
                        onSongClick(song)
                    }
                )
            }
        }
        if (selectedSong != null) {
            Spacer(modifier = Modifier.height(12.dp))
            MiniPlayer(
                song = selectedSong,
                isPlaying = isPlaying,
                onPlayPause = onPlayPause,
                onClick = onMiniPlayerClick
            )
        }
    }
}