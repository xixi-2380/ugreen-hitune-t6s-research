package com.squareup.moshi;

import java.lang.reflect.InvocationTargetException;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C7.d f25986d = new C7.d(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f25987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e[] f25988b;
    public final com.airbnb.lottie.parser.moshi.a c;

    public f(C c, TreeMap treeMap) {
        this.f25987a = c;
        this.f25988b = (e[]) treeMap.values().toArray(new e[treeMap.size()]);
        this.c = com.airbnb.lottie.parser.moshi.a.b((String[]) treeMap.keySet().toArray(new String[treeMap.size()]));
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        try {
            Object objE = this.f25987a.e();
            try {
                nVar.c();
                while (nVar.m()) {
                    int iF = nVar.F(this.c);
                    if (iF == -1) {
                        nVar.b0();
                        nVar.c0();
                    } else {
                        e eVar = this.f25988b[iF];
                        eVar.f25985b.set(objE, eVar.c.a(nVar));
                    }
                }
                nVar.l();
                return objE;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            B7.e.h(e11);
            throw null;
        }
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) {
        try {
            rVar.c();
            for (e eVar : this.f25988b) {
                rVar.l(eVar.f25984a);
                eVar.c.f(rVar, eVar.f25985b.get(obj));
            }
            rVar.d();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public final String toString() {
        return "JsonAdapter(" + this.f25987a + ")";
    }
}
