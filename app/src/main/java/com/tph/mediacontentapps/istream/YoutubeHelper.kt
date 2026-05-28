package com.tph.mediacontentapps.istream

object YoutubeHelper {

    fun extractVideoId(url: String): String? {
        val trimmedUrl = url.trim()

        if (trimmedUrl.isEmpty()) {
            return null
        }

        val patterns = listOf(
            Regex("(?:youtube\\.com/watch\\?v=)([A-Za-z0-9_-]{11})"),
            Regex("(?:youtu\\.be/)([A-Za-z0-9_-]{11})"),
            Regex("(?:youtube\\.com/embed/)([A-Za-z0-9_-]{11})"),
            Regex("(?:youtube\\.com/shorts/)([A-Za-z0-9_-]{11})")
        )

        for (pattern in patterns) {
            val match = pattern.find(trimmedUrl)
            if (match != null) {
                return match.groupValues[1]
            }
        }

        return null
    }

    fun buildIframeHtml(videoId: String): String {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <style>
                    html, body {
                        margin: 0;
                        padding: 0;
                        background-color: black;
                        height: 100%;
                        width: 100%;
                        overflow: hidden;
                    }
                    iframe {
                        height: 100%;
                        width: 100%;
                        border: 0;
                    }
                </style>
            </head>
            <body>
                <iframe
                    src="https://www.youtube.com/embed/$videoId"
                    title="YouTube video player"
                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"
                    allowfullscreen>
                </iframe>
            </body>
            </html>
        """.trimIndent()
    }
}