package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.AiServiceClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertTrue("Expected non-blank app_name", appName.isNotBlank())
  }

  @Test
  fun `parseExtraHeaders parses valid json and ignores invalid json`() {
    val parsed = AiServiceClient.parseExtraHeaders(
      """{"HTTP-Referer":"https://belajaringgris.local","X-Title":"Belajar Inggris"}"""
    )
    assertEquals("https://belajaringgris.local", parsed["HTTP-Referer"])
    assertEquals("Belajar Inggris", parsed["X-Title"])
    assertEquals(emptyMap<String, String>(), AiServiceClient.parseExtraHeaders("not json"))
    assertEquals(emptyMap<String, String>(), AiServiceClient.parseExtraHeaders(""))
  }

  @Test
  fun `main activity launches without crashing`() {
    val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
    assertTrue(controller.get() != null)
  }
}
