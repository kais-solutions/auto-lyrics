package com.autolyrics.auto

import com.autolyrics.model.LyricLine

/** The two text rows of the Android Auto now-playing card. */
data class NowPlayingText(val title: String, val subtitle: String)

/**
 * Current line in the large title row, next line in the subtitle row.
 * Before the first line the song name stays on top with the first line as a preview;
 * on the last line the song name moves to the subtitle.
 *
 * [currentText] is the current line as it should be shown, e.g. with the sung word marked.
 */
fun syncedNowPlayingText(
    songLabel: String,
    lines: List<LyricLine>,
    currentIdx: Int,
    currentText: String?
): NowPlayingText {
    val next = lines.getOrNull(currentIdx + 1)?.text?.ifBlank { "♪" }
    if (currentIdx < 0) return NowPlayingText(songLabel, next.orEmpty())
    val current = currentText?.takeIf { it.isNotBlank() } ?: "♪"
    return NowPlayingText(current, next ?: songLabel)
}
