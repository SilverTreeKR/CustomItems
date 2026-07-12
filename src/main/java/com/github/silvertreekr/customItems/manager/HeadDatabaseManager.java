package com.github.silvertreekr.customItems.manager;

import com.github.silvertreekr.customItems.CustomItems;
import me.arcaniax.hdb.api.DatabaseLoadEvent;
import me.arcaniax.hdb.api.HeadDatabaseAPI;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

public class HeadDatabaseManager implements Listener {
    private final CustomItems plugin;
    private HeadDatabaseAPI api;

    public HeadDatabaseManager(CustomItems plugin) {
        this.plugin = plugin;

        if (Bukkit.getPluginManager().getPlugin("HeadDatabase") != null) {
            Bukkit.getPluginManager().registerEvents(this, plugin);
            try {
                this.api = new HeadDatabaseAPI();
                plugin.getSLF4JLogger().info("HeadDatabase API를 생성자에서 즉시 로드하였습니다.");
            } catch (Exception e) {
                plugin.getSLF4JLogger().info("HeadDatabase가 아직 로딩 중입니다. 이벤트를 대기합니다...");
            }
        } else {
            plugin.getSLF4JLogger().warn("HeadDatabase 플러그인을 찾을 수 없습니다.");
        }
    }

    @EventHandler
    public void onDatabaseLoad(DatabaseLoadEvent e) {
        this.api = new HeadDatabaseAPI();
        plugin.getSLF4JLogger().info("HeadDatabase API가 이벤트를 통해 새로고침 되었습니다 !");
    }

    public ItemStack getHead(String headID) {
        if (api == null) {
            plugin.getSLF4JLogger().warn("HeadDatabase API가 아직 로드되지 않았거나 사용할 수 없습니다.");
            return null;
        }
        return api.getItemHead(headID);
    }
}
