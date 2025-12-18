/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit;

import cc.dreamcode.witch.libs.cc.dreamcode.notice.Notice;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.NoticeType;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit.BukkitNoticeProvider;
import cc.dreamcode.witch.libs.cc.dreamcode.notice.bukkit.BukkitSender;
import cc.dreamcode.witch.libs.cc.dreamcode.utilities.bukkit.adventure.ColorProcessor;
import cc.dreamcode.witch.libs.net.kyori.adventure.audience.Audience;
import cc.dreamcode.witch.libs.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.Component;
import cc.dreamcode.witch.libs.net.kyori.adventure.title.Title;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BukkitNotice
extends Notice<BukkitNotice>
implements BukkitSender {
    private final List<Function<Component, Component>> componentBuilder = new ArrayList<Function<Component, Component>>();

    public BukkitNotice(@NonNull NoticeType noticeType, @NonNull String ... noticeText) {
        super(noticeType, noticeText);
        if (noticeType == null) {
            throw new NullPointerException("noticeType is marked non-null but is null");
        }
        if (noticeText == null) {
            throw new NullPointerException("noticeText is marked non-null but is null");
        }
    }

    public static BukkitNotice of(@NonNull NoticeType noticeType, @NonNull String ... noticeText) {
        if (noticeType == null) {
            throw new NullPointerException("noticeType is marked non-null but is null");
        }
        if (noticeText == null) {
            throw new NullPointerException("noticeText is marked non-null but is null");
        }
        return new BukkitNotice(noticeType, noticeText);
    }

    public static BukkitNotice chat(@NonNull String ... noticeText) {
        if (noticeText == null) {
            throw new NullPointerException("noticeText is marked non-null but is null");
        }
        return new BukkitNotice(NoticeType.CHAT, noticeText);
    }

    public static BukkitNotice actionBar(@NonNull String ... noticeText) {
        if (noticeText == null) {
            throw new NullPointerException("noticeText is marked non-null but is null");
        }
        return new BukkitNotice(NoticeType.ACTION_BAR, noticeText);
    }

    public static BukkitNotice title(@NonNull String ... noticeText) {
        if (noticeText == null) {
            throw new NullPointerException("noticeText is marked non-null but is null");
        }
        return new BukkitNotice(NoticeType.TITLE, noticeText);
    }

    public static BukkitNotice subtitle(@NonNull String ... noticeText) {
        if (noticeText == null) {
            throw new NullPointerException("noticeText is marked non-null but is null");
        }
        return new BukkitNotice(NoticeType.SUBTITLE, noticeText);
    }

    public static BukkitNotice titleSubtitle(@NonNull String ... noticeText) {
        if (noticeText == null) {
            throw new NullPointerException("noticeText is marked non-null but is null");
        }
        return new BukkitNotice(NoticeType.TITLE_SUBTITLE, noticeText);
    }

    public BukkitNotice apply(@NonNull Function<Component, Component> function) {
        if (function == null) {
            throw new NullPointerException("function is marked non-null but is null");
        }
        this.componentBuilder.add(function);
        return this;
    }

    @Override
    public void send(@NonNull CommandSender target) {
        if (target == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        this.wrapAndSend(target);
        this.clearRender();
    }

    @Override
    public void send(@NonNull CommandSender target, @NonNull Map<String, Object> mapReplacer) {
        if (target == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        this.wrapAndSend(target);
        this.clearRender();
    }

    @Override
    public void send(@NonNull CommandSender target, @NonNull Map<String, Object> mapReplacer, boolean colorizePlaceholders) {
        if (target == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        this.wrapAndSend(target, colorizePlaceholders);
        this.clearRender();
    }

    @Override
    public void send(@NonNull Collection<CommandSender> targets) {
        if (targets == null) {
            throw new NullPointerException("targets is marked non-null but is null");
        }
        targets.forEach(this::wrapAndSend);
        this.clearRender();
    }

    @Override
    public void send(@NonNull Collection<CommandSender> targets, @NonNull Map<String, Object> mapReplacer) {
        if (targets == null) {
            throw new NullPointerException("targets is marked non-null but is null");
        }
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        targets.forEach(this::wrapAndSend);
        this.clearRender();
    }

    @Override
    public void send(@NonNull Collection<CommandSender> targets, @NonNull Map<String, Object> mapReplacer, boolean colorizePlaceholders) {
        if (targets == null) {
            throw new NullPointerException("targets is marked non-null but is null");
        }
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        targets.forEach(target -> this.wrapAndSend((CommandSender)target, colorizePlaceholders));
        this.clearRender();
    }

    @Override
    public void sendAll() {
        Bukkit.getOnlinePlayers().forEach(this::wrapAndSend);
        this.clearRender();
    }

    @Override
    public void sendAll(@NonNull Map<String, Object> mapReplacer) {
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        Bukkit.getOnlinePlayers().forEach(this::wrapAndSend);
        this.clearRender();
    }

    @Override
    public void sendAll(@NonNull Map<String, Object> mapReplacer, boolean colorizePlaceholders) {
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        Bukkit.getOnlinePlayers().forEach(target -> this.wrapAndSend((CommandSender)target, colorizePlaceholders));
        this.clearRender();
    }

    @Override
    public void sendBroadcast() {
        Bukkit.getOnlinePlayers().forEach(this::wrapAndSend);
        this.wrapAndSend((CommandSender)Bukkit.getConsoleSender());
        this.clearRender();
    }

    @Override
    public void sendBroadcast(@NonNull Map<String, Object> mapReplacer) {
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        Bukkit.getOnlinePlayers().forEach(this::wrapAndSend);
        this.wrapAndSend((CommandSender)Bukkit.getConsoleSender());
        this.clearRender();
    }

    @Override
    public void sendBroadcast(@NonNull Map<String, Object> mapReplacer, boolean colorizePlaceholders) {
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        Bukkit.getOnlinePlayers().forEach(target -> this.wrapAndSend((CommandSender)target, colorizePlaceholders));
        this.wrapAndSend((CommandSender)Bukkit.getConsoleSender(), colorizePlaceholders);
        this.clearRender();
    }

    @Override
    public void sendPermitted(@NonNull String permission) {
        if (permission == null) {
            throw new NullPointerException("permission is marked non-null but is null");
        }
        Bukkit.getOnlinePlayers().stream().filter(target -> target.hasPermission(permission)).forEach(this::wrapAndSend);
        this.clearRender();
    }

    @Override
    public void sendPermitted(@NonNull String permission, @NonNull Map<String, Object> mapReplacer) {
        if (permission == null) {
            throw new NullPointerException("permission is marked non-null but is null");
        }
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        Bukkit.getOnlinePlayers().stream().filter(target -> target.hasPermission(permission)).forEach(this::wrapAndSend);
        this.clearRender();
    }

    @Override
    public void sendPermitted(@NonNull String permission, @NonNull Map<String, Object> mapReplacer, boolean colorizePlaceholders) {
        if (permission == null) {
            throw new NullPointerException("permission is marked non-null but is null");
        }
        if (mapReplacer == null) {
            throw new NullPointerException("mapReplacer is marked non-null but is null");
        }
        this.with(mapReplacer);
        Bukkit.getOnlinePlayers().stream().filter(target -> target.hasPermission(permission)).forEach(target -> this.wrapAndSend((CommandSender)target, colorizePlaceholders));
        this.clearRender();
    }

    private void wrapAndSend(@NonNull CommandSender target) {
        if (target == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        this.wrapAndSend(target, true);
    }

    private void wrapAndSend(@NonNull CommandSender target, boolean colorizePlaceholders) {
        if (target == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        BukkitAudiences bukkitAudiences = BukkitNoticeProvider.getInstance().getBukkitAudiences();
        this.sendFormatted(target, bukkitAudiences.sender(target), colorizePlaceholders);
    }

    private void sendFormatted(@NonNull CommandSender sender, @NonNull Audience target, boolean colorizePlaceholders) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (target == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        if (!(sender instanceof Player)) {
            Arrays.stream(this.getNoticeText().split(Notice.lineSeparator())).forEach(text -> {
                Component component = this.placeholdersExists() ? ColorProcessor.component(text, this.getPlaceholders(), colorizePlaceholders) : ColorProcessor.component(text);
                for (Function<Component, Component> componentConsumer : this.componentBuilder) {
                    component = componentConsumer.apply(component);
                }
                target.sendMessage(component);
            });
            return;
        }
        NoticeType noticeType = this.getNoticeType();
        switch (noticeType) {
            case DO_NOT_SEND: {
                break;
            }
            case CHAT: {
                Arrays.stream(this.getNoticeText().split(Notice.lineSeparator())).forEach(text -> {
                    Component component = this.placeholdersExists() ? ColorProcessor.component(text, this.getPlaceholders(), colorizePlaceholders) : ColorProcessor.component(text);
                    for (Function<Component, Component> componentConsumer : this.componentBuilder) {
                        component = componentConsumer.apply(component);
                    }
                    target.sendMessage(component);
                });
                break;
            }
            case ACTION_BAR: {
                String text2 = this.getNoticeText().replace(Notice.lineSeparator(), "");
                Component component = this.placeholdersExists() ? ColorProcessor.component(text2, this.getPlaceholders(), colorizePlaceholders) : ColorProcessor.component(text2);
                for (Function<Component, Component> componentConsumer : this.componentBuilder) {
                    component = componentConsumer.apply(component);
                }
                target.sendActionBar(component);
                break;
            }
            case TITLE: {
                String text3 = this.getNoticeText().replace(Notice.lineSeparator(), "");
                Component component = this.placeholdersExists() ? ColorProcessor.component(text3, this.getPlaceholders(), colorizePlaceholders) : ColorProcessor.component(text3);
                for (Function<Component, Component> componentConsumer : this.componentBuilder) {
                    component = componentConsumer.apply(component);
                }
                Title titleBuilder = Title.title(component, ColorProcessor.component(""), Title.Times.times(Duration.ofMillis((long)this.getTitleFadeIn() * 50L), Duration.ofMillis((long)this.getTitleStay() * 50L), Duration.ofMillis((long)this.getTitleFadeOut() * 50L)));
                target.showTitle(titleBuilder);
                break;
            }
            case SUBTITLE: {
                String text4 = this.getNoticeText().replace(Notice.lineSeparator(), "");
                Component component = this.placeholdersExists() ? ColorProcessor.component(text4, this.getPlaceholders(), colorizePlaceholders) : ColorProcessor.component(text4);
                for (Function<Component, Component> componentConsumer : this.componentBuilder) {
                    component = componentConsumer.apply(component);
                }
                Title titleBuilder = Title.title(ColorProcessor.component(""), component, Title.Times.times(Duration.ofMillis((long)this.getTitleFadeIn() * 50L), Duration.ofMillis((long)this.getTitleStay() * 50L), Duration.ofMillis((long)this.getTitleFadeOut() * 50L)));
                target.showTitle(titleBuilder);
                break;
            }
            case TITLE_SUBTITLE: {
                Component subTitle;
                Component title;
                String[] split = this.getNoticeText().split(Notice.lineSeparator());
                if (split.length == 0) {
                    throw new RuntimeException("Notice with TITLE_SUBTITLE need line-separator (" + Notice.lineSeparator() + ") to separate two messages.");
                }
                if (this.placeholdersExists()) {
                    title = ColorProcessor.component(split[0], this.getPlaceholders(), colorizePlaceholders);
                    subTitle = ColorProcessor.component(split[1], this.getPlaceholders(), colorizePlaceholders);
                } else {
                    title = ColorProcessor.component(split[0]);
                    subTitle = ColorProcessor.component(split[1]);
                }
                for (Function<Component, Component> componentConsumer : this.componentBuilder) {
                    title = componentConsumer.apply(title);
                    subTitle = componentConsumer.apply(subTitle);
                }
                Title titleBuilder = Title.title(title, subTitle, Title.Times.times(Duration.ofMillis((long)this.getTitleFadeIn() * 50L), Duration.ofMillis((long)this.getTitleStay() * 50L), Duration.ofMillis((long)this.getTitleFadeOut() * 50L)));
                target.showTitle(titleBuilder);
                break;
            }
            default: {
                this.clearRender();
                throw new RuntimeException("Cannot resolve notice-type. (" + (Object)((Object)this.getNoticeType()) + ")");
            }
        }
    }

    @Generated
    public List<Function<Component, Component>> getComponentBuilder() {
        return this.componentBuilder;
    }
}

