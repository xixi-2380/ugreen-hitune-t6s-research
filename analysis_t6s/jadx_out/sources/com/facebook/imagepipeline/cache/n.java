package com.facebook.imagepipeline.cache;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f20063a;

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f20063a.values());
            this.f20063a.clear();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Z2.g gVar = (Z2.g) arrayList.get(i3);
            if (gVar != null) {
                gVar.close();
            }
        }
    }

    public synchronized Z2.g b(p192p2.e eVar) {
        Z2.g gVarA = (Z2.g) this.f20063a.get(eVar);
        if (gVarA != null) {
            synchronized (gVarA) {
                if (!Z2.g.B(gVarA)) {
                    this.f20063a.remove(eVar);
                    p252u2.a.r(n.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(gVarA)), eVar.f36973a, Integer.valueOf(System.identityHashCode(eVar)));
                    return null;
                }
                gVarA = Z2.g.a(gVarA);
            }
        }
        return gVarA;
    }

    public synchronized void c() {
        p252u2.a.p(n.class, "Count = %d", Integer.valueOf(this.f20063a.size()));
    }

    public void d(p192p2.a aVar) {
        Z2.g gVar;
        aVar.getClass();
        synchronized (this) {
            gVar = (Z2.g) this.f20063a.remove(aVar);
        }
        if (gVar == null) {
            return;
        }
        try {
            gVar.w();
        } finally {
            gVar.close();
        }
    }

    public synchronized void e(p192p2.a aVar, Z2.g gVar) {
        aVar.getClass();
        gVar.getClass();
        if (!Z2.g.B(gVar)) {
            throw new IllegalArgumentException();
        }
        Z2.g gVar2 = (Z2.g) this.f20063a.get(aVar);
        if (gVar2 == null) {
            return;
        }
        p276x2.b bVarL = p276x2.b.l(gVar2.f6487a);
        p276x2.b bVarL2 = p276x2.b.l(gVar.f6487a);
        if (bVarL != null && bVarL2 != null) {
            try {
                if (bVarL.n() == bVarL2.n()) {
                    this.f20063a.remove(aVar);
                    bVarL2.close();
                    bVarL.close();
                    gVar2.close();
                    c();
                    return;
                }
            } catch (Throwable th) {
                bVarL2.close();
                bVarL.close();
                gVar2.close();
                throw th;
            }
        }
        p276x2.b.m(bVarL2);
        p276x2.b.m(bVarL);
        gVar2.close();
    }
}
