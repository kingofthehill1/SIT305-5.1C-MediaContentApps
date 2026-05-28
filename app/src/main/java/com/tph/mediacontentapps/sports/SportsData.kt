package com.tph.mediacontentapps.sports

object SportsData {

    val newsItems = listOf(
        NewsItem(
            id = 1,
            title = "Melbourne Wins Thriller in Final Minutes",
            category = "Football",
            description = "Melbourne secured a dramatic victory after a late goal changed the momentum of the match. The team showed strong defensive discipline and fast attacking movement in the final quarter.",
            imageColor = "#2563EB"
        ),
        NewsItem(
            id = 2,
            title = "Sydney Basketball Star Scores Career High",
            category = "Basketball",
            description = "Sydney's leading guard delivered a career-best scoring performance, carrying the team through a difficult second half and helping secure an important league win.",
            imageColor = "#EA580C"
        ),
        NewsItem(
            id = 3,
            title = "Australia Dominates Cricket Test Opener",
            category = "Cricket",
            description = "Australia opened the test series with a commanding batting and bowling display. The top order built a strong total before the bowlers applied constant pressure.",
            imageColor = "#16A34A"
        ),
        NewsItem(
            id = 4,
            title = "Young Tennis Prospect Reaches Semi Final",
            category = "Tennis",
            description = "A rising tennis player has reached the semi final after a confident straight-sets win. Strong serving and calm baseline play helped control the match.",
            imageColor = "#7C3AED"
        ),
        NewsItem(
            id = 5,
            title = "Local Football Derby Draws Massive Crowd",
            category = "Football",
            description = "The city derby attracted thousands of supporters and delivered a high-energy match filled with tackles, counter attacks, and late chances from both teams.",
            imageColor = "#1D4ED8"
        ),
        NewsItem(
            id = 6,
            title = "Basketball Finals Race Tightens",
            category = "Basketball",
            description = "The finals race has become more intense after several upset results. Coaches are now focusing on defensive structure and bench depth heading into the final rounds.",
            imageColor = "#F97316"
        ),
        NewsItem(
            id = 7,
            title = "Cricket Captain Praises Bowling Unit",
            category = "Cricket",
            description = "The captain praised the team's bowling unit after a disciplined spell restricted the opposition and created early wickets during the middle overs.",
            imageColor = "#15803D"
        ),
        NewsItem(
            id = 8,
            title = "Tennis Veteran Announces Comeback",
            category = "Tennis",
            description = "A former champion has announced a return to competition, aiming to rebuild form through smaller tournaments before attempting another major campaign.",
            imageColor = "#6D28D9"
        )
    )

    fun getItemById(id: Int): NewsItem? {
        return newsItems.find { it.id == id }
    }

    fun getRelatedStories(currentItem: NewsItem): List<NewsItem> {
        return newsItems.filter {
            it.category == currentItem.category && it.id != currentItem.id
        }
    }
}