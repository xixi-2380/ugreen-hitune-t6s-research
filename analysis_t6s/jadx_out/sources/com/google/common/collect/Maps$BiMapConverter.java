package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Maps$BiMapConverter<A, B> extends com.google.common.base.m implements Serializable {
    private static final long serialVersionUID = 0;
    private final X bimap;

    public Maps$BiMapConverter(X x) {
        x.getClass();
        this.bimap = x;
    }

    private static <X, Y> Y convert(X x, X x8) {
        Y y6 = (Y) x.get(x8);
        com.google.common.base.y.i(y6 != null, "No non-null mapping present for input: %s", x8);
        return y6;
    }

    @Override // com.google.common.base.m
    public A doBackward(B b10) {
        return (A) convert(this.bimap.inverse(), b10);
    }

    @Override // com.google.common.base.m
    public B doForward(A a2) {
        return (B) convert(this.bimap, a2);
    }

    @Override // com.google.common.base.m, com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Maps$BiMapConverter) {
            return this.bimap.equals(((Maps$BiMapConverter) obj).bimap);
        }
        return false;
    }

    public int hashCode() {
        return this.bimap.hashCode();
    }

    public String toString() {
        return "Maps.asConverter(" + this.bimap + ")";
    }
}
