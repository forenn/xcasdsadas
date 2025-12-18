/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part;

import cc.dreamcode.witch.libs.eu.okaeri.placeholders.message.part.MessageElement;
import lombok.NonNull;

public class MessageStatic
implements MessageElement {
    private String value;

    public static MessageStatic of(@NonNull String value) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        return new MessageStatic(value);
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MessageStatic)) {
            return false;
        }
        MessageStatic other = (MessageStatic)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$value = this.getValue();
        String other$value = other.getValue();
        return !(this$value == null ? other$value != null : !this$value.equals(other$value));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MessageStatic;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $value = this.getValue();
        result = result * 59 + ($value == null ? 43 : $value.hashCode());
        return result;
    }

    public String toString() {
        return "MessageStatic(value=" + this.getValue() + ")";
    }

    private MessageStatic(String value) {
        this.value = value;
    }
}

