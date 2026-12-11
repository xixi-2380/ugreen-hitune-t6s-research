package androidx.compose.material3;

/* JADX INFO: renamed from: androidx.compose.material3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0561f implements M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.h f10153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.h f10154b;
    public final int c;

    public C0561f(androidx.compose.ui.h hVar, androidx.compose.ui.h hVar2, int i3) {
        this.f10153a = hVar;
        this.f10154b = hVar2;
        this.c = i3;
    }

    @Override // androidx.compose.material3.M1
    public final int a(T.j jVar, long j, int i3) {
        int i10 = jVar.f4795d;
        int i11 = jVar.f4794b;
        return i11 + this.f10154b.a(0, i10 - i11) + (-this.f10153a.a(0, i3)) + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0561f)) {
            return false;
        }
        C0561f c0561f = (C0561f) obj;
        return this.f10153a.equals(c0561f.f10153a) && this.f10154b.equals(c0561f.f10154b) && this.c == c0561f.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.appcompat.widget.d1.b(Float.hashCode(this.f10153a.f11362a) * 31, this.f10154b.f11362a, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(menuAlignment=");
        sb2.append(this.f10153a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f10154b);
        sb2.append(", offset=");
        return D0.c.m(sb2, this.c, ')');
    }
}
