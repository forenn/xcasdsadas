/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson.types;

import cc.dreamcode.witch.libs.org.bson.Document;
import cc.dreamcode.witch.libs.org.bson.types.Code;
import java.util.Objects;

public class CodeWithScope
extends Code {
    private final Document scope;
    private static final long serialVersionUID = -6284832275113680002L;

    public CodeWithScope(String code, Document scope) {
        super(code);
        this.scope = scope;
    }

    public Document getScope() {
        return this.scope;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        CodeWithScope that = (CodeWithScope)o;
        return Objects.equals(this.scope, that.scope);
    }

    @Override
    public int hashCode() {
        return this.getCode().hashCode() ^ this.scope.hashCode();
    }
}

