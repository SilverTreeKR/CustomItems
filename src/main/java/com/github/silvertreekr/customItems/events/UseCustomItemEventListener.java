package com.github.silvertreekr.customItems.events;

import com.github.silvertreekr.customItems.CustomItems;
import com.github.silvertreekr.customItems.models.CustomItem;
import com.github.silvertreekr.customItems.models.Reward;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class UseCustomItemEventListener implements Listener {

    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();

    public UseCustomItemEventListener(CustomItems plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onPlayerPlaceCustomItem(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        if (item.isEmpty() || !item.hasItemMeta()) return;

        ItemMeta itemMeta = item.getItemMeta();
        if (!isUsableItem(itemMeta)) return;

        String itemName = PLAIN.serialize(item.displayName());

        if (matchesItem(itemName, CustomItem.PATRON_DEFAULT_PRESENT_BOX.create(1))
                || matchesItem(itemName, CustomItem.PATRON_DEFAULT_FOOD_BOX.create(1))
                || matchesItem(itemName, CustomItem.PATRON_DEFAULT_ORE_BOX.create(1))
                || matchesItem(itemName, CustomItem.PATRON_DEFAULT_BLOCK_BOX.create(1))
                || matchesItem(itemName, CustomItem.PATRON_DEFAULT_ETC_BOX.create(1))
                || matchesItem(itemName, CustomItem.AYA_PRESENT_BOX.create(1))
                || matchesItem(itemName, CustomItem.JONGSIK_PRESENT_BOX.create(1))
                || matchesItem(itemName, CustomItem.MUZZI_PRESENT_BOX.create(1))
        ) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlayerUseCustomItem(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        if (item == null || item.isEmpty() || !item.hasItemMeta()) return;

        ItemMeta itemMeta = item.getItemMeta();
        if (!isUsableItem(itemMeta)) return;

        String itemName = PLAIN.serialize(item.displayName());
        List<ItemStack> contents = null;

        // 아이템을 지급하지 않는 쿠폰형 아이템
        if (matchesItem(itemName, Reward.SHOP_EXP_1000_COUPON.create(1))) {
            event.setCancelled(true);

            player.giveExp(1000);
            item.setAmount(item.getAmount() - 1);
            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
            player.sendRichMessage("<bold>【 아이템 】 <reset><green>성공적으로 1000EX를 획득했습니다.");
        }

        // 아이템 지급하는 박스형 아이템
        if (matchesItem(itemName, CustomItem.PATRON_DEFAULT_PRESENT_BOX.create(1))) {
            contents = List.of(
                    CustomItem.PATRON_DEFAULT_FOOD_BOX.create(1),
                    CustomItem.PATRON_DEFAULT_ORE_BOX.create(1),
                    CustomItem.PATRON_DEFAULT_BLOCK_BOX.create(1),
                    CustomItem.PATRON_DEFAULT_ETC_BOX.create(1)
            );
        } else if (matchesItem(itemName, CustomItem.PATRON_DEFAULT_FOOD_BOX.create(1))) {
            contents = Reward.createAllByCategory(Reward.ItemCategory.PATRON_FOOD, 1);
        } else if (matchesItem(itemName, CustomItem.PATRON_DEFAULT_ORE_BOX.create(1))) {
            contents = Reward.createAllByCategory(Reward.ItemCategory.PATRON_ORE,1);
        } else if (matchesItem(itemName, CustomItem.PATRON_DEFAULT_BLOCK_BOX.create(1))) {
            contents = Reward.createAllByCategory(Reward.ItemCategory.PATRON_BLOCK, 1);
        } else if (matchesItem(itemName, CustomItem.PATRON_DEFAULT_ETC_BOX.create(1))) {
            contents = Reward.createAllByCategory(Reward.ItemCategory.PATRON_ETC, 1);
        } else if (matchesItem(itemName, CustomItem.AYA_PRESENT_BOX.create(1))) {
            contents = Reward.createAllByCategory(Reward.ItemCategory.AYA, 1);
            contents.add(Reward.AYA_BROWN_BAG.create(1));
        } else if (matchesItem(itemName, CustomItem.JONGSIK_PRESENT_BOX.create(1))) {
            contents = Reward.createAllByCategory(Reward.ItemCategory.JONGSIK, 1);
        } else if (matchesItem(itemName, CustomItem.MUZZI_PRESENT_BOX.create(1))) {
            contents = Reward.createAllByCategory(Reward.ItemCategory.MUZZI, 1);
        }

        if (contents == null || contents.isEmpty()) return;

        event.setUseItemInHand(Event.Result.DENY);
        event.setCancelled(true);


        for (ItemStack content : contents) {
            player.getInventory().addItem(content);
        }

        item.setAmount(item.getAmount() - 1);
        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.2f);
        player.sendRichMessage("<bold>【 아이템 】 <reset><green>성공적으로 아이템이 지급되었습니다.");
    }

    private boolean matchesItem(String itemName, ItemStack reference) {
        if (reference == null || !reference.hasItemMeta()) return false;
        return itemName.equals(PLAIN.serialize(reference.displayName()));
    }

    private boolean isUsableItem(ItemMeta itemMeta) {
        if (!itemMeta.hasLore()) return false;

        List<Component> loreComponents = itemMeta.lore();
        if (loreComponents == null) return false;

        return loreComponents.stream()
                .map(PLAIN::serialize)
                .anyMatch(line -> line.contains("▶ 우클릭하여 사용"));
    }
}
