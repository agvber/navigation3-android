package com.agvber.navigation3.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import com.agvber.navigation3.ui.theme.Navigation3Theme
import kotlinx.serialization.Serializable

@Serializable
data class Detail(val id: Long) : NavKey

@Composable
fun DetailScreen(
    id: Long,
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = "Detail id: $id")
    }
}

@Preview
@Composable
private fun DetailScreenPreview() {
    Navigation3Theme {
        DetailScreen(1)
    }
}