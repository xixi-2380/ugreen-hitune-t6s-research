package com.squareup.moshi;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f26030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26031b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f26032d;

    public x(Type type, String str, Object obj) {
        this.f26030a = type;
        this.f26031b = str;
        this.c = obj;
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        k kVar = this.f26032d;
        if (kVar != null) {
            return kVar.a(nVar);
        }
        throw new IllegalStateException("JsonAdapter isn't ready");
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) {
        k kVar = this.f26032d;
        if (kVar == null) {
            throw new IllegalStateException("JsonAdapter isn't ready");
        }
        kVar.f(rVar, obj);
    }

    public final String toString() {
        k kVar = this.f26032d;
        return kVar != null ? kVar.toString() : super.toString();
    }
}
