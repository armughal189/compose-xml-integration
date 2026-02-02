package io.armughal189.compose_xml_integration

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun Home() {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Top
  ) {
    Text(
      text = "This is our Home Component",
      modifier = Modifier.fillMaxWidth()
    )
    Text(
      text = "It is build using Jetpack Compose",
      modifier = Modifier.fillMaxWidth()
    )

  }

}