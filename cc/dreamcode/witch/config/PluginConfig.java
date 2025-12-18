/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.bukkit.Sound
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 */
package cc.dreamcode.witch.config;

import cc.dreamcode.witch.libs.cc.dreamcode.menu.adventure.BukkitMenuBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.configuration.Configuration;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.StorageConfig;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.ListBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.builder.MapBuilder;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.builder.ItemBuilder;
import cc.dreamcode.witch.libs.com.cryptomorin.xseries.XMaterial;
import cc.dreamcode.witch.libs.com.cryptomorin.xseries.XSound;
import cc.dreamcode.witch.libs.eu.okaeri.configs.OkaeriConfig;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Comment;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Comments;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.CustomKey;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Header;
import cc.dreamcode.witch.potion.PotionItem;
import cc.dreamcode.witch.potion.PotionItemEffect;
import cc.dreamcode.witch.potion.PotionItemSize;
import cc.dreamcode.witch.upgrade.UpgradeItem;
import cc.dreamcode.witch.upgrade.UpgradeItemEffect;
import cc.dreamcode.witch.upgrade.UpgradeItemLevel;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

@Configuration(child="config.yml")
@Header(value={"## Dream-Witch (Main-Config) ##"})
public class PluginConfig
extends OkaeriConfig {
    @Comments(value={@Comment, @Comment(value={"Debug pokazuje dodatkowe informacje do konsoli. Lepiej wylaczyc. :P"})})
    @CustomKey(value="debug")
    public boolean debug = true;
    @Comments(value={@Comment, @Comment(value={"Ponizej znajduja sie dane do logowania bazy danych:"})})
    @CustomKey(value="storage-config")
    public StorageConfig storageConfig = new StorageConfig("dreamwitch");
    @Comments(value={@Comment, @Comment(value={"Jak ma wygladac odlamek?"})})
    @CustomKey(value="shard-item")
    public ItemStack shardItem = ItemBuilder.of(XMaterial.PRISMARINE_SHARD.parseItem()).setName("&5&lSmoczy Od\u0142amek").setLore("&8\u2715 &fOd\u0142amek mo\u017cesz wykorzysta\u0107", "&8\u2715 &fu &5Wiedzmy &fna spawn").toItemStack();
    @Comments(value={@Comment, @Comment(value={"Jaki ma byc odtworzony dzwiek, gdy gracza nie stac na zakup?"})})
    @CustomKey(value="cannot-afford-sound")
    public Sound cannotAfford = XSound.ENTITY_VILLAGER_NO.parseSound();
    @Comments(value={@Comment, @Comment(value={"Jak ma wygladac glowne menu wiedzmy?"})})
    @CustomKey(value="witch-main-menu")
    public BukkitMenuBuilder mainMenu = new BukkitMenuBuilder("&5&lWied\u017ama", 5, new MapBuilder<Integer, ItemStack>().put(new Integer[]{0, 8, 36, 44}, ItemBuilder.of(XMaterial.YELLOW_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put((Integer[])new Integer[]{9, 17, 27, 35}, ItemBuilder.of(XMaterial.ORANGE_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put((Integer[])new Integer[]{18, 26}, ItemBuilder.of(XMaterial.WHITE_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put(2, ItemBuilder.of(XMaterial.DRAGON_BREATH.parseItem()).setName("&a&lAktywne Eliksiry").toItemStack()).put(4, ItemBuilder.of(XMaterial.CAULDRON.parseItem()).setName("&b&lLista Wszystkich Eliksirow").setLore(" ", "&aKliknij, aby wy\u015bwietli\u0107.").toItemStack()).put(6, ItemBuilder.of(XMaterial.GOLDEN_PICKAXE.parseItem()).setName("&6&lUlepszenia Postaci").setLore(" ", "&aKliknij, aby wy\u015bwietli\u0107.").addFlags(ItemFlag.HIDE_ATTRIBUTES).toItemStack()).put((Integer[])new Integer[]{19, 20, 21, 22, 23, 24, 25}, ItemBuilder.of(XMaterial.STRUCTURE_VOID.parseItem()).setName("&f\u2b06  &c\u1d18\u1d0f\u1d22\u1d0f\u0455\u1d1b\u1d00\u029f\u1d07  &f\u2b06").setLore("&f\u2b07     &6\u0455\u1d0b\u029f\u1d07\u1d18     &f\u2b07").toItemStack()).put(42, ItemBuilder.of(XMaterial.BIRCH_SIGN.parseItem()).setName("&a&lSpecjalne Oferty").setLore("&8\u2715 &dWied\u017ama &7ka\u017cdego dnia przygotowuje nam &aspecjaln\u0105 ofert\u0119", "&8\u2715 &7z &eKluczami&7, &6LuckyBlockami &7i &c&lELIKSIRAMI&7!", "&8\u2715 &7Mo\u017cesz te\u017c sprawdzi\u0107 &bdost\u0119pne &7i &aaktywne", "&8\u2715 &7eliksiry oraz &eulepsza\u0107 swoje perki&7!", " ", "&8\u2715 &aNowa oferta &7jest dost\u0119pna &ecodziennie o p\u00f3\u0142nocy &7(&e00:00&7)!", "&8\u2715 &7Przekup &dwied\u017am\u0119 &7od\u0142amkami, aby wylosowa\u0107 kolejny pakiet przedmiot\u00f3w!").toItemStack()).put(43, ItemBuilder.of(XMaterial.CRAFTING_TABLE.parseItem()).setName("&f\u267b &aOd\u015bwie\u017c ofert\u0119 sklepu &f\u267b").setLore("&8\u2715 &7Cena: &f4x &5Smoczy Od\u0142amek").toItemStack()).build());
    @Comments(value={@Comment, @Comment(value={"Na ktorym miejscu znajduje sie przycisk od zobaczenia listy eliksirow?"})})
    @CustomKey(value="witch-main-menu-list-slot")
    public int mainMenuListSlot = 4;
    @Comments(value={@Comment, @Comment(value={"Na ktorym miejscu znajduje sie przycisk od otworzenia ulepszen postaci?"})})
    @CustomKey(value="witch-main-menu-upgrade-slot")
    public int mainMenuUpgradeSlot = 6;
    @Comments(value={@Comment, @Comment(value={"Na ktorym miejscu znajduje sie przycisk od wylosowania nowych przedmiotow w sklepie?"})})
    @CustomKey(value="witch-main-menu-reroll-slot")
    public int mainMenuRerollSlot = 43;
    @Comments(value={@Comment, @Comment(value={"Ile odlamkow kosztuje wylosowanie nowych przedmiotow?"})})
    @CustomKey(value="witch-main-menu-reroll-cost")
    public int mainMenuRerollCost = 4;
    @Comments(value={@Comment, @Comment(value={"Na ktorym miejscu znajduje sie informacja z aktywnymi potkami?"})})
    @CustomKey(value="witch-main-menu-active-slot")
    public int mainMenuActiveSlot = 2;
    @Comments(value={@Comment, @Comment(value={"Jaka informacja ma byc dodawana do lore aktywnych mikstur"})})
    @CustomKey(value="witch-main-menu-active-potions")
    public List<String> mainMenuActivePotions = ListBuilder.of("&8\u2261 {name}", "&8&l\u21aa &r&fAktywny jeszcze przez: {time}");
    @Comments(value={@Comment, @Comment(value={"Jak ma wygladac lore przedmiotu do zakupienia?"})})
    @CustomKey(value="witch-main-menu-shop-item-lore")
    public List<String> mainMenuShopItemLore = ListBuilder.of("&7&m-<--------<<-------->>-------->-", " ", "&8\u2715 &fMo\u017cna kupi\u0107 jeszcze &6{limit} razy", "&8\u2715 &fCena:");
    @Comments(value={@Comment, @Comment(value={"Format kosztu pieniedzy w sklepie:"})})
    @CustomKey(value="witch-main-menu-shop-item-money-cost-format")
    public String moneyFormat = " &8- &6${money}";
    @Comments(value={@Comment, @Comment(value={"Format kosztu odlamkow w sklepie:"})})
    @CustomKey(value="witch-main-menu-shop-item-shards-cost-format")
    public String shardFormat = " &8- &f{shards}x &5Smoczy Od\u0142amek";
    @Comments(value={@Comment, @Comment(value={"Jak ma wygladac status przedmiotu, gdy mozna zakupic?"})})
    @CustomKey(value="witch-main-menu-shop-item-status-true")
    public String mainMenuShopItemStatusTrue = "&aKliknij, aby kupi\u0107 przedmiot";
    @Comments(value={@Comment, @Comment(value={"Jak ma wygladac status przedmiotu, gdy nie mozna zakupic?"})})
    @CustomKey(value="witch-main-menu-shop-item-status-false")
    public String mainMenuShopItemStatusFalse = "&cDzisiaj ju\u017c wykupi\u0142e\u015b ca\u0142y asortyment!";
    @Comments(value={@Comment, @Comment(value={"Na ktorych miejscach maja byc dostepne przedmioty do kupienia?"})})
    @CustomKey(value="witch-main-menu-shop-slots")
    public Map<PotionItemSize, Integer> mainMenuShopSlots = new MapBuilder<PotionItemSize, Integer>().put(PotionItemSize.SMALL, Integer.valueOf(37)).put(PotionItemSize.MEDIUM, (Integer)38).put(PotionItemSize.BIG, (Integer)39).put(PotionItemSize.OTHER, (Integer)40).build();
    @Comments(value={@Comment, @Comment(value={"Jak ma wygladac menu z lista potek?"})})
    @CustomKey(value="witch-potions-menu")
    public BukkitMenuBuilder potionsMenu = new BukkitMenuBuilder("&5&lWied\u017ama", 5, new MapBuilder<Integer, ItemStack>().put(new Integer[]{0, 8, 36, 44}, ItemBuilder.of(XMaterial.YELLOW_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put((Integer[])new Integer[]{9, 17, 27, 35}, ItemBuilder.of(XMaterial.ORANGE_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put((Integer[])new Integer[]{18, 26}, ItemBuilder.of(XMaterial.WHITE_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put(21, ItemBuilder.of(XMaterial.BIRCH_SIGN.parseItem()).setName("&b&lEliksiry").setLore("&8\u2715 &aPo prawej &7stronie znajduje si\u0119 lista wszystkich &adost\u0119pnych eliksir\u00f3w &f\u27a1", "&8\u2715 &7Ka\u017cdy z nich jest dost\u0119pny do zakupu", "&8\u2715 &7&ntylko i wy\u0142\u0105cznie&r &7w &especjalnych ofertach &7u &dwied\u017amy", " ", "&8\u2715 &7List\u0119 posiadanych eliksir\u00f3w mo\u017cesz sprawdzi\u0107 u wied\u017amy w opcji &aAktywne Eliksiry").toItemStack()).put(39, ItemBuilder.of(XMaterial.BARRIER.parseItem()).setName("&c&lPowr\u00f3t").toItemStack()).build());
    @Comments(value={@Comment, @Comment(value={"Na ktorym miejscu znajduje sie przycisk od powrotu?"})})
    @CustomKey(value="witch-potions-menu-back-slot")
    public int potionsMenuBackSlot = 39;
    @Comments(value={@Comment, @Comment(value={"Jaka informacja ma byc dodana do kazdej potki?"})})
    @CustomKey(value="witch-potions-menu-lore")
    public List<String> potionsMenuLore = ListBuilder.of(" ", "&aEliksir mo\u017cna kupi\u0107 w sklepie wied\u017amy &7(poprzednia strona)");
    @Comments(value={@Comment, @Comment(value={"Jak ma wygladac menu z ulepszeniami postaci?"})})
    @CustomKey(value="witch-upgrades-menu")
    public BukkitMenuBuilder upgradesMenu = new BukkitMenuBuilder("&5&lWied\u017ama", 5, new MapBuilder<Integer, ItemStack>().put(new Integer[]{0, 8, 36, 44}, ItemBuilder.of(XMaterial.YELLOW_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put((Integer[])new Integer[]{9, 17, 27, 35}, ItemBuilder.of(XMaterial.ORANGE_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put((Integer[])new Integer[]{18, 26}, ItemBuilder.of(XMaterial.WHITE_STAINED_GLASS_PANE.parseItem()).setName(" ").toItemStack()).put(40, ItemBuilder.of(XMaterial.BARRIER.parseItem()).setName("&c&lPowr\u00f3t").toItemStack()).build());
    @Comments(value={@Comment, @Comment(value={"Na ktorym miejscu znajduje sie przycisk od powrotu?"})})
    @CustomKey(value="witch-upgrades-menu-back-slot")
    public int upgradesMenuBackSlot = 40;
    @Comments(value={@Comment, @Comment(value={"Jaka informacja ma byc podana w aktualnym poziomie, gdy gracz nie kupowal jeszcze tego ulepszenia?"})})
    @CustomKey(value="witch-upgrades-menu-level-zero")
    public String upgradesMenuLevelZero = "Nieodblokowane";
    @Comments(value={@Comment, @Comment(value={"Na ktorych slotach maja znajdowac sie ulepszenia?"})})
    @CustomKey(value="witch-upgrades-slots")
    public Map<UpgradeItemEffect, Integer> upgradesSlots = new MapBuilder<UpgradeItemEffect, Integer>().put(UpgradeItemEffect.HEAL, Integer.valueOf(19)).put(UpgradeItemEffect.RANKING, (Integer)21).put(UpgradeItemEffect.FIREWORK_LOCK, (Integer)23).put(UpgradeItemEffect.STRENGTH, (Integer)25).build();
    @Comments(value={@Comment, @Comment(value={"Ile razy mozna zakupic dane rzeczy dziennie?"})})
    @CustomKey(value="witch-shop-purchase-limits")
    public Map<PotionItemSize, Integer> purchaseLimit = MapBuilder.of(PotionItemSize.SMALL, 1, PotionItemSize.MEDIUM, 1, PotionItemSize.BIG, 1, PotionItemSize.OTHER, 4);
    @Comments(value={@Comment, @Comment(value={"Lista mikstur, oraz innych rzeczy do zakupienia dostepnych w grze:"}), @Comment(value={"(ZMIANA ID NIE JEST ZALECANA)"})})
    @CustomKey(value="witch-potion-list")
    public Map<String, PotionItem> potionList = new MapBuilder<String, PotionItem>().put("strength-small-potion", new PotionItem(ItemBuilder.of(XMaterial.RED_DYE.parseItem()).setName("&c&l\u1d0d\u1d00\u029f\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u0455\u026a\u029f\u028f").setLore("&8\u2715 &7Czas trwania: &f3 dni", "&8\u2715 &7Po u\u017cyciu: &cZadajesz wi\u0119ksze obra\u017cenia o &f1&c\u2694").toItemStack(), PotionItemSize.SMALL, PotionItemEffect.STRENGTH, 1.0, 5, Duration.ofDays(3L), false, null, 6, 0)).put("health-small-potion", new PotionItem(ItemBuilder.of(XMaterial.LIME_DYE.parseItem()).setName("&a&l\u1d0d\u1d00\u029f\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d22\u028f\u1d04\u026a\u1d00").setLore("&8\u2715 &7Czas trwania: &f3 dni", "&8\u2715 &7Po u\u017cyciu: &aPowi\u0119ksza twoje maksymalne \u017cycie o &f0.5&c\u2764").toItemStack(), PotionItemSize.SMALL, PotionItemEffect.HEALTH, 0.5, 14, Duration.ofDays(3L), false, null, 6, 0)).put("memory-small-potion", new PotionItem(ItemBuilder.of(XMaterial.YELLOW_DYE.parseItem()).setName("&e&l\u1d0d\u1d00\u029f\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d18\u1d00\u1d0d\u026a\u1d07\u1d04\u026a").setLore("&8\u2715 &7Czas trwania: &f3 dni", "&8\u2715 &7Po u\u017cyciu: &eZachowujesz o &f5% &ewi\u0119cej &6przedmiot\u00f3w po \u015bmierci").toItemStack(), PotionItemSize.SMALL, PotionItemEffect.MEMORY, 5.0, 23, Duration.ofDays(3L), false, null, 6, 0)).put("lucky-small-potion", new PotionItem(ItemBuilder.of(XMaterial.PURPLE_DYE.parseItem()).setName("&d&l\u1d0d\u1d00\u029f\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u0455\u1d22\u1d04\u1d22\u1d07\u0455\u1d04\u026a\u1d00").setLore("&8\u2715 &7Czas trwania: &f3 dni", "&8\u2715 &7Po u\u017cyciu: &dPosiadasz o &f15% &dwi\u0119kszy drop z &5generator\u00f3w").toItemStack(), PotionItemSize.SMALL, PotionItemEffect.LUCKY, 15.0, 32, Duration.ofDays(3L), false, null, 6, 0)).put("durability-small-potion", new PotionItem(ItemBuilder.of(XMaterial.LIGHT_BLUE_DYE.parseItem()).setName("&b&l\u1d0d\u1d00\u029f\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d21\u028f\u1d1b\u0280\u1d22\u028f\u1d0d\u1d00\u029f\u1d0f\u0455\u1d04\u026a").setLore("&8\u2715 &7Czas trwania: &f3 dni", "&8\u2715 &7Po u\u017cyciu: &bBlokujesz &f2% &buderze\u0144 od innych graczy").toItemStack(), PotionItemSize.SMALL, PotionItemEffect.DURABILITY, 2.0, 41, Duration.ofDays(3L), false, null, 6, 0)).put("strength-medium-potion", new PotionItem(ItemBuilder.of(XMaterial.RED_DYE.parseItem()).setName("&c&l\u0455\u0280\u1d07\u1d05\u0274\u026a \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u0455\u026a\u029f\u028f").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &cZadajesz wi\u0119ksze obra\u017cenia o &f2&c\u2694").toItemStack(), PotionItemSize.MEDIUM, PotionItemEffect.STRENGTH, 2.0, 6, Duration.ofDays(14L), false, null, 20, 10)).put("health-medium-potion", new PotionItem(ItemBuilder.of(XMaterial.LIME_DYE.parseItem()).setName("&a&l\u0455\u0280\u1d07\u1d05\u0274\u026a \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d22\u028f\u1d04\u026a\u1d00").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &aPowi\u0119ksza twoje maksymalne \u017cycie o &f1&c\u2764").toItemStack(), PotionItemSize.MEDIUM, PotionItemEffect.HEALTH, 1.0, 15, Duration.ofDays(14L), false, null, 20, 10)).put("memory-medium-potion", new PotionItem(ItemBuilder.of(XMaterial.YELLOW_DYE.parseItem()).setName("&e&l\u0455\u0280\u1d07\u1d05\u0274\u026a \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d18\u1d00\u1d0d\u026a\u1d07\u1d04\u026a").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &eZachowujesz o &f12% &ewi\u0119cej &6przedmiot\u00f3w po \u015bmierci").toItemStack(), PotionItemSize.MEDIUM, PotionItemEffect.MEMORY, 12.0, 24, Duration.ofDays(14L), false, null, 20, 10)).put("lucky-medium-potion", new PotionItem(ItemBuilder.of(XMaterial.PURPLE_DYE.parseItem()).setName("&d&l\u0455\u0280\u1d07\u1d05\u0274\u026a \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u0455\u1d22\u1d04\u1d22\u1d07\u0455\u1d04\u026a\u1d00").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &dPosiadasz o &f25% &dwi\u0119kszy drop z &5generator\u00f3w").toItemStack(), PotionItemSize.MEDIUM, PotionItemEffect.LUCKY, 25.0, 33, Duration.ofDays(14L), false, null, 20, 10)).put("durability-medium-potion", new PotionItem(ItemBuilder.of(XMaterial.LIGHT_BLUE_DYE.parseItem()).setName("&b&l\u0455\u0280\u1d07\u1d05\u0274\u026a \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d21\u028f\u1d1b\u0280\u1d22\u028f\u1d0d\u1d00\u029f\u1d0f\u0455\u1d04\u026a").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &bBlokujesz &f3% &buderze\u0144 od innych graczy").toItemStack(), PotionItemSize.MEDIUM, PotionItemEffect.DURABILITY, 3.0, 42, Duration.ofDays(14L), false, null, 20, 10)).put("strength-big-potion", new PotionItem(ItemBuilder.of(XMaterial.RED_DYE.parseItem()).setName("&c&l\u1d0f\u0262\u0280\u1d0f\u1d0d\u0274\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u0455\u026a\u029f\u028f").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &cZadajesz wi\u0119ksze obra\u017cenia o &f4&c\u2694").toItemStack(), PotionItemSize.BIG, PotionItemEffect.STRENGTH, 4.0, 7, Duration.ofDays(14L), false, null, 0, 70)).put("health-big-potion", new PotionItem(ItemBuilder.of(XMaterial.LIME_DYE.parseItem()).setName("&a&l\u1d0f\u0262\u0280\u1d0f\u1d0d\u0274\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d22\u028f\u1d04\u026a\u1d00").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &aPowi\u0119ksza twoje maksymalne \u017cycie o &f2&c\u2764").toItemStack(), PotionItemSize.BIG, PotionItemEffect.HEALTH, 2.0, 16, Duration.ofDays(14L), false, null, 0, 70)).put("memory-big-potion", new PotionItem(ItemBuilder.of(XMaterial.YELLOW_DYE.parseItem()).setName("&e&l\u1d0f\u0262\u0280\u1d0f\u1d0d\u0274\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d18\u1d00\u1d0d\u026a\u1d07\u1d04\u026a").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &eZachowujesz o &f25% &ewi\u0119cej &6przedmiot\u00f3w po \u015bmierci").toItemStack(), PotionItemSize.BIG, PotionItemEffect.MEMORY, 25.0, 25, Duration.ofDays(14L), false, null, 0, 70)).put("lucky-big-potion", new PotionItem(ItemBuilder.of(XMaterial.PURPLE_DYE.parseItem()).setName("&d&l\u1d0f\u0262\u0280\u1d0f\u1d0d\u0274\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u0455\u1d22\u1d04\u1d22\u1d07\u0455\u1d04\u026a\u1d00").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &dPosiadasz o &f50% &dwi\u0119kszy drop z &5generator\u00f3w").toItemStack(), PotionItemSize.BIG, PotionItemEffect.LUCKY, 50.0, 34, Duration.ofDays(14L), false, null, 0, 70)).put("durability-big-potion", new PotionItem(ItemBuilder.of(XMaterial.LIGHT_BLUE_DYE.parseItem()).setName("&b&l\u1d0f\u0262\u0280\u1d0f\u1d0d\u0274\u028f \u1d07\u029f\u026a\u1d0b\u0455\u026a\u0280 \u1d21\u028f\u1d1b\u0280\u1d22\u028f\u1d0d\u1d00\u029f\u1d0f\u0455\u1d04\u026a").setLore("&8\u2715 &7Czas trwania: &f14 dni", "&8\u2715 &7Po u\u017cyciu: &bBlokujesz &f6% &buderze\u0144 od innych graczy").toItemStack(), PotionItemSize.BIG, PotionItemEffect.DURABILITY, 6.0, 43, Duration.ofDays(14L), false, null, 0, 70)).put("minebox-case-key", new PotionItem(ItemBuilder.of(XMaterial.TRIPWIRE_HOOK.parseItem()).setName("&eKlucz do skrzyni &bMine&3Box").setLore("&8\u2715 &2Skrzynke &7mozesz otworzyc", "&8\u2715 &7na spawn lub komenda", "&8\u2715 &a/otworzskrzynie minebox").toItemStack(), PotionItemSize.OTHER, PotionItemEffect.NONE, 0.0, 0, Duration.ZERO, true, "say Hej {player}", 0, 4)).build();
    @Comments(value={@Comment, @Comment(value={"Jaki JASNY kolor ma byc w ulepszeniach, gdy gracz nie posiada zakupionego?"})})
    @CustomKey(value="witch-upgrade-false-bright")
    public String upgradeFalseBright = "&c";
    @Comments(value={@Comment, @Comment(value={"Jaki CIEMNY kolor ma byc w ulepszeniach, gdy gracz nie posiada zakupionego?"})})
    @CustomKey(value="witch-upgrade-false-dark")
    public String upgradeFalseDark = "&4";
    @Comments(value={@Comment, @Comment(value={"Jaki JASNY kolor ma byc w ulepszeniach, gdy gracz posiada zakupiony?"})})
    @CustomKey(value="witch-upgrade-true-bright")
    public String upgradeTrueBright = "&a";
    @Comments(value={@Comment, @Comment(value={"Jaki CIEMNY kolor ma byc w ulepszeniach, gdy gracz posiada zakupiony?"})})
    @CustomKey(value="witch-upgrade-true-dark")
    public String upgradeTrueDark = "&2";
    @Comments(value={@Comment, @Comment(value={"Jakie lore ma sie dodawac, po dostepnych ulepszeniach?"})})
    @CustomKey(value="witch-upgrade-append-lore")
    public List<String> upgradeAppendLore = ListBuilder.of(" ", "&8\u2715 &7Koszt: &5{cost}x Smoczych Od\u0142amk\u00f3w", " ", "&eKliknij, aby ulepszy\u0107");
    @Comments(value={@Comment, @Comment(value={"Lista z dostepnymi ulepszeniami postaci:"})})
    @CustomKey(value="witch-upgrade-list")
    public List<UpgradeItem> upgradeList = new ListBuilder<UpgradeItem>().add(new UpgradeItem(ItemBuilder.of(XMaterial.NETHERITE_SWORD.parseItem()).addFlags(ItemFlag.HIDE_ATTRIBUTES).setName("&a&lPerk Wampiryzmu").setLore("&8\u2715 &7Aktualny poziom: &c{level}", " ", "&8\u2715 &6Poziomy:").toItemStack(), UpgradeItemEffect.HEAL, new MapBuilder<Integer, UpgradeItemLevel>().put(1, new UpgradeItemLevel("I", 1.5, 50, "&8\u2715 {status_bright}I &8- {status_dark}1.5% {status_bright}szans na {status_dark}wyleczenie")).put(2, new UpgradeItemLevel("II", 2.5, 100, "&8\u2715 {status_bright}II &8- {status_dark}2.5% {status_bright}szans na {status_dark}wyleczenie")).put(3, new UpgradeItemLevel("III", 3.75, 150, "&8\u2715 {status_bright}III &8- {status_dark}3.75% {status_bright}szans na {status_dark}wyleczenie")).put(4, new UpgradeItemLevel("IV", 5.0, 200, "&8\u2715 {status_bright}IV &8- {status_dark}5% {status_bright}szans na {status_dark}wyleczenie")).build())).add(new UpgradeItem(ItemBuilder.of(XMaterial.GOLDEN_SWORD.parseItem()).addFlags(ItemFlag.HIDE_ATTRIBUTES).setName("&a&lPerk Rankingu").setLore("&8\u2715 &7Aktualny poziom: &c{level}", " ", "&8\u2715 &6Poziomy:").toItemStack(), UpgradeItemEffect.RANKING, new MapBuilder<Integer, UpgradeItemLevel>().put(1, new UpgradeItemLevel("I", 1.1, 50, "&8\u2715 {status_bright}I &8- {status_bright}wi\u0119kszy {status_dark}ranking {status_bright}z zab\u00f3jstw o {status_dark}10%")).put(2, new UpgradeItemLevel("II", 1.2, 100, "&8\u2715 {status_bright}II &8- {status_bright}wi\u0119kszy {status_dark}ranking {status_bright}z zab\u00f3jstw o {status_dark}20%")).put(3, new UpgradeItemLevel("III", 1.35, 150, "&8\u2715 {status_bright}III &8- {status_bright}wi\u0119kszy {status_dark}ranking {status_bright}z zab\u00f3jstw o {status_dark}35%")).put(4, new UpgradeItemLevel("IV", 1.5, 200, "&8\u2715 {status_bright}IV &8- {status_bright}wi\u0119kszy {status_dark}ranking {status_bright}z zab\u00f3jstw o {status_dark}50%")).build())).add(new UpgradeItem(ItemBuilder.of(XMaterial.LEAD.parseItem()).setName("&5&lPerk Uwi\u0119zienia").setLore("&8\u2715 &7Po &fuderzeniu &7gracza masz &f5% szans", "&8\u2715 &7na &cuniemo\u017cliwienie &7mu korzystania", "&8\u2715 &7z &ffajerwerek &7na &fkr\u00f3tki czas", " ", "&8\u2715 &7Aktualny poziom: &c{level}", " ", "&8\u2715 &6Poziomy:").toItemStack(), UpgradeItemEffect.FIREWORK_LOCK, new MapBuilder<Integer, UpgradeItemLevel>().put(1, new UpgradeItemLevel("I", 2.0, 100, "&8\u2715 {status_bright}I &8- {status_bright}Uwi\u0119zienie na {status_dark}2 sekundy")).put(2, new UpgradeItemLevel("II", 3.0, 200, "&8\u2715 {status_bright}II &8- {status_bright}Uwi\u0119zienie na {status_dark}3 sekundy")).put(3, new UpgradeItemLevel("III", 4.0, 300, "&8\u2715 {status_bright}III &8- {status_bright}Uwi\u0119zienie na {status_dark}4 sekundy")).put(4, new UpgradeItemLevel("IV", 5.0, 400, "&8\u2715 {status_bright}IV &8- {status_bright}Uwi\u0119zienie na {status_dark}5 sekundy")).build())).add(new UpgradeItem(ItemBuilder.of(XMaterial.NETHERITE_AXE.parseItem()).addFlags(ItemFlag.HIDE_ATTRIBUTES).setName("&c&lPerk Mocy").setLore("&8\u2715 &7Aktualny poziom: &c{level}", " ", "&8\u2715 &6Poziomy:").toItemStack(), UpgradeItemEffect.STRENGTH, new MapBuilder<Integer, UpgradeItemLevel>().put(1, new UpgradeItemLevel("I", 2.0, 100, "&8\u2715 {status_bright}I &8- {status_dark}2% {status_bright}szans na {status_dark}extra uderzenie")).put(2, new UpgradeItemLevel("II", 4.0, 200, "&8\u2715 {status_bright}II &8- {status_dark}4% {status_bright}szans na {status_dark}extra uderzenie")).put(3, new UpgradeItemLevel("III", 6.0, 300, "&8\u2715 {status_bright}III &8- {status_dark}6% {status_bright}szans na {status_dark}extra uderzenie")).put(4, new UpgradeItemLevel("IV", 8.0, 400, "&8\u2715 {status_bright}IV &8- {status_dark}8% {status_bright}szans na {status_dark}extra uderzenie")).build())).build();
    @Comments(value={@Comment, @Comment(value={"Jaka jest szansa na zablokowanie uzywania fajerwerek graczowi?"})})
    @CustomKey(value="firework-lock-chance")
    public int fireworkLockChance = 5;
}

