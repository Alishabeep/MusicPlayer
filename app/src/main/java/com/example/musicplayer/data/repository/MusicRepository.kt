package com.example.musicplayer.data.repository

import com.example.musicplayer.R
import com.example.musicplayer.model.Song
class MusicRepository {
    fun getSongs(): List<Song> {
        return listOf(
            Song(
                id = 1,
                title = "Brick by Boring Brick",
                artist = "Paramore",
                cover = R.drawable.cover_paramore,
                audioRes = R.raw.audio_paramore,
                videoRes = R.raw.mv_paramore
            ),

            Song(
                id = 2,
                title = "Hole In The Earth",
                artist = "Deftones",
                cover = R.drawable.cover_deftones,
                audioRes = R.raw.audio_deftones,
                videoRes = R.raw.mv_deftones
            ),
            Song(
                id = 3,
                title = "Rockstar",
                artist = "Nickelback",
                cover = R.drawable.cover_nickelback,
                audioRes = R.raw.audio_nickelback,
                videoRes = R.raw.mv_nickelback
            )
        )
    }
}