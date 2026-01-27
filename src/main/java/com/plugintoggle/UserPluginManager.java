package com.plugintoggle;

import net.runelite.client.plugins.PluginManager;
import net.runelite.client.plugins.Plugin;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


public class UserPluginManager
{
    private final PluginManager pluginManager;

    public UserPluginManager(PluginManager pluginManager)
    {
        this.pluginManager = pluginManager;
    }

    public List<PluginData> getUserPlugins()
    {
        List<PluginData> userPlugins = new ArrayList<>();
        Collection<Plugin> installedPlugins= pluginManager.getPlugins();
        for (Plugin plugin : installedPlugins)
        {
            PluginData data = new PluginData(plugin.getName(), pluginManager.isPluginEnabled(plugin));
            userPlugins.add(data);
        }
        return userPlugins;
    }
}
