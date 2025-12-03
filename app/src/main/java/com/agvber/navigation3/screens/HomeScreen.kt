package com.agvber.navigation3.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import com.agvber.navigation3.DetailIdRange
import com.agvber.navigation3.ui.theme.Navigation3Theme
import kotlinx.serialization.Serializable
import kotlin.random.Random
import kotlin.random.nextLong

@Serializable
data object Home : NavKey

@Composable
fun HomeScreen(
    onDetailPageRequest: (Long) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Home")
        Button(
            onClick = {
                onDetailPageRequest(Random.nextLong(DetailIdRange))
            }
        ) {
            Text("Go to Detail")
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    Navigation3Theme {
        HomeScreen(onDetailPageRequest = {})
    }
}