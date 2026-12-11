package com.google.common.cache;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class RemovalNotification<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;
    private final RemovalCause cause;

    private RemovalNotification(K k, V v3, RemovalCause removalCause) {
        super(k, v3);
        removalCause.getClass();
        this.cause = removalCause;
    }

    public static <K, V> RemovalNotification<K, V> create(K k, V v3, RemovalCause removalCause) {
        return new RemovalNotification<>(k, v3, removalCause);
    }

    public RemovalCause getCause() {
        return this.cause;
    }

    public boolean wasEvicted() {
        return this.cause.wasEvicted();
    }
}
