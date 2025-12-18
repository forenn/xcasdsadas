/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.eu.okaeri.configs.json.simple;

import cc.dreamcode.witch.libs.eu.okaeri.configs.configurer.Configurer;
import cc.dreamcode.witch.libs.eu.okaeri.configs.exception.OkaeriException;
import cc.dreamcode.witch.libs.eu.okaeri.configs.postprocessor.ConfigPostprocessor;
import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.ConfigDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.FieldDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.schema.GenericsDeclaration;
import cc.dreamcode.witch.libs.eu.okaeri.configs.serdes.SerdesContext;
import cc.dreamcode.witch.libs.org.json.simple.JSONObject;
import cc.dreamcode.witch.libs.org.json.simple.parser.ContainerFactory;
import cc.dreamcode.witch.libs.org.json.simple.parser.JSONParser;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.NonNull;

public class JsonSimpleConfigurer
extends Configurer {
    private static final ContainerFactory CONTAINER_FACTORY = new ContainerFactory(){

        @Override
        public Map createObjectContainer() {
            return new LinkedHashMap();
        }

        @Override
        public List creatArrayContainer() {
            return new ArrayList();
        }
    };
    private Map<String, Object> map;
    private JSONParser parser;

    public JsonSimpleConfigurer() {
        this.parser = new JSONParser();
        this.map = new LinkedHashMap<String, Object>();
    }

    public JsonSimpleConfigurer(@NonNull JSONParser parser) {
        this(parser, new LinkedHashMap<String, Object>());
        if (parser == null) {
            throw new NullPointerException("parser is marked non-null but is null");
        }
    }

    public JsonSimpleConfigurer(@NonNull JSONParser parser, @NonNull Map<String, Object> map) {
        if (parser == null) {
            throw new NullPointerException("parser is marked non-null but is null");
        }
        if (map == null) {
            throw new NullPointerException("map is marked non-null but is null");
        }
        this.parser = parser;
        this.map = map;
    }

    @Override
    public List<String> getExtensions() {
        return Collections.singletonList("json");
    }

    @Override
    public Object simplify(Object value, GenericsDeclaration genericType, @NonNull SerdesContext serdesContext, boolean conservative) throws OkaeriException {
        if (serdesContext == null) {
            throw new NullPointerException("serdesContext is marked non-null but is null");
        }
        if (value == null) {
            return null;
        }
        GenericsDeclaration genericsDeclaration = GenericsDeclaration.of(value);
        if (genericsDeclaration.getType() == Character.TYPE || genericsDeclaration.getType() == Character.class) {
            return super.simplify(value, genericType, serdesContext, false);
        }
        return super.simplify(value, genericType, serdesContext, conservative);
    }

    @Override
    public void setValue(@NonNull String key, Object value, GenericsDeclaration type, FieldDeclaration field) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        Object simplified = this.simplify(value, type, SerdesContext.of(this, field), true);
        this.map.put(key, simplified);
    }

    @Override
    public void setValueUnsafe(@NonNull String key, Object value) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        this.map.put(key, value);
    }

    @Override
    public Object getValue(@NonNull String key) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return this.map.get(key);
    }

    @Override
    public Object remove(@NonNull String key) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return this.map.remove(key);
    }

    @Override
    public boolean keyExists(@NonNull String key) {
        if (key == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        return this.map.containsKey(key);
    }

    @Override
    public List<String> getAllKeys() {
        return Collections.unmodifiableList(new ArrayList<String>(this.map.keySet()));
    }

    @Override
    public void load(@NonNull InputStream inputStream, @NonNull ConfigDeclaration declaration) throws Exception {
        if (inputStream == null) {
            throw new NullPointerException("inputStream is marked non-null but is null");
        }
        if (declaration == null) {
            throw new NullPointerException("declaration is marked non-null but is null");
        }
        String data = ConfigPostprocessor.of(inputStream).getContext();
        this.map = (Map)this.parser.parse(data, CONTAINER_FACTORY);
        if (this.map != null) {
            return;
        }
        this.map = new LinkedHashMap<String, Object>();
    }

    @Override
    public void write(@NonNull OutputStream outputStream, @NonNull ConfigDeclaration declaration) throws Exception {
        if (outputStream == null) {
            throw new NullPointerException("outputStream is marked non-null but is null");
        }
        if (declaration == null) {
            throw new NullPointerException("declaration is marked non-null but is null");
        }
        JSONObject object = new JSONObject(this.map);
        ConfigPostprocessor.of(object.toJSONString()).write(outputStream);
    }
}

