package com.google.common.reflect;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends a {
    public final /* synthetic */ TypeToken c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TypeToken typeToken, Method method) {
        super(method);
        this.c = typeToken;
    }

    @Override // com.google.common.reflect.a
    public final TypeToken a() {
        return this.c;
    }

    public final String toString() {
        return this.c + "." + this.f22047b.toString();
    }
}
