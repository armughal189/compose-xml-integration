package io.armughal189.compose_xml_integration

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.fragment.app.FragmentActivity

class MainActivity : FragmentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      App()
    }
  }

  @OptIn(ExperimentalMaterial3Api::class)
  @Composable
  fun App() {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val items = listOf("Home", "Settings")
    Scaffold(
      topBar = {
        TopAppBar(title = {
          Text(
            text = items[selectedIndex],
            modifier = Modifier
              .fillMaxWidth()
              .semantics {
                heading()
              })
        })
      },
      bottomBar = {
        NavigationBar {
          items.forEachIndexed { index, item ->
            NavigationBarItem(
              selected = selectedIndex == index,
              onClick = { selectedIndex = index },
              icon = {},
              label = {
                Text(item)
              })
          }
        }
      }) { innerPadding ->
      Box(modifier = Modifier.padding(innerPadding)) {
        when (selectedIndex) {
          0 -> Home()
          1 -> Settings()
          else -> Exception("Unknown Number")
        }
      }
    }
  }
}

