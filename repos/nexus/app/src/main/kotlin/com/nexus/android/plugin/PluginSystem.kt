package com.nexus.android.plugin

import javax.inject.Inject
import javax.inject.Singleton

interface Plugin {
    val id: String
    val name: String
    val version: String
    fun onEnable()
    fun onDisable()
}

@Singleton
class PluginManager @Inject constructor() {
    private val plugins = mutableMapOf<String, Plugin>()

    fun loadPlugin(plugin: Plugin) {
        plugin.onEnable()
        plugins[plugin.id] = plugin
    }

    fun unloadPlugin(id: String) {
        plugins[id]?.onDisable()
        plugins.remove(id)
    }

    fun getPlugins(): List<Plugin> = plugins.values.toList()
}
