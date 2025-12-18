/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package cc.dreamcode.witch.libs.cc.dreamcode.utilities.option;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import lombok.Generated;
import lombok.NonNull;

public final class Option<V> {
    private final V value;

    public Option() {
        this.value = null;
    }

    public Option(@NonNull V value) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.value = value;
    }

    public Option(@NonNull Optional<V> optionalValue) {
        if (optionalValue == null) {
            throw new NullPointerException("optionalValue is marked non-null but is null");
        }
        this.value = optionalValue.orElse(null);
    }

    public static <T> Option<T> empty() {
        return new Option();
    }

    public static <T> Option<T> of(@NonNull T value) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        return new Option<T>(value);
    }

    public static <T> Option<T> ofNullable(T value) {
        return value == null ? Option.empty() : Option.of(value);
    }

    public static <T> Option<T> ofOptional(@NonNull Optional<T> optionalValue) {
        if (optionalValue == null) {
            throw new NullPointerException("optionalValue is marked non-null but is null");
        }
        return new Option<T>(optionalValue);
    }

    public boolean isPresent() {
        return this.value != null;
    }

    public boolean isEmpty() {
        return this.value == null;
    }

    public V get() {
        return this.value;
    }

    public V getOrElse(V value) {
        return this.isPresent() ? this.get() : value;
    }

    public V getOrInvokeElse(@NonNull Supplier<V> value) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        return this.isPresent() ? this.get() : value.get();
    }

    public V getOrNull() {
        return this.getOrElse(null);
    }

    public V getOrThrow() throws NoSuchElementException {
        if (this.isPresent()) {
            return this.get();
        }
        throw new NoSuchElementException("No optional result present");
    }

    public <X extends Throwable> V getOrThrow(@NonNull Supplier<X> supplier) throws X {
        if (supplier == null) {
            throw new NullPointerException("supplier is marked non-null but is null");
        }
        if (this.isPresent()) {
            return this.get();
        }
        throw (Throwable)supplier.get();
    }

    public Option<V> ifPresent(@NonNull Consumer<? super V> consumer) {
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        if (this.isEmpty()) {
            return this;
        }
        consumer.accept(this.value);
        return this;
    }

    public Option<V> ifPresentOrElse(@NonNull Consumer<? super V> consumer, @NonNull Runnable runnable) {
        if (consumer == null) {
            throw new NullPointerException("consumer is marked non-null but is null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        if (this.isEmpty()) {
            runnable.run();
            return this;
        }
        consumer.accept(this.value);
        return this;
    }

    public Stream<V> stream() {
        return Stream.of(this.value);
    }

    public Optional<V> toOptional() {
        return Optional.ofNullable(this.value);
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Option)) {
            return false;
        }
        Option other = (Option)o;
        V this$value = this.value;
        V other$value = other.value;
        return !(this$value == null ? other$value != null : !this$value.equals(other$value));
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        V $value = this.value;
        result = result * 59 + ($value == null ? 43 : $value.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "Option(value=" + this.value + ")";
    }
}

