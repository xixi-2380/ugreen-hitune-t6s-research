package com.squareup.moshi;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f25961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f25962b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f25963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f25964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f25965f;

    public B(z zVar) {
        this.f25961a = zVar;
        this.f25962b = zVar.a(List.class);
        this.c = zVar.a(Map.class);
        this.f25963d = zVar.a(String.class);
        this.f25964e = zVar.a(Double.class);
        this.f25965f = zVar.a(Boolean.class);
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        switch (A.f25960a[nVar.B().ordinal()]) {
            case 1:
                return this.f25962b.a(nVar);
            case 2:
                return this.c.a(nVar);
            case 3:
                return this.f25963d.a(nVar);
            case 4:
                return this.f25964e.a(nVar);
            case 5:
                return this.f25965f.a(nVar);
            case 6:
                nVar.v();
                return null;
            default:
                throw new IllegalStateException("Expected a value but was " + nVar.B() + " at path " + nVar.getPath());
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017 A[PHI: r1
  0x0017: PHI (r1v4 java.lang.Class<?>) = (r1v1 java.lang.Class<?>), (r1v2 java.lang.Class<?>) binds: [B:7:0x0015, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) {
        Class<?> cls = obj.getClass();
        if (cls == Object.class) {
            rVar.c();
            rVar.d();
            return;
        }
        Class<?> cls2 = Map.class;
        if (cls2.isAssignableFrom(cls)) {
            cls = cls2;
        } else {
            cls2 = Collection.class;
            if (cls2.isAssignableFrom(cls)) {
                cls = cls2;
            }
        }
        this.f25961a.b(cls, B7.e.f345a, null).f(rVar, obj);
    }

    public final String toString() {
        return "JsonAdapter(Object)";
    }
}
