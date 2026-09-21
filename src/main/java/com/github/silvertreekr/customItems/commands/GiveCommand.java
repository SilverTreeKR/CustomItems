package com.github.silvertreekr.customItems.commands;

import com.github.silvertreekr.customItems.models.CustomItem;
import com.github.silvertreekr.customItems.models.Reward;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class GiveCommand extends BukkitCommand {
    private static final List<String> COMPLETIONS;
    static {
        List<String> list = new ArrayList<>();
        for (CustomItem item: CustomItem.values()) {
            list.add(item.name());
        }
        for (Reward reward: Reward.values()) {
            list.add(reward.name());
        }
        for (Reward.ItemCategory category: Reward.ItemCategory.values()) {
            list.add(category.name());
        }
        COMPLETIONS = List.copyOf(list);
    }

    public GiveCommand(@NotNull JavaPlugin plugin) {
        super("지급");
        setPermission("op");
        plugin.getServer().getCommandMap().register("customitems", this);
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String @NotNull [] args) {
        if (args.length < 2) {
            sender.sendRichMessage("<bold>【 아이템 】 <reset>사용법: /지급 [대상 플레이어] [CustomItem/Reward/ItemCategory]");
            if (sender instanceof Player cmdSender) {
                cmdSender.playSound(cmdSender.getLocation(), Sound.BLOCK_ANVIL_LAND, 1.0f, 1.0f);
            }
            return false;
        }
        Player player = Bukkit.getPlayer(args[0]);
        if (player == null) {
            sender.sendRichMessage("<bold>【 아이템 】 <reset><red>대상 플레이어를 찾을 수 없습니다.");
            if (sender instanceof Player cmdSender) {
                cmdSender.playSound(cmdSender.getLocation(), Sound.BLOCK_ANVIL_LAND, 1.0f, 1.0f);
            }
            return false;
        }

        String itemID = args[1];
        try {
            CustomItem customItem = CustomItem.valueOf(itemID.toUpperCase());
            player.give(customItem.create(1));
            sender.sendRichMessage("<bold>【 아이템 】 <reset><aqua>" + itemID + "<reset>을/를 <green>" + player.getName() + "<reset>님께 지급했습니다.");
            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
            return true;
        } catch (IllegalArgumentException ignored) {}

        try {
            Reward reward = Reward.valueOf(itemID.toUpperCase());
            player.give(reward.create(1, player));
            sender.sendRichMessage("<bold>【 아이템 】 <reset><aqua>" + itemID + "<reset>을/를 <green>" + player.getName()+ "<reset>님께 지급했습니다.");
            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
            return true;
        } catch (IllegalArgumentException ignored) {}

        try {
            Reward.ItemCategory category = Reward.ItemCategory.valueOf(itemID.toUpperCase());
            List<ItemStack> items = Reward.createAllByCategory(category, 1);
            for (ItemStack item : items) {
                player.give(item);
            }
            sender.sendRichMessage("<bold>【 아이템 】 <reset><aqua>" + itemID + " <reset>카테고리를 <green>" + player.getName() + "<reset>님께 지급했습니다.");
            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
            return true;
        } catch (IllegalArgumentException e) {
            sender.sendRichMessage("<bold>【 아이템 】 <reset><red>존재하지 않는 아이템 혹은 카테고리입니다.");
            if (sender instanceof Player cmdSender) {
                cmdSender.playSound(cmdSender.getLocation(), Sound.BLOCK_ANVIL_LAND, 1.0f, 1.0f);
            }
            return false;
        }
    }
    // /지급 [대상 플레이어] [CustomItem/Reward/ItemCategory]
    @Override
    public @NotNull List<String> tabComplete(@NotNull CommandSender sender, @NotNull String alias, @NotNull String @NotNull [] args) throws IllegalArgumentException {
        if (args.length == 1) {
            return Bukkit.getOnlinePlayers().stream()
                    .map(Player::getName)
                    .filter(name -> name.toLowerCase()
                            .startsWith(args[0].toLowerCase()))
                    .toList();
        }
        if (args.length == 2) {
            return COMPLETIONS.stream()
                    .filter(name -> name.toLowerCase()
                            .startsWith(args[1].toLowerCase()))
                    .toList();
        }
        return Collections.emptyList();
    }
}
