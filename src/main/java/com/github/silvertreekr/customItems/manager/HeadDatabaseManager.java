package com.github.silvertreekr.customItems.manager;

import com.github.silvertreekr.customItems.CustomItems;
import me.arcaniax.hdb.api.HeadDatabaseAPI;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;

public class HeadDatabaseManager {
    private final CustomItems plugin;
    private final boolean available;

    public HeadDatabaseManager(CustomItems plugin) {
        this.plugin = plugin;
        this.available = Bukkit.getPluginManager().getPlugin("HeadDatabase") != null;

        if (!available) {
            plugin.getSLF4JLogger().warn("HeadDatabase 플러그인을 찾을 수 없습니다.");
        }
    }

    public ItemStack getHead(String headID) {
        if (!available) {
            plugin.getSLF4JLogger().warn("HeadDatabase 플러그인이 없어 " + headID + " 헤드를 불러올 수 없습니다.");
            return null;
        }

        ItemStack head = new HeadDatabaseAPI().getItemHead(headID);
        if (head == null) {
            plugin.getSLF4JLogger().warn("HeadDatabase API가 " + headID + " 헤드를 찾지 못했습니다.");
        }
        return head;
    }
}