/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.ServerAddress;
import cc.dreamcode.witch.libs.com.mongodb.TagSet;
import cc.dreamcode.witch.libs.com.mongodb.connection.ClusterDescription;
import cc.dreamcode.witch.libs.com.mongodb.connection.ServerDescription;
import cc.dreamcode.witch.libs.com.mongodb.lang.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public final class ClusterDescriptionHelper {
    public static Set<ServerDescription> getAll(ClusterDescription clusterDescription) {
        TreeSet<ServerDescription> serverDescriptionSet = new TreeSet<ServerDescription>(Comparator.comparing(o -> o.getAddress().getHost()).thenComparingInt(o -> o.getAddress().getPort()));
        serverDescriptionSet.addAll(clusterDescription.getServerDescriptions());
        return Collections.unmodifiableSet(serverDescriptionSet);
    }

    @Nullable
    public static ServerDescription getByServerAddress(ClusterDescription clusterDescription, ServerAddress serverAddress) {
        for (ServerDescription cur : clusterDescription.getServerDescriptions()) {
            if (!cur.isOk() || !cur.getAddress().equals(serverAddress)) continue;
            return cur;
        }
        return null;
    }

    public static List<ServerDescription> getPrimaries(ClusterDescription clusterDescription) {
        return ClusterDescriptionHelper.getServersByPredicate(clusterDescription, ServerDescription::isPrimary);
    }

    public static List<ServerDescription> getSecondaries(ClusterDescription clusterDescription) {
        return ClusterDescriptionHelper.getServersByPredicate(clusterDescription, ServerDescription::isSecondary);
    }

    public static List<ServerDescription> getSecondaries(ClusterDescription clusterDescription, TagSet tagSet) {
        return ClusterDescriptionHelper.getServersByPredicate(clusterDescription, serverDescription -> serverDescription.isSecondary() && serverDescription.hasTags(tagSet));
    }

    public static List<ServerDescription> getAny(ClusterDescription clusterDescription) {
        return ClusterDescriptionHelper.getServersByPredicate(clusterDescription, ServerDescription::isOk);
    }

    public static List<ServerDescription> getAnyPrimaryOrSecondary(ClusterDescription clusterDescription) {
        return ClusterDescriptionHelper.getServersByPredicate(clusterDescription, serverDescription -> serverDescription.isPrimary() || serverDescription.isSecondary());
    }

    public static List<ServerDescription> getAnyPrimaryOrSecondary(ClusterDescription clusterDescription, TagSet tagSet) {
        return ClusterDescriptionHelper.getServersByPredicate(clusterDescription, serverDescription -> (serverDescription.isPrimary() || serverDescription.isSecondary()) && serverDescription.hasTags(tagSet));
    }

    public static List<ServerDescription> getServersByPredicate(ClusterDescription clusterDescription, Predicate predicate) {
        ArrayList<ServerDescription> membersByTag = new ArrayList<ServerDescription>();
        for (ServerDescription cur : clusterDescription.getServerDescriptions()) {
            if (!predicate.apply(cur)) continue;
            membersByTag.add(cur);
        }
        return membersByTag;
    }

    private ClusterDescriptionHelper() {
    }

    public static interface Predicate {
        public boolean apply(ServerDescription var1);
    }
}

