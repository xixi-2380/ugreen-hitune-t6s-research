package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Converter$ReverseConverter<A, B> extends m implements Serializable {
    private static final long serialVersionUID = 0;
    final m original;

    public Converter$ReverseConverter(m mVar) {
        this.original = mVar;
    }

    @Override // com.google.common.base.m
    public B correctedDoBackward(A a2) {
        return (B) this.original.correctedDoForward(a2);
    }

    @Override // com.google.common.base.m
    public A correctedDoForward(B b10) {
        return (A) this.original.correctedDoBackward(b10);
    }

    @Override // com.google.common.base.m
    public B doBackward(A a2) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.m
    public A doForward(B b10) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.m, com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Converter$ReverseConverter) {
            return this.original.equals(((Converter$ReverseConverter) obj).original);
        }
        return false;
    }

    public int hashCode() {
        return ~this.original.hashCode();
    }

    @Override // com.google.common.base.m
    public m reverse() {
        return this.original;
    }

    public String toString() {
        return this.original + ".reverse()";
    }
}
