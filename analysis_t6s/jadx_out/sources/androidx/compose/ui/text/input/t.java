package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12338b;

    public t(int i3, int i10) {
        this.f12337a = i3;
        this.f12338b = i10;
    }

    @Override // androidx.compose.ui.text.input.h
    public final void a(Y3.e eVar) {
        boolean z10 = eVar.f6070d != -1;
        C4.D d10 = (C4.D) eVar.f6072f;
        if (z10) {
            eVar.f6070d = -1;
            eVar.f6071e = -1;
        }
        int iP = p000a.a.p(this.f12337a, 0, d10.e());
        int iP2 = p000a.a.p(this.f12338b, 0, d10.e());
        if (iP != iP2) {
            if (iP < iP2) {
                eVar.h(iP, iP2);
            } else {
                eVar.h(iP2, iP);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f12337a == tVar.f12337a && this.f12338b == tVar.f12338b;
    }

    public final int hashCode() {
        return (this.f12337a * 31) + this.f12338b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingRegionCommand(start=");
        sb2.append(this.f12337a);
        sb2.append(", end=");
        return D0.c.m(sb2, this.f12338b, ')');
    }
}
