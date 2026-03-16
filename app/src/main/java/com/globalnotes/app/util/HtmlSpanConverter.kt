package com.globalnotes.app.util

import android.text.Html
import android.text.Spannable
import android.text.Spanned
import androidx.core.text.HtmlCompat

object HtmlSpanConverter {
    fun fromHtml(html: String): Spanned {
        return HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_LEGACY)
    }

    fun toHtml(span: Spannable): String {
        return HtmlCompat.toHtml(span, HtmlCompat.TO_HTML_PARAGRAPH_LINES_CONSECUTIVE)
    }
}
