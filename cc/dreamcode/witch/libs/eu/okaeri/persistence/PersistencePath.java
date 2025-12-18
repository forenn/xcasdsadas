/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.persistence;

import java.io.File;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.NonNull;

public class PersistencePath {
    public static final String SEPARATOR = ":";
    private String value;

    public static PersistencePath of(@NonNull File file) {
        if (file == null) {
            throw new NullPointerException("file is marked non-null but is null");
        }
        return new PersistencePath(file.getPath().replace(File.separator, SEPARATOR));
    }

    public static PersistencePath of(@NonNull UUID uuid) {
        if (uuid == null) {
            throw new NullPointerException("uuid is marked non-null but is null");
        }
        return new PersistencePath(String.valueOf(uuid));
    }

    public static PersistencePath of(@NonNull String path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return new PersistencePath(path);
    }

    public static PersistencePath parse(@NonNull String source, @NonNull String separator) {
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        if (separator == null) {
            throw new NullPointerException("separator is marked non-null but is null");
        }
        return new PersistencePath(source.replace(separator, SEPARATOR));
    }

    public PersistencePath sub(@NonNull UUID sub) {
        if (sub == null) {
            throw new NullPointerException("sub is marked non-null but is null");
        }
        return this.sub(String.valueOf(sub));
    }

    public PersistencePath sub(@NonNull PersistencePath sub) {
        if (sub == null) {
            throw new NullPointerException("sub is marked non-null but is null");
        }
        if (this.value.isEmpty()) {
            return PersistencePath.of(sub.getValue());
        }
        return this.sub(sub.getValue());
    }

    public PersistencePath sub(@NonNull String sub) {
        if (sub == null) {
            throw new NullPointerException("sub is marked non-null but is null");
        }
        boolean startsWithSeparator = sub.startsWith(SEPARATOR);
        if (this.value.isEmpty()) {
            return PersistencePath.of(startsWithSeparator ? sub.substring(1) : sub);
        }
        String separator = startsWithSeparator ? "" : SEPARATOR;
        return this.append(separator + sub);
    }

    public PersistencePath append(@NonNull String element) {
        if (element == null) {
            throw new NullPointerException("element is marked non-null but is null");
        }
        return PersistencePath.of(this.value + element);
    }

    public PersistencePath removeStart(@NonNull String part) {
        if (part == null) {
            throw new NullPointerException("part is marked non-null but is null");
        }
        return this.value.startsWith(part) ? PersistencePath.of(this.value.substring(part.length())) : this;
    }

    public PersistencePath removeStart(@NonNull PersistencePath path) {
        if (path == null) {
            throw new NullPointerException("path is marked non-null but is null");
        }
        return this.removeStart(path.getValue());
    }

    public PersistencePath group() {
        String[] parts = this.value.split(SEPARATOR);
        return PersistencePath.of(String.join((CharSequence)SEPARATOR, Arrays.copyOfRange(parts, 0, parts.length - 1)));
    }

    public File toFile() {
        return new File(this.toSafeFilePath());
    }

    public Path toPath() {
        return this.toFile().toPath();
    }

    public String toSqlIdentifier() {
        String identifier = this.value.replace(SEPARATOR, "_");
        if (!identifier.matches("^[a-zA-Z_][a-zA-Z0-9_]*$")) {
            throw new IllegalArgumentException("identifier '" + identifier + "' cannot be used as sql identifier");
        }
        return identifier;
    }

    public String toSqlJsonPath() {
        String identifier = "$." + this.value.replace(SEPARATOR, ".");
        if (identifier.contains("'") || identifier.contains("/") || identifier.contains("#") || identifier.contains("--")) {
            throw new IllegalArgumentException("identifier '" + identifier + "' cannot be used as sql json path");
        }
        return identifier;
    }

    public String toMongoPath() {
        return this.value.replace(SEPARATOR, ".");
    }

    public List<String> toParts() {
        return Arrays.asList(this.value.split(SEPARATOR));
    }

    public String toSafeFilePath() {
        if (this.value.length() >= 3 && "::".equals(this.value.substring(1, 3)) && System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("windows")) {
            String suffix = this.toSafeFilePath(this.value.substring(3).split(SEPARATOR));
            return this.value.charAt(0) + SEPARATOR + File.separator + suffix;
        }
        return this.toSafeFilePath(this.value.split(SEPARATOR));
    }

    private String toSafeFilePath(String[] parts) {
        return Arrays.stream(parts).map(part -> part.replace("^\\.+", "").replaceAll("[\\\\/:*?\"<>|]", "")).collect(Collectors.joining(File.separator));
    }

    public String toSafeFileName() {
        return this.toSafeFilePath().replace(File.separator, "_");
    }

    public UUID toUUID() {
        return UUID.fromString(this.value);
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        return "PersistencePath(value=" + this.getValue() + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PersistencePath)) {
            return false;
        }
        PersistencePath other = (PersistencePath)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$value = this.getValue();
        String other$value = other.getValue();
        return !(this$value == null ? other$value != null : !this$value.equals(other$value));
    }

    protected boolean canEqual(Object other) {
        return other instanceof PersistencePath;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $value = this.getValue();
        result = result * 59 + ($value == null ? 43 : $value.hashCode());
        return result;
    }

    protected PersistencePath() {
    }

    protected PersistencePath(String value) {
        this.value = value;
    }
}

