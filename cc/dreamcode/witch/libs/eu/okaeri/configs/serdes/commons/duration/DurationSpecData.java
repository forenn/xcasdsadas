/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration;

import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesContextAttachment;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.commons.duration.DurationFormat;
import java.time.temporal.TemporalUnit;

public final class DurationSpecData
implements SerdesContextAttachment {
    private final TemporalUnit fallbackUnit;
    private final DurationFormat format;

    private DurationSpecData(TemporalUnit fallbackUnit, DurationFormat format) {
        this.fallbackUnit = fallbackUnit;
        this.format = format;
    }

    public static DurationSpecData of(TemporalUnit fallbackUnit, DurationFormat format) {
        return new DurationSpecData(fallbackUnit, format);
    }

    public TemporalUnit getFallbackUnit() {
        return this.fallbackUnit;
    }

    public DurationFormat getFormat() {
        return this.format;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DurationSpecData)) {
            return false;
        }
        DurationSpecData other = (DurationSpecData)o;
        TemporalUnit this$fallbackUnit = this.getFallbackUnit();
        TemporalUnit other$fallbackUnit = other.getFallbackUnit();
        if (this$fallbackUnit == null ? other$fallbackUnit != null : !this$fallbackUnit.equals(other$fallbackUnit)) {
            return false;
        }
        DurationFormat this$format = this.getFormat();
        DurationFormat other$format = other.getFormat();
        return !(this$format == null ? other$format != null : !((Object)((Object)this$format)).equals((Object)other$format));
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        TemporalUnit $fallbackUnit = this.getFallbackUnit();
        result = result * 59 + ($fallbackUnit == null ? 43 : $fallbackUnit.hashCode());
        DurationFormat $format = this.getFormat();
        result = result * 59 + ($format == null ? 43 : ((Object)((Object)$format)).hashCode());
        return result;
    }

    public String toString() {
        return "DurationSpecData(fallbackUnit=" + this.getFallbackUnit() + ", format=" + (Object)((Object)this.getFormat()) + ")";
    }
}

