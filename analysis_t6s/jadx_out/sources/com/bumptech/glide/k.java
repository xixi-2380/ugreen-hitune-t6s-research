package com.bumptech.glide;

import Z1.p;
import java.util.HashSet;
import java.util.Set;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Z1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f19303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f19304b;

    public k(l lVar, p pVar) {
        this.f19304b = lVar;
        this.f19303a = pVar;
    }

    @Override // Z1.a
    public final void a(boolean z10) {
        if (z10) {
            synchronized (this.f19304b) {
                p pVar = this.f19303a;
                for (com.bumptech.glide.request.c cVar : n.e((Set) pVar.c)) {
                    if (!cVar.isComplete() && !cVar.b()) {
                        cVar.clear();
                        if (pVar.f6472b) {
                            ((HashSet) pVar.f6473d).add(cVar);
                        } else {
                            cVar.begin();
                        }
                    }
                }
            }
        }
    }
}
