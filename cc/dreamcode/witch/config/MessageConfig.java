/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.config;

import cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit.BukkitNotice;
import cc.dreamcode.witch.libs.cc.dreamcode.platform.bukkit.component.configuration.Configuration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.OkaeriConfig;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.CustomKey;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Header;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Headers;

@Configuration(child="message.yml")
@Headers(value={@Header(value={"## Dream-Witch (Message-Config) ##"}), @Header(value={"Dostepne type: (DO_NOT_SEND, CHAT, ACTION_BAR, SUBTITLE, TITLE, TITLE_SUBTITLE)"})})
public class MessageConfig
extends OkaeriConfig {
    @CustomKey(value="command-usage")
    public BukkitNotice usage = BukkitNotice.chat("&7Przyklady uzycia komendy: &c{label}");
    @CustomKey(value="command-usage-help")
    public BukkitNotice usagePath = BukkitNotice.chat("&f{usage} &8- &7{description}");
    @CustomKey(value="command-usage-not-found")
    public BukkitNotice usageNotFound = BukkitNotice.chat("&cNie znaleziono pasujacych do kryteriow komendy.");
    @CustomKey(value="command-path-not-found")
    public BukkitNotice pathNotFound = BukkitNotice.chat("&cTa komenda jest pusta lub nie posiadasz dostepu do niej.");
    @CustomKey(value="command-no-permission")
    public BukkitNotice noPermission = BukkitNotice.chat("&cNie posiadasz uprawnien.");
    @CustomKey(value="command-not-player")
    public BukkitNotice notPlayer = BukkitNotice.chat("&cTa komende mozna tylko wykonac z poziomu gracza.");
    @CustomKey(value="command-not-console")
    public BukkitNotice notConsole = BukkitNotice.chat("&cTa komende mozna tylko wykonac z poziomu konsoli.");
    @CustomKey(value="command-invalid-format")
    public BukkitNotice invalidFormat = BukkitNotice.chat("&cPodano nieprawidlowy format argumentu komendy. ({input})");
    @CustomKey(value="player-not-found")
    public BukkitNotice playerNotFound = BukkitNotice.chat("&cPodanego gracza nie znaleziono.");
    @CustomKey(value="world-not-found")
    public BukkitNotice worldNotFound = BukkitNotice.chat("&cPodanego swiata nie znaleziono.");
    @CustomKey(value="config-reloaded")
    public BukkitNotice reloaded = BukkitNotice.chat("&aPrzeladowano! &7({time})");
    @CustomKey(value="config-reload-error")
    public BukkitNotice reloadError = BukkitNotice.chat("&cZnaleziono problem w konfiguracji: &6{error}");
    @CustomKey(value="cannot-afford-title")
    public BukkitNotice cannotAffordTitle = BukkitNotice.title("&cNie stac cie!");
    @CustomKey(value="cannot-afford-chat")
    public BukkitNotice cannotAffordChat = BukkitNotice.chat("&cPosiadasz zbyt malo &6pieniedzy &club &5smoczych odlamkow &caby zakupic ten przedmiot!");
    @CustomKey(value="player-shard-item-add-all")
    public BukkitNotice playerShardItemAddAll = BukkitNotice.chat("&aNadano &7wszystkim graczom &5{shard-amount} {odlamek,odlamki,odlamkow#shard-amount}");
    @CustomKey(value="player-shard-item-add")
    public BukkitNotice playerShardItemAdd = BukkitNotice.chat("&aDodano &7graczowi {nick} &5{shard-amount} {odlamek,odlamki,odlamkow#shard-amount}");
    @CustomKey(value="player-shard-item-recive")
    public BukkitNotice playerShardItemRecive = BukkitNotice.chat("&aNadano &7nowy przedmiot: &5{shard-amount} {odlamek,odlamki,odlamkow#shard-amount}");
    @CustomKey(value="potion-not-exists")
    public BukkitNotice potionNotExists = BukkitNotice.chat("&cUzyta mikstura posiada zapisane w sobie id, lecz nie istnieje w configu!");
    @CustomKey(value="active-potion-chat")
    public BukkitNotice activeChat = BukkitNotice.chat("&cPosiadasz ju\u017c aktywny eliksir o ni\u017cszej warto\u015bci od tej, kt\u00f3r\u0105 chcesz wypi\u0107! Je\u015bli chcesz usun\u0105\u0107 j\u0105 i aktywowa\u0107 now\u0105 wci\u015bnij &fprawy &ctrzymaj\u0105c klawisz &fSHIFT");
    @CustomKey(value="active-potion-title")
    public BukkitNotice activeTitle = BukkitNotice.title("&cZobacz chat!");
    @CustomKey(value="active-potion-lower")
    public BukkitNotice activeLower = BukkitNotice.chat("&cPosiadasz juz aktywny eliksir o wyzszej wartosci od tej, ktora chcesz wypic!");
    @CustomKey(value="potion-activated")
    public BukkitNotice potionActivated = BukkitNotice.title("&aAktywowano eliksir");
    @CustomKey(value="purchase")
    public BukkitNotice purchase = BukkitNotice.chat("&aZakupiono &f[{item}&f]");
    @CustomKey(value="already-bought-title")
    public BukkitNotice alreadyBoughtTitle = BukkitNotice.title("&cDzisiaj ju\u017c wykupi\u0142e\u015b ca\u0142y asortyment!");
    @CustomKey(value="already-bought-chat")
    public BukkitNotice alreadyBoughtChat = BukkitNotice.chat("&cDzisiaj ju\u017c wykupi\u0142e\u015b ca\u0142y asortyment!");
    @CustomKey(value="upgrade-max-level")
    public BukkitNotice upgradeMaxLevel = BukkitNotice.chat("&cPosiadasz maksymalne ulepszenie tego poziomu!");
    @CustomKey(value="upgrade-purchase")
    public BukkitNotice upgradePurchaes = BukkitNotice.chat("&aZakupiono ulepszenie na poziom {level}!");
    @CustomKey(value="effect-block-firework")
    public BukkitNotice effectBlockFirework = BukkitNotice.chat("&cW trakcie walki otrzymales efekt przez ktory nie mozesz uzywac fajerwerek!");
    @CustomKey(value="player-holding-air")
    public BukkitNotice holdingAir = BukkitNotice.chat("&cMusisz trzymac przedmiot w rece!");
    @CustomKey(value="shard-item-set")
    public BukkitNotice shardSet = BukkitNotice.chat("&aUstawiono przedmiot smoczego odlamka!");
    @CustomKey(value="potion-inventory-add")
    public BukkitNotice inventoryAdd = BukkitNotice.chat("&aDodano przedmiot graczowi.");
    @CustomKey(value="invalid-potion")
    public BukkitNotice invalidPotion = BukkitNotice.chat("&cMikstura o takim id nie istnieje.");
    @CustomKey(value="extra-hit-target")
    public BukkitNotice extraHitTarget = BukkitNotice.chat("&cZostales podwojnie uderzony!");
    @CustomKey(value="extra-hit-attacker")
    public BukkitNotice extraHitAttacker = BukkitNotice.chat("&aZadales podwojne uderzenie!");
    @CustomKey(value="attack-block-target")
    public BukkitNotice attackBlockTarget = BukkitNotice.chat("&aUda\u0142o Ci si\u0119 zablokowa\u0107 atak!");
    @CustomKey(value="attack-block-attacker")
    public BukkitNotice attackBlockAttacker = BukkitNotice.chat("&cPrzeciwnik zablokowa\u0142 Tw\u00f3j atak!");
    @CustomKey(value="heal-perk")
    public BukkitNotice healPerk = BukkitNotice.chat("&aZostales uleczony!");
}

