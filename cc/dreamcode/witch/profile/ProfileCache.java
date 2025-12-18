/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.bukkit.entity.HumanEntity
 */
package cc.dreamcode.witch.profile;

import cc.dreamcode.witch.libs.eu.okaeri.injector.annotation.Inject;
import cc.dreamcode.witch.libs.eu.okaeri.tasker.core.Tasker;
import cc.dreamcode.witch.profile.Profile;
import cc.dreamcode.witch.profile.ProfileRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.NonNull;
import org.bukkit.entity.HumanEntity;

public class ProfileCache {
    private final ProfileRepository profileRepository;
    private final Tasker tasker;
    private final Map<UUID, Profile> profileCache = new HashMap<UUID, Profile>();
    private final List<UUID> profileToSave = new ArrayList<UUID>();

    public Optional<Profile> getCachedProfile(@NonNull UUID uuid) {
        if (uuid == null) {
            throw new NullPointerException("uuid is marked non-null but is null");
        }
        return Optional.ofNullable(this.profileCache.get(uuid));
    }

    public void createCachedProfile(@NonNull HumanEntity humanEntity) {
        if (humanEntity == null) {
            throw new NullPointerException("humanEntity is marked non-null but is null");
        }
        if (this.profileCache.containsKey(humanEntity.getUniqueId())) {
            return;
        }
        this.tasker.newSharedChain("dbops:" + humanEntity.getUniqueId()).supplyAsync(() -> this.profileRepository.findOrCreate(humanEntity.getUniqueId(), humanEntity.getName())).acceptSync(profile -> this.profileCache.put(humanEntity.getUniqueId(), (Profile)profile)).execute();
    }

    public void removeCachedProfile(@NonNull UUID uuid) {
        if (uuid == null) {
            throw new NullPointerException("uuid is marked non-null but is null");
        }
        if (!this.profileCache.containsKey(uuid)) {
            return;
        }
        this.profileCache.remove(uuid);
    }

    public List<Profile> getProfilesToSave() {
        return this.profileToSave.stream().map(uuid -> this.getCachedProfile((UUID)uuid).orElse(null)).filter(Objects::nonNull).collect(Collectors.toList());
    }

    public void markProfileToSave(@NonNull Profile profile) {
        if (profile == null) {
            throw new NullPointerException("profile is marked non-null but is null");
        }
        if (this.profileToSave.contains(profile.getUniqueId())) {
            return;
        }
        this.profileToSave.add(profile.getUniqueId());
    }

    public void clearProfilesToSave() {
        this.profileToSave.clear();
    }

    @Inject
    @Generated
    public ProfileCache(ProfileRepository profileRepository, Tasker tasker) {
        this.profileRepository = profileRepository;
        this.tasker = tasker;
    }
}

