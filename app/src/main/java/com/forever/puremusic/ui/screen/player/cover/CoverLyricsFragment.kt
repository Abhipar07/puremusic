package com.forever.puremusic.ui.screen.player.cover

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import com.forever.puremusic.R
import com.forever.puremusic.extensions.currentFragment
import com.forever.puremusic.ui.component.base.goToDestination
import com.forever.puremusic.ui.screen.MainActivity
import com.forever.puremusic.ui.screen.lyrics.CoverLyricsScreen
import com.forever.puremusic.ui.screen.lyrics.LyricsFragment
import com.forever.puremusic.ui.screen.lyrics.LyricsViewModel
import com.forever.puremusic.ui.screen.player.PlayerViewModel
import com.forever.puremusic.ui.theme.BoomingMusicTheme
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class CoverLyricsFragment : Fragment() {

    private val lyricsViewModel: LyricsViewModel by activityViewModel()
    private val playerViewModel: PlayerViewModel by activityViewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                BoomingMusicTheme {
                    CoverLyricsScreen(
                        lyricsViewModel,
                        playerViewModel,
                        onExpandClick = {
                            if (currentFragment(R.id.fragment_container) is LyricsFragment) {
                                (activity as? MainActivity)?.collapsePanel()
                            } else {
                                goToDestination(requireActivity(), R.id.nav_lyrics)
                            }
                        })
                }
            }
        }
    }
}