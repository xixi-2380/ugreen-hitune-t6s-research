package com.squareup.moshi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f25991a;

    public i(k kVar) {
        this.f25991a = kVar;
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        boolean z10 = nVar.f25995e;
        nVar.f25995e = true;
        try {
            return this.f25991a.a(nVar);
        } finally {
            nVar.f25995e = z10;
        }
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) {
        boolean z10 = rVar.f26011e;
        rVar.f26011e = true;
        try {
            this.f25991a.f(rVar, obj);
        } finally {
            rVar.f26011e = z10;
        }
    }

    public final String toString() {
        return this.f25991a + ".lenient()";
    }
}
