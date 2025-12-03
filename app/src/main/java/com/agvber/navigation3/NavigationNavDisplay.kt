package com.agvber.navigation3

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.agvber.navigation3.screens.Detail
import com.agvber.navigation3.screens.DetailScreen
import com.agvber.navigation3.screens.ErrorScreen
import com.agvber.navigation3.screens.Home
import com.agvber.navigation3.screens.HomeScreen

@Composable
fun NavigationNavDisplay(modifier: Modifier = Modifier) {
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(Home)

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
    ) { key ->
        entryProvider {
            entry<Home> {
                HomeScreen(
                    onDetailPageRequest = { id ->
                        backStack.add(Detail(id))
                    }
                )
            }
            entry<Detail> {
                DetailScreen(it.id)
            }
            entry {
                ErrorScreen()
            }
        }.invoke(key)
    }
}