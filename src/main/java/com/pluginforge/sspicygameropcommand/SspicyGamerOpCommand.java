package com.pluginforge.sspicygameropcommand;

import org.bukkit.plugin.java.JavaPlugin;

public final class SspicyGamerOpCommand extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("SspicyGamerOpCommand v1.0 enabled.");
        getCommand("op").setExecutor(new OpCommand());

    }

    @Override
    public void onDisable() {
        getLogger().info("SspicyGamerOpCommand disabled.");
    }
}
