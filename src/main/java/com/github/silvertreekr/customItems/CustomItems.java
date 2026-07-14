package com.github.silvertreekr.customItems;

import com.github.silvertreekr.customItems.commands.GiveCommand;
import com.github.silvertreekr.customItems.events.UseCustomItemEventListener;
import com.github.silvertreekr.customItems.manager.HeadDatabaseManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public final class CustomItems extends JavaPlugin {
    private static CustomItems instance;
    private static HeadDatabaseManager headDatabaseManager;

    public static @NotNull CustomItems getInstance() {
        return instance;
    }

    public static HeadDatabaseManager getHeadDatabaseManager() {
        return headDatabaseManager;
    }

    @Override
    public void onEnable() {
        instance = this;
        headDatabaseManager = new HeadDatabaseManager(this);

        new UseCustomItemEventListener(this);
        new GiveCommand(this);
    }

    @Override
    public void onDisable() {
    }
}
