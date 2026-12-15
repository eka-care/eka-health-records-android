package eka.care.records.data.entity.models

enum class FileType {
    PDF,
    IMAGE,
    MARKDOWN;

    companion object {
        fun fromString(fileType: String): FileType {
            return when (fileType.trim().lowercase()) {
                "pdf" -> FileType.PDF
                "md", "markdown" -> FileType.MARKDOWN
                else -> FileType.IMAGE
            }
        }

        /** File extension used when a file of this server [fileType] is saved on disk. */
        fun extensionFor(fileType: String?): String {
            return when (fromString(fileType.orEmpty())) {
                PDF -> "pdf"
                MARKDOWN -> "md"
                IMAGE -> "jpg"
            }
        }
    }
}
