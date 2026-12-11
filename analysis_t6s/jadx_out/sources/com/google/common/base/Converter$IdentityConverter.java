package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Converter$IdentityConverter<T> extends m implements Serializable {
    static final m INSTANCE = new Converter$IdentityConverter();
    private static final long serialVersionUID = 0;

    private Converter$IdentityConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.base.m
    public <S> m doAndThen(m mVar) {
        y.l(mVar, "otherConverter");
        return mVar;
    }

    @Override // com.google.common.base.m
    public Converter$IdentityConverter<T> reverse() {
        return this;
    }

    public String toString() {
        return "Converter.identity()";
    }

    @Override // com.google.common.base.m
    public T doBackward(T t3) {
        return t3;
    }

    @Override // com.google.common.base.m
    public T doForward(T t3) {
        return t3;
    }
}
