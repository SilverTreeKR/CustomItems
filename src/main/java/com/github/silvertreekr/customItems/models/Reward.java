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
    PATRON_FOOD_HAMBURGER(ItemCategory.PATRON_FOOD, "20764", "【 장식 블럭 】 햄버거", itemMeta -> {}),
    PATRON_FOOD_FRIES(ItemCategory.PATRON_FOOD, "124197", "【 장식 블럭 】 감자튀김", itemMeta -> {}),
    PATRON_FOOD_SANDWICH(ItemCategory.PATRON_FOOD, "34013", "【 장식 블럭 】 샌드위치", itemMeta -> {}),
    PATRON_FOOD_BREAD(ItemCategory.PATRON_FOOD, "119984", "【 장식 블럭 】 식빵", itemMeta -> {}),
    PATRON_FOOD_COFFEE(ItemCategory.PATRON_FOOD, "25531", "【 장식 블럭 】 커피", itemMeta -> {}),
    PATRON_FOOD_APPLE(ItemCategory.PATRON_FOOD, "126216", "【 장식 블럭 】 사과", itemMeta -> {}),

    // PATRON_DEFAULT_ORE_BOX
    PATRON_ORE_DEEPSLATE_DIAMOND(ItemCategory.PATRON_ORE, "48934", "【 장식 블럭 】 심층암 다이아몬드 광석", itemMeta -> {}),
    PATRON_ORE_DIAMOND(ItemCategory.PATRON_ORE, "48935", "【 장식 블럭 】 다이아몬드 광석", itemMeta -> {}),
    PATRON_ORE_DEEPSLATE_GOLD(ItemCategory.PATRON_ORE, "48942", "【 장식 블럭 】 심층암 금 광석", itemMeta -> {}),
    PATRON_ORE_GOLD(ItemCategory.PATRON_ORE, "48943", "【 장식 블럭 】 금 광석", itemMeta -> {}),
    PATRON_ORE_DEEPSLATE_IRON(ItemCategory.PATRON_ORE, "48940", "【 장식 블럭 】 심층암 철 광석", itemMeta -> {}),
    PATRON_ORE_IRON(ItemCategory.PATRON_ORE, "48941", "【 장식 블럭 】 철 광석", itemMeta -> {}),
    PATRON_ORE_DEEPSLATE_COAL(ItemCategory.PATRON_ORE, "48936", "【 장식 블럭 】 심층암 석탄 광석", itemMeta -> {}),
    PATRON_ORE_COAL(ItemCategory.PATRON_ORE, "48937", "【 장식 블럭 】 석탄 광석", itemMeta -> {}),
    PATRON_ORE_DEEPSLATE_LAPIS(ItemCategory.PATRON_ORE, "48938", "【 장식 블럭 】 심층암 청금석 광석", itemMeta -> {}),
    PATRON_ORE_LAPIS(ItemCategory.PATRON_ORE, "48939", "【 장식 블럭 】 청금석 광석", itemMeta -> {}),
    PATRON_ORE_DEEPSLATE_REDSTONE(ItemCategory.PATRON_ORE, "48928", "【 장식 블럭 】 심층암 레드스톤 광석", itemMeta -> {}),
    PATRON_ORE_REDSTONE(ItemCategory.PATRON_ORE, "48929", "【 장식 블럭 】 레드스톤 광석", itemMeta -> {}),

    // PATRON_DEFAULT_BLOCK_BOX
    PATRON_BLOCK_DIAMOND_BOX(ItemCategory.PATRON_BLOCK, "51467", "【 장식 블럭 】 다이아몬드가 담긴 상자", itemMeta -> {}),
    PATRON_BLOCK_ENDER_CHEST(ItemCategory.PATRON_BLOCK, "74371", "【 장식 블럭 】 엔더 상자", itemMeta -> {}),
    PATRON_BLOCK_OAK_LOG_BOX(ItemCategory.PATRON_BLOCK, "46062", "【 장식 블럭 】 참나무 원목이 담긴 상자", itemMeta -> {}),
    PATRON_BLOCK_GRASS(ItemCategory.PATRON_BLOCK, "34259", "【 장식 블럭 】 잔디 블럭", itemMeta -> {}),
    PATRON_BLOCK_COBBLESTONE(ItemCategory.PATRON_BLOCK, "29442", "【 장식 블럭 】 조약돌 블럭", itemMeta -> {}),
    PATRON_BLOCK_MOSSY_COBBLESTONE(ItemCategory.PATRON_BLOCK, "29438", "【 장식 블럭 】 이끼 낀 조약돌 블럭", itemMeta -> {}),
    PATRON_BLOCK_STONE(ItemCategory.PATRON_BLOCK, "113156", "【 장식 블럭 】 돌 블럭", itemMeta -> {}),
    PATRON_BLOCK_DIRT(ItemCategory.PATRON_BLOCK, "77197", "【 장식 블럭 】 흙 블럭", itemMeta -> {}),
    PATRON_BLOCK_OAK_LOG(ItemCategory.PATRON_BLOCK, "63226", "【 장식 블럭 】 참나무 원목", itemMeta -> {}),
    PATRON_BLOCK_CRAFTING_TABLE(ItemCategory.PATRON_BLOCK, "65549", "【 장식 블럭 】 제작대", itemMeta -> {}),

    // PATRON_DEFAULT_ETC_BOX
    PATRON_ETC_COFFEE_MACHINE(ItemCategory.PATRON_ETC, "125837", "【 장식 블럭 】 커피 머신",
            itemMeta -> itemMeta.lore(List.of(
                    MiniMessage.miniMessage().deserialize("<white>커피 머신 치고는 너무 작지 않나?")
                            .decoration(TextDecoration.ITALIC, false)
            ))),
    PATRON_ETC_COMPANION_CUBE(ItemCategory.PATRON_ETC, "63953", "【 장식 블럭 】 중형 동행 큐브",
            itemMeta -> itemMeta.lore(List.of(
                    MiniMessage.miniMessage().deserialize("<white>포탈 시리즈에 등장하는 중형 동행 큐브.")
                            .decoration(TextDecoration.ITALIC, false)
            ))),
    PATRON_ETC_RUBIKS_CUBE(ItemCategory.PATRON_ETC, "123499", "【 장식 블럭 】 2x2 루빅 큐브",
            itemMeta -> itemMeta.lore(List.of(
                    MiniMessage.miniMessage().deserialize("<white>놀랍게도 2x2 루빅 큐브는 실존합니다.")
                            .decoration(TextDecoration.ITALIC, false)
            ))),
    PATRON_ETC_TROLL_FACE(ItemCategory.PATRON_ETC, "54713", "【 장식 블럭 】 트롤 페이스",
            itemMeta -> itemMeta.lore(List.of(
                    MiniMessage.miniMessage().deserialize("<white>우리 어디서 많이 뵙지 않았나요?")
                            .decoration(TextDecoration.ITALIC, false)
            ))),
    PATRON_ETC_EARTH(ItemCategory.PATRON_ETC, "81874", "【 장식 블럭 】 지구",
            itemMeta -> itemMeta.lore(List.of(
                    MiniMessage.miniMessage().deserialize("<white>흐흐, 이제 지구는 내 손안에 있다.")
                            .decoration(TextDecoration.ITALIC, false)
            ))),
    PATRON_ETC_CAPYBARA(ItemCategory.PATRON_ETC, "96817", "【 장식 블럭 】 카피바라",
            itemMeta -> itemMeta.lore(List.of(
                    MiniMessage.miniMessage().deserialize("<white>마인크래프트에 왜 추가되지 않은 것인가?")
                            .decoration(TextDecoration.ITALIC, false)
            ))),
    PATRON_ETC_CHICK(ItemCategory.PATRON_ETC, "127232", "【 장식 블럭 】 병아리",
            itemMeta -> itemMeta.lore(List.of(
                    MiniMessage.miniMessage().deserialize("<white>지금 버전에서는 찾아볼 수 없습니다!")
                            .decoration(TextDecoration.ITALIC, false)
            ))),

    // 칭호 : 발설 금지
    DONT_MAKE_SOUND_REWARD(
            ItemCategory.PREFIX,
            Material.TOTEM_OF_UNDYING,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>불사의 토템",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>???: 영웅은 죽지 않아요 !"
                ).decoration(TextDecoration.ITALIC,false)));
            }
    ),

    // 칭호 : 전문 노가다꾼
    PRO_WORKER_REWARD(
            ItemCategory.PREFIX,
            Material.DIAMOND_SHOVEL,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>다이아몬드 삽",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>장인은 도구를 가리지 않지만, 장인도 좋은 도구를 가지는건 좋아합니다."
                ).decoration(TextDecoration.ITALIC, false)));
                itemMeta.addEnchant(Enchantment.UNBREAKING, 3 ,false);
            }
    ),

    // 칭호 : 노가다 반장
    WORKER_LEADER_REWARD(
            ItemCategory.PREFIX,
            Material.GOLDEN_HELMET,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>녹슨 안전모",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>전임자로부터 오랫동안 물려받은 안전모입니다."
                ).decoration(TextDecoration.ITALIC, false)));
                itemMeta.addEnchant(Enchantment.MENDING, 1, false);
                itemMeta.addEnchant(Enchantment.UNBREAKING, 3, false);
            }
    ),

    // 칭호 : 건축가
    BUILDER_REWARD(
            ItemCategory.PREFIX,
            Material.SCAFFOLDING,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>비계",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>사다리의 비교적 최신 버전 형태입니다."
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 칭호 : 건물주
    // 플레이어 인자값 필요
    LANDLORD_REWARD(
            ItemCategory.PREFIX,
            Material.PAPER,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>땅 문서",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<yellow>주인: %player%"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<yellow>아쉽지만 이 문서의 효력은 없습니다 !"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    ),

    // 칭호 : 내가 바로 가우디
    GAUDI_REWARD(
            ItemCategory.PREFIX,
            Material.SPONGE,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>스펀지",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>흡수력이 매우 뛰어난 친구입니다 !"
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 칭호 : 성냥팔이 소녀
    MATCH_GRIL_REWARD(
            ItemCategory.PREFIX,
            Material.REDSTONE,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>레드스톤 가루",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>절대 피가 아닙니다 !"
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 칭호 : 루왁 커피
    KOPI_LUWAK_REWARD(
            ItemCategory.PREFIX,
            Material.POTION,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>루왁 커피",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>어떤 놈이 내렸는지는 몰라도 매우 쓰다."
                ).decoration(TextDecoration.ITALIC, false)));
                if (itemMeta instanceof PotionMeta potionMeta) {
                    potionMeta.addCustomEffect(new PotionEffect(PotionEffectType.INSTANT_DAMAGE, 20, 0), true);
                }
            }
    ),

    // 칭호 : 라바 치킨
    LAVA_CHICKEN_REWARD(
            ItemCategory.PREFIX,
            Material.POTION,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>화염 저항의 물약",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>오렌지 맛이 날거 같지만, 사실 딸기 맛이 납니다 !"
                ).decoration(TextDecoration.ITALIC,false)));
                if (itemMeta instanceof PotionMeta potionMeta) {
                    potionMeta.addCustomEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 20*60*3, 0), true);
                }
            }
    ),

    // 칭호 : 나는 카이사가 될거야
    // 플레이어 인자값 필요
    WANT_TO_BE_KAISA_REWARD(
            ItemCategory.PREFIX,
            Material.PLAYER_HEAD,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>%player%의 머리",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>본인 머리를 헌팅 트로피로 두기엔 너무 마니악하지 않나?"
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 칭호 : 용의 콧물 도둑
    DRAGON_RUNNY_NOSE_THIEF_REWARD(
            ItemCategory.PREFIX,
            Material.DRAGON_BREATH,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>용의 콧물",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>도대체 이런걸 어떻게 포션의 재료로 쓴단 말입니까?"
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 칭호 : 첫걸음
    // 이하 2개 항목 지급
    FIRST_STEP_BREAD_REWARD(
            ItemCategory.PREFIX,
            Material.BREAD,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>빵",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>조금 딱딱하지만 포근함이 느껴지는 빵이다."
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    FIRST_STEP_TORCH_REWARD(
            ItemCategory.PREFIX,
            Material.TORCH,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>횃불",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>동굴을 탐험할 때 유용할 것 같다."
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),
    // 칭호 : 풍년의 손
    HAND_OF_ABUNDANCE_REWARD(
            ItemCategory.PREFIX,
            Material.IRON_HOE,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>철 괭이",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>풍작을 기원하는 농부의 마음이 담겨있습니다."
                ).decoration(TextDecoration.ITALIC, false)));
                itemMeta.addEnchant(Enchantment.FORTUNE, 3 ,false);
            }
    ),

    // 칭호 : 초보 낚시꾼
    NEWBIE_FISHERMAN_REWARD(
            ItemCategory.PREFIX,
            Material.FISHING_ROD,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>낚싯대",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>초보 낚시꾼이 사용하기에는 안성맞춤입니다."
                ).decoration(TextDecoration.ITALIC, false)));
                itemMeta.addEnchant(Enchantment.LURE, 1 ,false);
            }
    ),

    // 칭호 : 어부/강태공
    // 강태공은 이하 1개 항목과 함께 지급
    FISHERMAN_REWARD(
            ItemCategory.PREFIX,
            Material.NAUTILUS_SHELL,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>앵무조개 껍데기",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>안에 소라게가 살고 있을지도 모릅니다 !"
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 칭호 : 강태공
    PRO_FISHERMAN_REWARD(
            ItemCategory.PREFIX,
            Material.NAME_TAG,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <white>이름표",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>사실 이름표를 얻는 것보다 이름 짓는게 더 힘든 일입니다."
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 칭호 : 늑구 주인
    OWNER_OF_WOLF_REWARD(
            ItemCategory.PREFIX,
            Material.BONE,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>보상</gradient>】</bold></#B8860B> <yellow>늑구의 소중한 뼈다귀",
            itemMeta -> {
                itemMeta.lore(List.of(MiniMessage.miniMessage().deserialize(
                        "<yellow>늑구가 당신을 주인으로 인정했습니다 !"
                ).decoration(TextDecoration.ITALIC, false)));
            }
    ),

    // 상점: 경험치 1000EX 쿠폰
    SHOP_EXP_1000_COUPON(
            ItemCategory.SHOP,
            Material.BOOK,
            "<#B8860B><bold>【<gradient:#FFF9C4:#FFFFFF:#FFF9C4>상점</gradient>】</bold></#B8860B> <gradient:#55FF55:#FFFFFF:#55FF55>경험치 1000EX 쿠폰</gradient>",
            itemMeta -> {
                List<Component> itemLore = new ArrayList<>();

                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<white>쿠폰을 사용하여 1000EX 만큼의 경험치를 획득합니다."
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<red>해당 쿠폰은 수선 인첸트에 적용될 수 없습니다 !"
                ).decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize("").decoration(TextDecoration.ITALIC, false));
                itemLore.add(MiniMessage.miniMessage().deserialize(
                        "<bold><aqua>▶ 우클릭하여 사용"
                ).decoration(TextDecoration.ITALIC, false));

                itemMeta.lore(itemLore);
            }
    )
    ;

    public enum ItemCategory {
        PATRON_FOOD,
        PATRON_ORE,
        PATRON_BLOCK,
        PATRON_ETC,
        PREFIX,
        SHOP,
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
            if (itemMeta.hasLore() && itemMeta.lore() != null) {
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