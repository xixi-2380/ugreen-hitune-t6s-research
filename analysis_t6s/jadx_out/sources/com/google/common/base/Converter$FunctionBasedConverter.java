package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Converter$FunctionBasedConverter<A, B> extends m implements Serializable {
    private final p backwardFunction;
    private final p forwardFunction;

    public /* synthetic */ Converter$FunctionBasedConverter(p pVar, p pVar2, l lVar) {
        this(pVar, pVar2);
    }

    @Override // com.google.common.base.m
    public A doBackward(B b10) {
        return (A) this.backwardFunction.apply(b10);
    }

    @Override // com.google.common.base.m
    public B doForward(A a2) {
        return (B) this.forwardFunction.apply(a2);
    }

    @Override // com.google.common.base.m, com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Converter$FunctionBasedConverter) {
            Converter$FunctionBasedConverter converter$FunctionBasedConverter = (Converter$FunctionBasedConverter) obj;
            if (this.forwardFunction.equals(converter$FunctionBasedConverter.forwardFunction) && this.backwardFunction.equals(converter$FunctionBasedConverter.backwardFunction)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.backwardFunction.hashCode() + (this.forwardFunction.hashCode() * 31);
    }

    public String toString() {
        return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
    }

    private Converter$FunctionBasedConverter(p pVar, p pVar2) {
        pVar.getClass();
        this.forwardFunction = pVar;
        pVar2.getClass();
        this.backwardFunction = pVar2;
    }
}
