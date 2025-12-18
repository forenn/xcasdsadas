/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package cc.dreamcode.witch.libs.cc.dreamcode.platform;

import lombok.Generated;

public class DreamVersion {
    private final String name;
    private final String version;
    private final String author;

    @Generated
    private DreamVersion(String name, String version, String author) {
        this.name = name;
        this.version = version;
        this.author = author;
    }

    @Generated
    public static DreamVersion create(String name, String version, String author) {
        return new DreamVersion(name, version, author);
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getVersion() {
        return this.version;
    }

    @Generated
    public String getAuthor() {
        return this.author;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DreamVersion)) {
            return false;
        }
        DreamVersion other = (DreamVersion)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$version = this.getVersion();
        String other$version = other.getVersion();
        if (this$version == null ? other$version != null : !this$version.equals(other$version)) {
            return false;
        }
        String this$author = this.getAuthor();
        String other$author = other.getAuthor();
        return !(this$author == null ? other$author != null : !this$author.equals(other$author));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof DreamVersion;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $version = this.getVersion();
        result = result * 59 + ($version == null ? 43 : $version.hashCode());
        String $author = this.getAuthor();
        result = result * 59 + ($author == null ? 43 : $author.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "DreamVersion(name=" + this.getName() + ", version=" + this.getVersion() + ", author=" + this.getAuthor() + ")";
    }
}

