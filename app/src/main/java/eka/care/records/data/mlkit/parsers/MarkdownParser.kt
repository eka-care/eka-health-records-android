package eka.care.records.data.mlkit.parsers

import android.content.Context
import androidx.core.net.toUri
import eka.care.records.data.mlkit.interfaces.DocumentParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/** Markdown files are already text, so their content is used for search as is. */
class MarkdownParser : DocumentParser {
    override suspend fun parseDocument(filePath: String, context: Context): Result<String> =
        withContext(Dispatchers.IO) {
            runCatching {
                val path = filePath.toUri().path ?: throw IllegalArgumentException("Invalid file path")
                File(path).readText(Charsets.UTF_8)
            }
        }
}
