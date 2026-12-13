package com.zonnon.nexus.play.core.app

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.ui.graphics.vector.ImageVector
import com.zonnon.nexus.play.R

object Routes {
    const val DISCOVER = "discover"
    const val SEARCH = "search"
    const val LIBRARY = "library"
    const val RELEASES = "releases"
    const val PROFILE = "profile"
}


enum class TopLevelDestination(
    val route: String,
    val icon: ImageVector,
    val labelRes: Int
) {
    DISCOVER(Routes.DISCOVER, Icons.Rounded.Explore, R.string.nav_discover),
    SEARCH(Routes.SEARCH, Icons.Rounded.Search, R.string.nav_search),
    LIBRARY(Routes.LIBRARY, Icons.Rounded.SportsEsports, R.string.nav_library),
    RELEASES(Routes.RELEASES, Icons.Rounded.CalendarMonth, R.string.nav_releases),
    PROFILE(Routes.PROFILE, Icons.Rounded.Person, R.string.nav_profile),
    ;

    companion object {
        val routes: Set<String> = entries.map { it.route }.toSet()
    }
}