package com.google.common.base;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T t3) {
        return t3 == null ? absent() : new Present(t3);
    }

    public static <T> Optional<T> of(T t3) {
        t3.getClass();
        return new Present(t3);
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        iterable.getClass();
        return new com.bumptech.glide.load.engine.q(iterable, 1);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(C c);

    public abstract T or(T t3);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(p pVar);
}
