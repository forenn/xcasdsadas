/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence;

import cc.dreamcode.witch.libs.cc.dreamcode.platform.persistence.StorageType;
import cc.dreamcode.witch.libs.eu.okaeri.configs.OkaeriConfig;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Comment;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.Comments;
import cc.dreamcode.witch.libs.eu.okaeri.configs.annotation.CustomKey;
import lombok.Generated;
import lombok.NonNull;

public class StorageConfig
extends OkaeriConfig {
    @Comment(value={"W jakiej formie maja byc zapisywane dane o graczu?", "Dostepne zapisy: (FLAT, MYSQL, MONGO, H2)"})
    @CustomKey(value="storage-type")
    public StorageType storageType = StorageType.FLAT;
    @Comment(value={"Jaki prefix ustawic dla danych?", "Dla FLAT prefix nie jest uzywany."})
    @CustomKey(value="prefix")
    public String prefix = "dreamtemplate";
    @Comments(value={@Comment(value={"FLAT   : nie jest wymagane podawanie dodatkowych informacji"}), @Comment(value={"MONGO  : mongodb://{host}:{port}/?maxPoolSize=20&w=majority"}), @Comment(value={"MYSQL  : jdbc:mysql://{host}:{port}/{database}?user={username}&password={password}"}), @Comment(value={"H2     : jdbc:h2:file:./plugins/{data_folder}/storage;mode=mysql"}), @Comment(value={"uri"})})
    public String uri = "";

    public StorageConfig(@NonNull String prefix) {
        if (prefix == null) {
            throw new NullPointerException("prefix is marked non-null but is null");
        }
        this.prefix = prefix;
    }

    @Generated
    public StorageConfig() {
    }

    @Generated
    public StorageConfig(StorageType storageType, String prefix, String uri) {
        this.storageType = storageType;
        this.prefix = prefix;
        this.uri = uri;
    }
}

