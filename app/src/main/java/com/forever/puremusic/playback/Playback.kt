package com.forever.puremusic.playback

object Playback {
    // Custom commands
    const val TOGGLE_SHUFFLE = "com.forever.puremusic.command.shuffle.toggle"
    const val SHUFFLE_OFF = "com.forever.puremusic.command.shuffle.off"
    const val SHUFFLE_ON = "com.forever.puremusic.command.shuffle.on"

    const val CYCLE_REPEAT = "com.forever.puremusic.command.repeat.cycle"
    const val REPEAT_OFF = "com.forever.puremusic.command.repeat.off"
    const val REPEAT_ALL = "com.forever.puremusic.command.repeat.all"
    const val REPEAT_ONE = "com.forever.puremusic.command.repeat.one"

    const val TOGGLE_FAVORITE = "com.forever.puremusic.command.toggle_favorite"

    const val RESTORE_PLAYBACK = "com.forever.puremusic.command.restore_playback"

    const val SET_UNSHUFFLED_ORDER = "com.forever.puremusic.command.set.unshuffled_order"
    const val SET_STOP_POSITION = "com.forever.puremusic.command.set.stop_position"

    // Custom events
    const val EVENT_MEDIA_CONTENT_CHANGED = "com.forever.puremusic.event.media_content_changed"
    const val EVENT_FAVORITE_CONTENT_CHANGED = "com.forever.puremusic.event.favorite_content_changed"
    const val EVENT_PLAYBACK_RESTORED = "com.forever.puremusic.event.playback_restored"
    const val EVENT_PLAYBACK_STARTED = "com.forever.puremusic.event.playback_started"
}