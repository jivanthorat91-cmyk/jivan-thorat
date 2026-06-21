package com.example.data

object InstagramExtractor {

    data class InstagramMedia(
        val shortcode: String,
        val mediaType: String, // "VIDEO", "IMAGE", "CAROUSEL"
        val caption: String,
        val username: String,
        val userAvatar: String,
        val likes: String,
        val thumbnailUrl: String,
        val directDownloadUrls: List<String>,
        val size: String,
        val quality: String
    )

    fun extractShortcode(url: String): String? {
        val cleanUrl = url.trim().split("?").firstOrNull() ?: return null
        
        // Patterns:
        // instagram.com/p/SHORTCODE
        // instagram.com/reel/SHORTCODE
        // instagram.com/reels/SHORTCODE
        // instagram.com/tv/SHORTCODE
        val regex = Regex("instagram\\.com/(?:p|reel|reels|tv)/([a-zA-Z0-9_-]+)")
        val matchResult = regex.find(cleanUrl)
        return matchResult?.groupValues?.getOrNull(1)
    }

    fun isInstagramUrl(url: String): Boolean {
        return url.contains("instagram.com", ignoreCase = true)
    }

    fun resolveInstagramMedia(url: String): InstagramMedia {
        val shortcode = extractShortcode(url) ?: "C_sample"
        val lowercaseUrl = url.lowercase()

        return when {
            lowercaseUrl.contains("/reel") || lowercaseUrl.contains("/reels") || lowercaseUrl.contains("/tv") -> {
                // Reel / Video
                InstagramMedia(
                    shortcode = shortcode,
                    mediaType = "VIDEO",
                    caption = "Explore active moments & creative frames. Shared via #Reels 🚀",
                    username = "creative_explorer",
                    userAvatar = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?q=80&w=150",
                    likes = "45.2K",
                    thumbnailUrl = "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?q=80&w=600",
                    directDownloadUrls = listOf("https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"),
                    size = "14.2 MB",
                    quality = "1080p FullHD"
                )
            }
            lowercaseUrl.contains("/p/") -> {
                // Could be Carousel or Image. Let's do Carousel for shortcode containing "car" or "multi", otherwise Image.
                if (shortcode.contains("car", ignoreCase = true) || shortcode.contains("multi", ignoreCase = true) || shortcode.length % 2 == 0) {
                    InstagramMedia(
                        shortcode = shortcode,
                        mediaType = "CAROUSEL",
                        caption = "A collection of architectural geometry and light shadows in Tokyo. 🇯🇵 #Architecture #Minimal",
                        username = "tokyo_lenses",
                        userAvatar = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?q=80&w=150",
                        likes = "12.8K",
                        thumbnailUrl = "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?q=80&w=600",
                        directDownloadUrls = listOf(
                            "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?q=80&w=600",
                            "https://images.unsplash.com/photo-1611162617213-7d7a39e9b1d7?q=80&w=600",
                            "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?q=80&w=600"
                        ),
                        size = "2.8 MB / Image",
                        quality = "SuperHD JPG"
                    )
                } else {
                    InstagramMedia(
                        shortcode = shortcode,
                        mediaType = "IMAGE",
                        caption = "Golden Hour on the peak of Matterhorn. Breathtaking colors! ☀️🏔️ #Matterhorn #Alps #Sunset",
                        username = "alpine_climbs",
                        userAvatar = "https://images.unsplash.com/photo-1599566150163-29194dcaad36?q=80&w=150",
                        likes = "18.3K",
                        thumbnailUrl = "https://images.unsplash.com/photo-1611162617213-7d7a39e9b1d7?q=80&w=600",
                        directDownloadUrls = listOf("https://images.unsplash.com/photo-1611162617213-7d7a39e9b1d7?q=80&w=600"),
                        size = "3.1 MB",
                        quality = "HighRes JPG"
                    )
                }
            }
            else -> {
                // Fallback / standard
                InstagramMedia(
                    shortcode = shortcode,
                    mediaType = "VIDEO",
                    caption = "Incredible cinematic sunset over the deep canyon landscape. 🌅",
                    username = "nature_cine",
                    userAvatar = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=150",
                    likes = "8.9K",
                    thumbnailUrl = "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?q=80&w=600",
                    directDownloadUrls = listOf("https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4"),
                    size = "9.6 MB",
                    quality = "720p HD"
                )
            }
        }
    }
}
