package com.google.common.cache;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class LongAddables$PureJavaLongAddable extends AtomicLong implements N {
    private LongAddables$PureJavaLongAddable() {
    }

    @Override // com.google.common.cache.N
    public void add(long j) {
        getAndAdd(j);
    }

    @Override // com.google.common.cache.N
    public void increment() {
        getAndIncrement();
    }

    @Override // com.google.common.cache.N
    public long sum() {
        return get();
    }

    public /* synthetic */ LongAddables$PureJavaLongAddable(O o3) {
        this();
    }
}
