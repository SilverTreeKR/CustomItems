package com.github.silvertreekr.customItems.models;

import com.github.silvertreekr.customItems.CustomItems;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public enum CustomItem {

    // 후원자 기본 선물 상자
    PATRON_DEFAULT_PRESENT_BOX(
            "49163",
            "<#B8860B><bold>【 <gradient:#FFF9C4:#FFFFFF:#FFF9C4>후원</gradient> 】</bold></#B8860B><gradient:#FFF9C4:#FFFFFF:#FFF9C4>후원자 상자</gradient>",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<light_purple>후원자를 위해 운영진이 임의로 고른 장식 블럭 35종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 4개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    PATRON_DEFAULT_FOOD_BOX(
            "49162",
            "【 장식 블럭 】 음식 세트",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>음식과 관련된 장식 블럭 6종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 6개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    PATRON_DEFAULT_ORE_BOX(
            "49160",
            "【 장식 블럭 】 광석 세트",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>음식과 관련된 장식 블럭 12종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 12개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    PATRON_DEFAULT_BLOCK_BOX(
            "49159",
            "【 장식 블럭 】 블럭 세트",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>음식과 관련된 장식 블럭 10종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 10개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    PATRON_DEFAULT_ETC_BOX(
            "49161",
            "【 장식 블럭 】 기타 세트",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>기타 장식 블럭 7종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 7개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    AYA_PRESENT_BOX(
            "49158",
            "<gradient:#FF55FF:#9A5CC6:#FF55FF>아야님 전용 선물 상자</gradient>",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>집 꾸미기를 좋아하는 아야님을 위해 운영진이 고심하여 고른 장식 블럭 8종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 9개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    JONGSIK_PRESENT_BOX(
            "49158",
            "<gradient:#A8FF78:#F7FF00:#A8FF78>종식님 전용 선물 상자</gradient>",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>지하 세계에서 거주하는 종식님을 위해 운영진이 고심하여 고른 장식 블럭 8종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 8개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    MUZZI_PRESENT_BOX(
            "49158",
            "<gradient:#FFF59D:#FFFDE7:#FFF59D>무지님 전용 선물 상자</gradient>",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>과일을 좋아하는 무지님을 위해 운영진이 고심하여 고른 장식 블럭 8종이 들어있다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>▶ 아이템 갯수 : 8개"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        ""
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),
    GIM(
            Material.DRIED_KELP,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <reset><light_purple>김",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>이 세상에서 제일 맛있는 음식입니다."
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),
    STOP_DEVELOP_REWARD(
            Material.ELYTRA,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>겉날개",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>여러분들이 그토록 염원하던 겉날개입니다."
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),
    ;

    private final Supplier<ItemStack> itemStackSupplier;
    private final Component displayName;
    private final Consumer<ItemMeta> metaConfigurator;

    CustomItem(String headID, String displayName, Consumer<ItemMeta> metaConfigurator) {
        this.itemStackSupplier = () -> CustomItems.getHeadDatabaseManager().getHead(headID);
        this.displayName = MiniMessage.miniMessage().deserialize(displayName).decoration(TextDecoration.ITALIC, false);
        this.metaConfigurator = metaConfigurator;
    }
    CustomItem(Material material, String displayName, Consumer<ItemMeta> metaConfigurator) {
        this.itemStackSupplier = () -> new ItemStack(material);
        this.displayName = MiniMessage.miniMessage().deserialize(displayName).decoration(TextDecoration.ITALIC, false);
        this.metaConfigurator = metaConfigurator;
    }

    public ItemStack create(int amount) {
        ItemStack itemStack = this.itemStackSupplier.get();
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemStack == null | itemStack.isEmpty()) {
            CustomItems.getInstance().getSLF4JLogger().warn("머리 아이템을 정상적으로 불러오지 못했습니다 !");
            CustomItems.getInstance().getSLF4JLogger().warn("기본 아이템으로 대체합니다.");
            return new ItemStack(Material.PLAYER_HEAD);
        }

        if (itemMeta != null) {
            itemMeta.customName(this.displayName);
            this.metaConfigurator.accept(itemMeta);
            itemStack.setItemMeta(itemMeta);
        }
        itemStack.setAmount(amount);

        return itemStack;
    }
}
