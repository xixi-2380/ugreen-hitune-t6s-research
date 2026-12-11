package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f9547b;

    public c(e eVar, e eVar2) {
        this.f9546a = eVar;
        this.f9547b = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.h.b(this.f9546a, cVar.f9546a) && kotlin.jvm.internal.h.b(this.f9547b, cVar.f9547b) && kotlin.jvm.internal.h.b(n(), cVar.n());
    }

    @Override // androidx.compose.foundation.text2.input.e
    public final void f(i iVar, h hVar) {
        this.f9546a.f(iVar, hVar);
        this.f9547b.f(iVar, hVar);
    }

    public final int hashCode() {
        int iHashCode = (this.f9547b.hashCode() + (this.f9546a.hashCode() * 31)) * 32;
        w wVarN = n();
        return iHashCode + (wVarN != null ? wVarN.hashCode() : 0);
    }

    @Override // androidx.compose.foundation.text2.input.e
    public final w n() {
        w wVarN = this.f9547b.n();
        return wVarN == null ? this.f9546a.n() : wVarN;
    }

    public final String toString() {
        return this.f9546a + ".then(" + this.f9547b + ')';
    }
}
