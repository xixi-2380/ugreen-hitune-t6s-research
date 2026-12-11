package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Converter$ConverterComposition<A, B, C> extends m implements Serializable {
    private static final long serialVersionUID = 0;
    final m first;
    final m second;

    public Converter$ConverterComposition(m mVar, m mVar2) {
        this.first = mVar;
        this.second = mVar2;
    }

    @Override // com.google.common.base.m
    public A correctedDoBackward(C c) {
        return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(c));
    }

    @Override // com.google.common.base.m
    public C correctedDoForward(A a2) {
        return (C) this.second.correctedDoForward(this.first.correctedDoForward(a2));
    }

    @Override // com.google.common.base.m
    public A doBackward(C c) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.m
    public C doForward(A a2) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.m, com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Converter$ConverterComposition) {
            Converter$ConverterComposition converter$ConverterComposition = (Converter$ConverterComposition) obj;
            if (this.first.equals(converter$ConverterComposition.first) && this.second.equals(converter$ConverterComposition.second)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.second.hashCode() + (this.first.hashCode() * 31);
    }

    public String toString() {
        return this.first + ".andThen(" + this.second + ")";
    }
}
