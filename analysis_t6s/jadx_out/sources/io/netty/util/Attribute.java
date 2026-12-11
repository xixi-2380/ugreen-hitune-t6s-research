package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface Attribute<T> {
    boolean compareAndSet(T t3, T t8);

    T get();

    @Deprecated
    T getAndRemove();

    T getAndSet(T t3);

    AttributeKey<T> key();

    @Deprecated
    void remove();

    void set(T t3);

    T setIfAbsent(T t3);
}
