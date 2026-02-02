package io.armughal189.compose_xml_integration

import android.view.View
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView

@Composable
fun Settings() {
  val activity = LocalActivity.current as FragmentActivity
  AndroidView(factory = { context ->
    FragmentContainerView(context).apply {
      id = View.generateViewId()
      activity.supportFragmentManager.beginTransaction()
        .replace(id, SettingsFragment())
        .commit()
    }

  })

}