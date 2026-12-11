package com.google.common.hash;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class LongAddables$PureJavaLongAddable extends AtomicLong implements o {
    private LongAddables$PureJavaLongAddable() {
    }

    @Override // com.google.common.hash.o
    public void add(long j) {
        getAndAdd(j);
    }

    @Override // com.google.common.hash.o
    public void increment() {
        getAndIncrement();
    }

    @Override // com.google.common.hash.o
    public long sum() {
        return get();
    }

    public /* synthetic */ LongAddables$PureJavaLongAddable(p pVar) {
        this();
    }
}
