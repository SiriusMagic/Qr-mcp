package com.zirakusa.qr.mcp

import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.core.content.edit
import com.zirakusa.qr.BuildConfig
import com.zirakusa.qr.data.History
import com.zirakusa.qr.data.Settings
import com.zirakusa.qr.data.SharedValues
import com.zirakusa.qr.data.Source

/**
 * This app's tools for Arka (Gateway Hub), answered on the phone over Android IPC only (FAMILIA.md §3): no server, port,
 * relay or stored token. [HubLinkProvider] (module `familia` › hub) checks it is Arka, the switch and the signature.
 */
object McpMode {
    /** Called on the main thread after a tool changed the history, so the screen reloads it. */
    var onChanged: () -> Unit = {}

    private var prefs: android.content.SharedPreferences? = null
    /** The handler's key, made fresh in memory each start: it never leaves the app (Arka is checked by `familia` › hub). */
    private val token = Token(Token.secret())

    fun load(context: Context) {
        if (prefs != null) return
        val app = context.applicationContext
        val p = app.getSharedPreferences("mcp", Context.MODE_PRIVATE)
        prefs = p
        // The old Modo MCP kept a hub token, the relay key and the device id here: gone with it.
        p.edit { listOf("arka", "relay", "device", "redirect", "tokens", "enabled").forEach(::remove) }
        data = LiveData(app)
    }

    private var data: QrData? = null

    /** One JSON-RPC request from Arka (through [HubLinkProvider]). Null before [load]. */
    fun local(body: String): String? {
        val d = data ?: return null
        return kotlinx.coroutines.runBlocking {
            McpHandler({ listOf(token) }, d, BuildConfig.VERSION_NAME).handle("POST", "/mcp", mapOf("Authorization" to "Bearer ${token.secret}"), emptyMap(), body).body
        }
    }

}

/** The real history for the tools: the same preferences as the screens; every change is shown. */
class LiveData(context: Context) : QrData {
    private val values = SharedValues(context)
    private val history = History(values)
    private val main = Handler(Looper.getMainLooper())
    override fun history() = history.list()
    override fun created(text: String) = if (!Settings(values).keepHistory) null
        else history.add(text, com.zirakusa.qr.data.Entry.QR, Source.CREATED).also { changed() }
    override fun delete(id: Long) = history.delete(id).also { if (it) changed() }
    private fun changed() = main.post { McpMode.onChanged() }
}
