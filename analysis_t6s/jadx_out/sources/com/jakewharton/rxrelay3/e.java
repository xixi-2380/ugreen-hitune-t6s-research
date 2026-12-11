package com.jakewharton.rxrelay3;

import Nb.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends Rb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f22628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22629b;
    public B5.b c;

    public e(c cVar) {
        this.f22628a = cVar;
    }

    @Override // Ob.g
    public final void accept(Object obj) {
        B5.b bVar;
        Object obj2;
        synchronized (this) {
            try {
                if (this.f22629b) {
                    B5.b bVar2 = this.c;
                    if (bVar2 == null) {
                        bVar2 = new B5.b(13);
                        this.c = bVar2;
                    }
                    bVar2.b(obj);
                    return;
                }
                this.f22629b = true;
                this.f22628a.accept(obj);
                while (true) {
                    synchronized (this) {
                        try {
                            bVar = this.c;
                            if (bVar == null) {
                                this.f22629b = false;
                                return;
                            }
                            this.c = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c cVar = this.f22628a;
                    for (Object[] objArr = (Object[]) bVar.f320b; objArr != null; objArr = objArr[4]) {
                        for (int i3 = 0; i3 < 4 && (obj2 = objArr[i3]) != null; i3++) {
                            cVar.accept(obj2);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Nb.o
    public final void o(t tVar) {
        this.f22628a.subscribe(tVar);
    }
}
