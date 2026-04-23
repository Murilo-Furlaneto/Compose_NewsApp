package br.com.furlaneto.murilo.newsapp.data.mock

import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.entity.Source

val mocks: List<Article> = listOf(

    Article(
        source = Source(
            id = "",
            name = "Css-tricks.com"
        ),
        author = "Saleh Mubashar",
        title = "Alternatives to the !important Keyword",
        description = "Cascade layers, specificity tricks, smarter ordering, and even some clever selector hacks can often replace !important with something cleaner, more predictable, and far less embarrassing to explain to your future self.",
        url = "https://css-tricks.com/alternatives-to-the-important-keyword/",
        urlToImage = "https://i0.wp.com/css-tricks.com/wp-content/uploads/2026/03/important-style.webp",
        publishedAt = "2026-04-07T13:54:43Z",
        content = "Every now and then, I stumble onto an old project..."
    ),

    Article(
        source = Source(
            id = "",
            name = "Gizmodo.com"
        ),
        author = "AJ Dellinger",
        title = "Gemini Is Now Your Permanent Passenger in Google Maps",
        description = "Hopefully it doesn't hallucinate directions.",
        url = "https://gizmodo.com/gemini-is-now-your-permanent-passenger-in-google-maps-2000732868",
        urlToImage = "https://gizmodo.com/app/uploads/2026/03/GoogleMapsGemini-1200x675.jpg",
        publishedAt = "2026-03-12T18:20:45Z",
        content = "Get ready to start seeing “Gemini is my copilot”..."
    ),

    Article(
        source = Source(
            id = "business-insider",
            name = "Business Insider"
        ),
        author = "gweiss@businessinsider.com (Geoff Weiss)",
        title = "After a Y Combinator rejection, this founder raised $15 million for his AI search startup. Read the pitch deck.",
        description = "Daydream raises $15M to enhance AI-driven SEO services with human oversight.",
        url = "https://www.businessinsider.com/daydream-raises-15-m-ai-human-seo-expertise-2026-4",
        urlToImage = "https://i.insider.com/69cad28cf573a637a7567a53?width=1200&format=jpeg",
        publishedAt = "2026-04-02T09:00:01Z",
        content = "As generative AI changes how people search online..."
    ),

    Article(
        source = Source(
            id = "",
            name = "Android Police"
        ),
        author = "Rahul Naskar",
        title = "Google Play Store just killed the worst part of reading app reviews",
        description = "A new button to fix review chaos",
        url = "https://www.androidpolice.com/google-play-store-just-killed-the-worst-part-of-reading-app-reviews/",
        urlToImage = "https://static0.anpoimages.com/wordpress/wp-content/uploads/2026/02/android-mascot-peering-through-a-magnifying-glass-behind-a-large-colorful-3d-google-play-store-logo.png",
        publishedAt = "2026-04-06T11:29:48Z",
        content = "Google Play Store has plenty of smart features..."
    )

)