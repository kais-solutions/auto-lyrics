package com.autolyrics.auto

import com.autolyrics.model.LyricLine

/** The text of the Android Auto now-playing card. */
data class NowPlayingText(val title: String, val subtitle: String)

/**
 * Subtitle for synced lyrics: the current line, marked with ▶, and the next line below it.
 * Before the first line only the upcoming line is shown.
 *
 * [currentText] is the current line as it should be shown, e.g. with the sung word marked.
 */
fun syncedSubtitle(lines: List<LyricLine>, currentIdx: Int, currentText: String?): String {
    val next = lines.getOrNull(currentIdx + 1)?.text?.ifBlank { "♪" }
    if (currentIdx < 0) return next.orEmpty()
    val current = "▶ " + (currentText?.takeIf { it.isNotBlank() } ?: "♪")
    return if (next != null) "$current\n$next" else current
}
