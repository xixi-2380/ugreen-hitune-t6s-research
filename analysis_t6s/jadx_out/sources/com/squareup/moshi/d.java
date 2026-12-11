package com.squareup.moshi;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends C {
    public final /* synthetic */ Method k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Class f25982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f25983m;

    public d(Method method, Class cls, int i3) {
        this.k = method;
        this.f25982l = cls;
        this.f25983m = i3;
    }

    @Override // com.squareup.moshi.C
    public final Object e() {
        return this.k.invoke(null, this.f25982l, Integer.valueOf(this.f25983m));
    }

    public final String toString() {
        return this.f25982l.getName();
    }
}
