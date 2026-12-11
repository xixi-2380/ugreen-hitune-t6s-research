package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface LongCounter {
    void add(long j);

    void decrement();

    void increment();

    long value();
}
