package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1304y0 {
    final boolean supportsFastOffset;

    public AbstractC1304y0() {
        this(false);
    }

    public static AbstractC1304y0 bigIntegers() {
        return DiscreteDomain$BigIntegerDomain.INSTANCE;
    }

    public static AbstractC1304y0 integers() {
        return DiscreteDomain$IntegerDomain.INSTANCE;
    }

    public static AbstractC1304y0 longs() {
        return DiscreteDomain$LongDomain.INSTANCE;
    }

    public abstract long distance(Comparable comparable, Comparable comparable2);

    public Comparable maxValue() {
        throw new NoSuchElementException();
    }

    public Comparable minValue() {
        throw new NoSuchElementException();
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable offset(Comparable comparable, long j);

    public abstract Comparable previous(Comparable comparable);

    public AbstractC1304y0(boolean z10) {
        this.supportsFastOffset = z10;
    }
}
