package com.forever.puremusic.coil.model

import com.forever.puremusic.data.local.room.PlaylistEntity
import com.forever.puremusic.data.model.Song

class PlaylistImage(val playlistEntity: PlaylistEntity, val songs: List<Song>) {
    override fun toString(): String {
        return buildString {
            append("PlaylistImage{")
            append("playlistEntity=$playlistEntity,")
            append("songs=$songs")
            append("}")
        }
    }
}