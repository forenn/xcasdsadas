/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.org.json.simple.parser;

import cc.dreamcode.witch.libs.org.json.simple.parser.ParseException;
import java.io.IOException;

public interface ContentHandler {
    public void startJSON() throws ParseException, IOException;

    public void endJSON() throws ParseException, IOException;

    public boolean startObject() throws ParseException, IOException;

    public boolean endObject() throws ParseException, IOException;

    public boolean startObjectEntry(String var1) throws ParseException, IOException;

    public boolean endObjectEntry() throws ParseException, IOException;

    public boolean startArray() throws ParseException, IOException;

    public boolean endArray() throws ParseException, IOException;

    public boolean primitive(Object var1) throws ParseException, IOException;
}

