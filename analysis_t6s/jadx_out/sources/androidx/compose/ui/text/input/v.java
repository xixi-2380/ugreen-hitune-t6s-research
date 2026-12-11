package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12342b;

    public v(int i3, int i10) {
        this.f12341a = i3;
        this.f12342b = i10;
    }

    @Override // androidx.compose.ui.text.input.h
    public final void a(Y3.e eVar) {
        int iP = p000a.a.p(this.f12341a, 0, ((C4.D) eVar.f6072f).e());
        int iP2 = p000a.a.p(this.f12342b, 0, ((C4.D) eVar.f6072f).e());
        if (iP < iP2) {
            eVar.i(iP, iP2);
        } else {
            eVar.i(iP2, iP);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f12341a == vVar.f12341a && this.f12342b == vVar.f12342b;
    }

    public final int hashCode() {
        return (this.f12341a * 31) + this.f12342b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetSelectionCommand(start=");
        sb2.append(this.f12341a);
        sb2.append(", end=");
        return D0.c.m(sb2, this.f12342b, ')');
    }
}
