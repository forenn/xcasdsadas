/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.gson;

import cc.dreamcode.witch.libs.com.google.gson.Gson;
import cc.dreamcode.witch.libs.com.google.gson.GsonBuilder;
import cc.dreamcode.witch.libs.com.google.gson.JsonElement;
import cc.dreamcode.witch.libs.net.kyori.adventure.builder.AbstractBuilder;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.Component;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.json.JSONOptions;
import cc.dreamcode.witch.libs.net.kyori.adventure.util.Buildable;
import cc.dreamcode.witch.libs.net.kyori.adventure.util.PlatformAPI;
import cc.dreamcode.witch.libs.net.kyori.option.OptionState;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface GsonComponentSerializer
extends JSONComponentSerializer,
Buildable<GsonComponentSerializer, Builder> {
    @NotNull
    public static GsonComponentSerializer gson() {
        return GsonComponentSerializerImpl.Instances.INSTANCE;
    }

    @NotNull
    public static GsonComponentSerializer colorDownsamplingGson() {
        return GsonComponentSerializerImpl.Instances.LEGACY_INSTANCE;
    }

    public static Builder builder() {
        return new GsonComponentSerializerImpl.BuilderImpl();
    }

    @NotNull
    public Gson serializer();

    @NotNull
    public UnaryOperator<GsonBuilder> populator();

    @NotNull
    public Component deserializeFromTree(@NotNull JsonElement var1);

    @NotNull
    public JsonElement serializeToTree(@NotNull Component var1);

    @PlatformAPI
    @ApiStatus.Internal
    public static interface Provider {
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        public GsonComponentSerializer gson();

        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        public GsonComponentSerializer gsonLegacy();

        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        public Consumer<Builder> builder();
    }

    public static interface Builder
    extends AbstractBuilder<GsonComponentSerializer>,
    Buildable.Builder<GsonComponentSerializer>,
    JSONComponentSerializer.Builder {
        @Override
        @NotNull
        public Builder options(@NotNull OptionState var1);

        @Override
        @NotNull
        public Builder editOptions(@NotNull Consumer<OptionState.Builder> var1);

        @Override
        @NotNull
        default public Builder downsampleColors() {
            return this.editOptions(features -> features.value(JSONOptions.EMIT_RGB, false));
        }

        @Deprecated
        @NotNull
        default public Builder legacyHoverEventSerializer(@Nullable LegacyHoverEventSerializer serializer) {
            return this.legacyHoverEventSerializer((cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer)serializer);
        }

        @Override
        @NotNull
        public Builder legacyHoverEventSerializer(@Nullable cc.dreamcode.witch.libs.net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer var1);

        @Override
        @Deprecated
        @NotNull
        default public Builder emitLegacyHoverEvent() {
            return this.editOptions(b -> b.value(JSONOptions.EMIT_HOVER_EVENT_TYPE, JSONOptions.HoverEventValueMode.BOTH));
        }

        @Override
        @NotNull
        public GsonComponentSerializer build();
    }
}

