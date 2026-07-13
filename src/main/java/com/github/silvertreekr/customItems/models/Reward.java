package com.github.silvertreekr.customItems.models;

import com.github.silvertreekr.customItems.CustomItems;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public enum Reward {
    // PATRON_DEFAULT_FOOD_BOX
    PATRON_FOOD_HAMBURGER(ItemCategory.PATRON_FOOD, "20764", "【 장식 블럭 】 햄버거"),
    PATRON_FOOD_FRIES(ItemCategory.PATRON_FOOD, "124197", "【 장식 블럭 】 감자튀김"),
    PATRON_FOOD_SANDWICH(ItemCategory.PATRON_FOOD, "34013", "【 장식 블럭 】 샌드위치"),
    PATRON_FOOD_BREAD(ItemCategory.PATRON_FOOD, "119984", "【 장식 블럭 】 식빵"),
    PATRON_FOOD_COFFEE(ItemCategory.PATRON_FOOD, "25531", "【 장식 블럭 】 커피"),
    PATRON_FOOD_APPLE(ItemCategory.PATRON_FOOD, "126216", "【 장식 블럭 】 사과"),

    // PATRON_DEFAULT_ORE_BOX
    PATRON_ORE_DEEPSLATE_DIAMOND(ItemCategory.PATRON_ORE, "48934", "【 장식 블럭 】 심층암 다이아몬드 광석"),
    PATRON_ORE_DIAMOND(ItemCategory.PATRON_ORE, "48935", "【 장식 블럭 】 다이아몬드 광석"),
    PATRON_ORE_DEEPSLATE_GOLD(ItemCategory.PATRON_ORE, "48942", "【 장식 블럭 】 심층암 금 광석"),
    PATRON_ORE_GOLD(ItemCategory.PATRON_ORE, "48943", "【 장식 블럭 】 금 광석"),
    PATRON_ORE_DEEPSLATE_IRON(ItemCategory.PATRON_ORE, "48940", "【 장식 블럭 】 심층암 철 광석"),
    PATRON_ORE_IRON(ItemCategory.PATRON_ORE, "48941", "【 장식 블럭 】 철 광석"),
    PATRON_ORE_DEEPSLATE_COAL(ItemCategory.PATRON_ORE, "48936", "【 장식 블럭 】 심층암 석탄 광석"),
    PATRON_ORE_COAL(ItemCategory.PATRON_ORE, "48937", "【 장식 블럭 】 석탄 광석"),
    PATRON_ORE_DEEPSLATE_LAPIS(ItemCategory.PATRON_ORE, "48938", "【 장식 블럭 】 심층암 청금석 광석"),
    PATRON_ORE_LAPIS(ItemCategory.PATRON_ORE, "48939", "【 장식 블럭 】 청금석 광석"),
    PATRON_ORE_DEEPSLATE_REDSTONE(ItemCategory.PATRON_ORE, "48928", "【 장식 블럭 】 심층암 레드스톤 광석"),
    PATRON_ORE_REDSTONE(ItemCategory.PATRON_ORE, "48929", "【 장식 블럭 】 레드스톤 광석"),

    // PATRON_DEFAULT_BLOCK_BOX
    PATRON_BLOCK_DIAMOND_BOX(ItemCategory.PATRON_BLOCK, "51467", "【 장식 블럭 】 다이아몬드가 담긴 상자"),
    PATRON_BLOCK_ENDER_CHEST(ItemCategory.PATRON_BLOCK, "74371", "【 장식 블럭 】 엔더 상자"),
    PATRON_BLOCK_OAK_LOG_BOX(ItemCategory.PATRON_BLOCK, "46062", "【 장식 블럭 】 참나무 원목이 담긴 상자"),
    PATRON_BLOCK_GRASS(ItemCategory.PATRON_BLOCK, "34259", "【 장식 블럭 】 잔디 블럭"),
    PATRON_BLOCK_COBBLESTONE(ItemCategory.PATRON_BLOCK, "29442", "【 장식 블럭 】 조약돌 블럭"),
    PATRON_BLOCK_MOSSY_COBBLESTONE(ItemCategory.PATRON_BLOCK, "29438", "【 장식 블럭 】 이끼 낀 조약돌 블럭"),
    PATRON_BLOCK_STONE(ItemCategory.PATRON_BLOCK, "113156", "【 장식 블럭 】 돌 블럭"),
    PATRON_BLOCK_DIRT(ItemCategory.PATRON_BLOCK, "77197", "【 장식 블럭 】 흙 블럭"),
    PATRON_BLOCK_OAK_LOG(ItemCategory.PATRON_BLOCK, "63226", "【 장식 블럭 】 참나무 원목"),
    PATRON_BLOCK_CRAFTING_TABLE(ItemCategory.PATRON_BLOCK, "65549", "【 장식 블럭 】 제작대"),

    // PATRON_DEFAULT_ETC_BOX
    PATRON_ETC_COFFEE_MACHINE(ItemCategory.PATRON_ETC, "125837", "【 장식 블럭 】 커피 머신",
            List.of("<white>커피 머신 치고는 너무 작지 않나?")),
    PATRON_ETC_COMPANION_CUBE(ItemCategory.PATRON_ETC, "63953", "【 장식 블럭 】 중형 동행 큐브",
            List.of("<white>포탈 시리즈에 등장하는 중형 동행 큐브.")),
    PATRON_ETC_RUBIKS_CUBE(ItemCategory.PATRON_ETC, "123499", "【 장식 블럭 】 2x2 루빅 큐브",
            List.of("<white>놀랍게도 2x2 루빅 큐브는 실존합니다.")),
    PATRON_ETC_TROLL_FACE(ItemCategory.PATRON_ETC, "54713", "【 장식 블럭 】 트롤 페이스",
            List.of("<white>우리 어디서 많이 뵙지 않았나요?")),
    PATRON_ETC_EARTH(ItemCategory.PATRON_ETC, "81874", "【 장식 블럭 】 지구",
            List.of("<white>흐흐, 이제 지구는 내 손안에 있다.")),
    PATRON_ETC_CAPYBARA(ItemCategory.PATRON_ETC, "96817", "【 장식 블럭 】 카피바라",
            List.of("<white>마인크래프트에 왜 추가되지 않은 것인가?")),
    PATRON_ETC_CHICK(ItemCategory.PATRON_ETC, "127232", "【 장식 블럭 】 병아리",
            List.of("<white>지금 버전에서는 찾아볼 수 없습니다!")),

    // AYA_PRESENT_BOX
    AYA_GRILLED_CHICKEN(ItemCategory.AYA, "112410", "【 장식 블럭 】 구운 치킨"),
    AYA_CAKE(ItemCategory.AYA, "121397", "【 장식 블럭 】 케이크"),
    AYA_GRILLED_MEAT(ItemCategory.AYA, "66920", "【 장식 블럭 】 구운 고기"),
    AYA_SNOWMAN_FIGURE(ItemCategory.AYA, "42567", "【 장식 블럭 】 눈사람 피규어"),
    AYA_STRAWBERRY(ItemCategory.AYA, "4122", "【 장식 블럭 】 딸기"),
    AYA_BROWN_BAG(ItemCategory.AYA, "874", "【 장식 블럭 】 갈색 가방"),
    AYA_WATERMELON(ItemCategory.AYA, "127298", "【 장식 블럭 】 수박"),
    AYA_PENGUIN_FIGURE(ItemCategory.AYA, "126763", "【 장식 블럭 】 펭귄 옷을 입은 피규어"),

    // JONGSIK_PRESENT_BOX
    JONGSIK_MONSTER_A(ItemCategory.JONGSIK, "116472", "【 장식 블럭 】 괴물A"),
    JONGSIK_MONSTER_B(ItemCategory.JONGSIK, "3013", "【 장식 블럭 】 괴물B"),
    JONGSIK_ROTTEN_HEROBRINE(ItemCategory.JONGSIK, "1439", "【 장식 블럭 】 썩은 히로빈"),
    JONGSIK_BROKEN_HEROBRINE(ItemCategory.JONGSIK, "111706", "【 장식 블럭 】 망가진 히로빈"),
    JONGSIK_BEHEADED_STEVE(ItemCategory.JONGSIK, "26678", "【 장식 블럭 】 참수된 스티브"),
    JONGSIK_DEAD_TROLL_FACE(ItemCategory.JONGSIK, "97511", "【 장식 블럭 】 죽은 트롤페이스"),
    JONGSIK_INFECTED_STEVE(ItemCategory.JONGSIK, "90680", "【 장식 블럭 】 감염된 스티브"),
    JONGSIK_MONSTER_C(ItemCategory.JONGSIK, "98283", "【 장식 블럭 】 괴물C"),

    // MUZZI_PRESENT_BOX
    MUZZI_WATERMELON(ItemCategory.MUZZI, "127298", "【 장식 블럭 】 수박"),
    MUZZI_STRAWBERRY(ItemCategory.MUZZI, "4122", "【 장식 블럭 】 딸기"),
    MUZZI_PEACH(ItemCategory.MUZZI, "95650", "【 장식 블럭 】 복숭아"),
    MUZZI_PINEAPPLE(ItemCategory.MUZZI, "52706", "【 장식 블럭 】 파인애플"),
    MUZZI_ORANGE(ItemCategory.MUZZI, "71401", "【 장식 블럭 】 오렌지"),
    MUZZI_GRAPE(ItemCategory.MUZZI, "11", "【 장식 블럭 】 포도"),
    MUZZI_DRAGON_FRUIT(ItemCategory.MUZZI, "127296", "【 장식 블럭 】 용과"),
    MUZZI_CHERRY(ItemCategory.MUZZI, "127294", "【 장식 블럭 】 체리"),
    ;

    public enum ItemCategory {
        PATRON_FOOD,
        PATRON_ORE,
        PATRON_BLOCK,
        PATRON_ETC,
        AYA,
        JONGSIK,
        MUZZI,
        PREFIX,
        ;
    }

    private final ItemCategory category;
    private final Supplier<ItemStack> itemStackSupplier;
    private final Component displayName;
    private final Consumer<ItemMeta> metaConfigurator;

    Reward(ItemCategory category, String headId, String displayName, Consumer<ItemMeta> metaConfigurator) {
        this.category = category;
        this.itemStackSupplier = () -> CustomItems.getHeadDatabaseManager().getHead(headId);
        this.displayName = MiniMessage.miniMessage().deserialize(displayName).decoration(TextDecoration.ITALIC, false);
        this.metaConfigurator = metaConfigurator;
    }

    Reward(ItemCategory category, Material material, String displayName, Consumer<ItemMeta> metaConfigurator) {
        this.category = category;
        this.itemStackSupplier = () -> new ItemStack(material);
        this.displayName = MiniMessage.miniMessage().deserialize(displayName).decoration(TextDecoration.ITALIC, false);
        this.metaConfigurator = metaConfigurator;
    }

    public ItemStack create(int amount) {
        ItemStack itemStack = this.itemStackSupplier.get();

        if (itemStack == null || itemStack.isEmpty()) {
            CustomItems.getInstance().getSLF4JLogger().warn("머리 아이템을 정상적으로 불러오지 못했습니다 !");
            CustomItems.getInstance().getSLF4JLogger().warn("기본 아이템으로 대체합니다.");
            return new ItemStack(Material.PLAYER_HEAD);
        }

        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.customName(this.displayName);
            this.metaConfigurator.accept(itemMeta);
            itemStack.setItemMeta(itemMeta);
        }
        itemStack.setAmount(amount);

        return itemStack;
    }

    public ItemStack create(int amount, Player player) {
        ItemStack itemStack = this.itemStackSupplier.get();

        if (itemStack == null || itemStack.isEmpty()) {
            CustomItems.getInstance().getSLF4JLogger().warn("아이템을 정상적으로 불러오지 못했습니다 !");
            return new ItemStack(Material.PLAYER_HEAD);
        }

        // 머리 정보 치환
        if (player != null && itemStack.getType() == Material.PLAYER_HEAD) {
            if (itemStack.getItemMeta() instanceof SkullMeta skullMeta) {
                skullMeta.setOwningPlayer(player);
                itemStack.setItemMeta(skullMeta);
            }
        }

        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            String playerName = (player != null) ? player.getName() : "";

            // 이름 치환
            String textName = MiniMessage.miniMessage().serialize(this.displayName).replace("%player%", playerName);
            itemMeta.customName(MiniMessage.miniMessage().deserialize(textName).decoration(TextDecoration.ITALIC, false));

            this.metaConfigurator.accept(itemMeta);

            // 로어 치환
            if (itemMeta.hasLore() && itemMeta.getLore() != null) {
                List<Component> replacedLore = new ArrayList<>();
                for (Component line : itemMeta.lore()) {
                    String serializedLine = MiniMessage.miniMessage().serialize(line).replace("%player%", playerName);
                    replacedLore.add(MiniMessage.miniMessage().deserialize(serializedLine).decoration(TextDecoration.ITALIC, false));
                }
                itemMeta.lore(replacedLore);
            }

            itemStack.setItemMeta(itemMeta);
        }
        itemStack.setAmount(amount);

        return itemStack;
    }

    public static List<ItemStack> createAllByCategory(ItemCategory category, int amountEach) {
        List<ItemStack> resultList = new ArrayList<>();

        for (Reward item : values()) {
            if (item.category != category) {
                continue;
            }
            resultList.add(item.create(amountEach));
        }

        return resultList;
    }
}