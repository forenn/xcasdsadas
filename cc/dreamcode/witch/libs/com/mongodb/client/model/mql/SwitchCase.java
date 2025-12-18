/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.client.model.mql;

import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlBoolean;
import cc.dreamcode.witch.libs.com.mongodb.client.model.mql.MqlValue;

final class SwitchCase<R extends MqlValue> {
    private final MqlBoolean caseValue;
    private final R thenValue;

    SwitchCase(MqlBoolean caseValue, R thenValue) {
        this.caseValue = caseValue;
        this.thenValue = thenValue;
    }

    MqlBoolean getCaseValue() {
        return this.caseValue;
    }

    R getThenValue() {
        return this.thenValue;
    }
}

