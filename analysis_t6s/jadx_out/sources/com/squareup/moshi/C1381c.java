package com.squareup.moshi;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.squareup.moshi.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1381c extends C {
    public final /* synthetic */ Method k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f25980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Class f25981m;

    public C1381c(Method method, Object obj, Class cls) {
        this.k = method;
        this.f25980l = obj;
        this.f25981m = cls;
    }

    @Override // com.squareup.moshi.C
    public final Object e() {
        return this.k.invoke(this.f25980l, this.f25981m);
    }

    public final String toString() {
        return this.f25981m.getName();
    }
}
