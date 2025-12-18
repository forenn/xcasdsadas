/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.bson;

import cc.dreamcode.witch.libs.org.bson.BSONObject;
import cc.dreamcode.witch.libs.org.bson.io.OutputBuffer;

public interface BSONEncoder {
    public byte[] encode(BSONObject var1);

    public int putObject(BSONObject var1);

    public void done();

    public void set(OutputBuffer var1);
}

