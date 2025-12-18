/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package cc.dreamcode.witch.libs.com.mongodb.internal.connection;

import cc.dreamcode.witch.libs.com.mongodb.internal.connection.ByteBufBsonHelper;
import cc.dreamcode.witch.libs.org.bson.BsonArray;
import cc.dreamcode.witch.libs.org.bson.BsonBinaryReader;
import cc.dreamcode.witch.libs.org.bson.BsonType;
import cc.dreamcode.witch.libs.org.bson.BsonValue;
import cc.dreamcode.witch.libs.org.bson.ByteBuf;
import cc.dreamcode.witch.libs.org.bson.io.ByteBufferBsonInput;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;

final class ByteBufBsonArray
extends BsonArray {
    private final ByteBuf byteBuf;
    private static final String READ_ONLY_MESSAGE = "This BsonArray instance is read-only";

    ByteBufBsonArray(ByteBuf byteBuf) {
        this.byteBuf = byteBuf;
    }

    @Override
    public Iterator<BsonValue> iterator() {
        return new ByteBufBsonArrayIterator();
    }

    @Override
    public List<BsonValue> getValues() {
        ArrayList<BsonValue> values = new ArrayList<BsonValue>();
        for (BsonValue cur : this) {
            values.add(cur);
        }
        return values;
    }

    @Override
    public int size() {
        int size = 0;
        for (BsonValue ignored : this) {
            ++size;
        }
        return size;
    }

    @Override
    public boolean isEmpty() {
        return !this.iterator().hasNext();
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        Iterator<BsonValue> e1 = this.iterator();
        Iterator e2 = ((List)o).iterator();
        while (e1.hasNext() && e2.hasNext()) {
            if (Objects.equals(e1.next(), e2.next())) continue;
            return false;
        }
        return !e1.hasNext() && !e2.hasNext();
    }

    @Override
    public int hashCode() {
        int hashCode = 1;
        for (BsonValue cur : this) {
            hashCode = 31 * hashCode + (cur == null ? 0 : cur.hashCode());
        }
        return hashCode;
    }

    @Override
    public boolean contains(Object o) {
        for (BsonValue cur : this) {
            if (!Objects.equals(o, cur)) continue;
            return true;
        }
        return false;
    }

    @Override
    public Object[] toArray() {
        Object[] retVal = new Object[this.size()];
        Iterator<BsonValue> it = this.iterator();
        for (int i = 0; i < retVal.length; ++i) {
            retVal[i] = it.next();
        }
        return retVal;
    }

    @Override
    public <T> T[] toArray(T[] a) {
        int size = this.size();
        T[] retVal = a.length >= size ? a : (Object[])Array.newInstance(a.getClass().getComponentType(), size);
        Iterator<BsonValue> it = this.iterator();
        for (int i = 0; i < retVal.length; ++i) {
            retVal[i] = it.next();
        }
        return retVal;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object e : c) {
            if (this.contains(e)) continue;
            return false;
        }
        return true;
    }

    @Override
    public BsonValue get(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
        int i = 0;
        for (BsonValue cur : this) {
            if (i++ != index) continue;
            return cur;
        }
        throw new IndexOutOfBoundsException("Index out of range: " + index);
    }

    @Override
    public int indexOf(Object o) {
        int i = 0;
        for (BsonValue cur : this) {
            if (Objects.equals(o, cur)) {
                return i;
            }
            ++i;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        ListIterator<BsonValue> listIterator = this.listIterator(this.size());
        while (listIterator.hasPrevious()) {
            if (!Objects.equals(o, listIterator.previous())) continue;
            return listIterator.nextIndex();
        }
        return -1;
    }

    @Override
    public ListIterator<BsonValue> listIterator() {
        return this.listIterator(0);
    }

    @Override
    public ListIterator<BsonValue> listIterator(int index) {
        return new ArrayList<BsonValue>(this).listIterator(index);
    }

    @Override
    public List<BsonValue> subList(int fromIndex, int toIndex) {
        if (fromIndex < 0) {
            throw new IndexOutOfBoundsException("fromIndex = " + fromIndex);
        }
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("fromIndex(" + fromIndex + ") > toIndex(" + toIndex + ")");
        }
        ArrayList<BsonValue> subList = new ArrayList<BsonValue>();
        int i = 0;
        for (BsonValue cur : this) {
            if (i == toIndex) break;
            if (i >= fromIndex) {
                subList.add(cur);
            }
            ++i;
        }
        if (toIndex > i) {
            throw new IndexOutOfBoundsException("toIndex = " + toIndex);
        }
        return subList;
    }

    @Override
    public boolean add(BsonValue bsonValue) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public boolean addAll(Collection<? extends BsonValue> c) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public boolean addAll(int index, Collection<? extends BsonValue> c) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public BsonValue set(int index, BsonValue element) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public void add(int index, BsonValue element) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    @Override
    public BsonValue remove(int index) {
        throw new UnsupportedOperationException(READ_ONLY_MESSAGE);
    }

    private class ByteBufBsonArrayIterator
    implements Iterator<BsonValue> {
        private final ByteBuf duplicatedByteBuf;
        private final BsonBinaryReader bsonReader;

        private ByteBufBsonArrayIterator() {
            this.duplicatedByteBuf = ByteBufBsonArray.this.byteBuf.duplicate();
            this.bsonReader = new BsonBinaryReader(new ByteBufferBsonInput(this.duplicatedByteBuf));
            this.bsonReader.readStartDocument();
            this.bsonReader.readBsonType();
        }

        @Override
        public boolean hasNext() {
            return this.bsonReader.getCurrentBsonType() != BsonType.END_OF_DOCUMENT;
        }

        @Override
        public BsonValue next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.bsonReader.skipName();
            BsonValue value = ByteBufBsonHelper.readBsonValue(this.duplicatedByteBuf, this.bsonReader);
            this.bsonReader.readBsonType();
            return value;
        }
    }
}

