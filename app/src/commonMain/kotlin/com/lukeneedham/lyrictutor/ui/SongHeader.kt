package com.lukeneedham.lyrictutor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lukeneedham.lyrictutor.data.track.PlayProvider
import com.lukeneedham.lyrictutor.data.track.TrackInfo
import com.lukeneedham.lyrictutor.generated.resources.Res
import com.lukeneedham.lyrictutor.generated.resources.song_cover_description
import com.lukeneedham.lyrictutor.generated.resources.song_open_genius
import com.lukeneedham.lyrictutor.generated.resources.song_translate_again
import com.lukeneedham.lyrictutor.ui.components.AppButton
import com.lukeneedham.lyrictutor.ui.components.AppButtonStyle
import com.lukeneedham.lyrictutor.ui.components.AppIcon
import com.lukeneedham.lyrictutor.ui.components.AppText
import com.lukeneedham.lyrictutor.ui.components.CoverArt
import com.lukeneedham.lyrictutor.ui.components.LanguageTag
import com.lukeneedham.lyrictutor.ui.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

/** The cover, the title and artists of the song, and what can be done with it. [canTranslateAgain]: there are translations to throw away. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun SongHeader(
    track: TrackInfo,
    canTranslateAgain: Boolean,
    /** The languages of the lyrics, the most common first. */
    languages: List<String>,
    /** Whether the colours of the cover are read: the buttons wait for them, so they never show in the app's own colours first. */
    showActions: Boolean,
    playProvider: PlayProvider,
    onPlay: () -> Unit,
    onPlayProviderChange: (PlayProvider) -> Unit,
    onOpenGenius: () -> Unit,
    onTranslateAgain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val theme = AppTheme.current
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        val coverShape = RoundedCornerShape(5.dp)
        CoverArt(
            trackId = track.trackId,
            coverUrl = track.coverUrl,
            contentDescription = stringResource(Res.string.song_cover_description),
            size = 220.dp,
            modifier = Modifier.shadow(elevation = 16.dp, shape = coverShape, clip = false),
        )
        Column(
            modifier = Modifier.padding(top = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            AppText(
                text = track.title,
                size = 26.sp,
                lineHeight = 32.sp,
                weight = FontWeight.Bold,
                textAlign = TextAlign.Center,
            )
            AppText(
                text = track.artists.joinToString(", "),
                color = theme.colors.text.secondary,
                size = 16.sp,
                textAlign = TextAlign.Center,
            )
        }
        if (showActions && languages.isNotEmpty()) {
            FlowRow(
                modifier = Modifier.padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                for (language in languages) LanguageTag(language = language)
            }
        }
        if (showActions) {
            FlowRow(
                modifier = Modifier.padding(top = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                // One pill: play, and the service it plays on, which is the same on every song page
                PlayControl(selected = playProvider, onPlay = onPlay, onSelect = onPlayProviderChange)
                AppButton(
                    text = stringResource(Res.string.song_open_genius),
                    onClick = onOpenGenius,
                    style = AppButtonStyle.Tonal,
                    icon = AppIcon.External,
                )
                if (canTranslateAgain) {
                    AppButton(
                        text = stringResource(Res.string.song_translate_again),
                        onClick = onTranslateAgain,
                        style = AppButtonStyle.Secondary,
                        icon = AppIcon.Refresh,
                    )
                }
            }
        } else {
            // The room the buttons will take, so that the lyrics do not jump down when they come
            Spacer(modifier = Modifier.padding(top = 14.dp).height(48.dp))
        }
    }
}

@Preview
@Composable
private fun Preview() {
    AppTheme {
        SongHeader(
            track = TrackInfo(
                trackId = "6GiCszfL4D2GlCU8tFU3sR",
                title = "Si Me Voy (with The Marías)",
                searchTitle = "Si Me Voy",
                artists = listOf("Cuco", "The Marías"),
                coverUrl = null,
                durationSeconds = 203,
                releaseDate = "2023-03-10",
            ),
            canTranslateAgain = true,
            languages = listOf("Spanish", "English"),
            showActions = true,
            playProvider = PlayProvider.Spotify,
            onPlay = {},
            onPlayProviderChange = {},
            onOpenGenius = {},
            onTranslateAgain = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
