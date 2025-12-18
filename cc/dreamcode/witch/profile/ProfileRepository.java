/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.profile;

import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.DocumentRepository;
import cc.dreamcode.witch.libs.eu.okaeri.persistence.repository.annotation.DocumentCollection;
import cc.dreamcode.witch.profile.Profile;
import java.util.UUID;
import lombok.NonNull;

@DocumentCollection(path="profiles", keyLength=36)
public interface ProfileRepository
extends DocumentRepository<UUID, Profile> {
    default public Profile findOrCreate(@NonNull UUID uuid, String profileName) {
        if (uuid == null) {
            throw new NullPointerException("uuid is marked non-null but is null");
        }
        Profile profile = (Profile)this.findOrCreateByPath(uuid);
        if (profile != null) {
            profile.setName(profileName);
        }
        return profile;
    }
}

