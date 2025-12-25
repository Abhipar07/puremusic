package com.forever.puremusic.data

import com.forever.puremusic.data.model.Song

interface SongProvider {
    val songs: List<Song>
}