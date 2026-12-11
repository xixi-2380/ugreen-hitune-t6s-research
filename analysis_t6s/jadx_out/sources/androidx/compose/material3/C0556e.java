package androidx.compose.material3;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: renamed from: androidx.compose.material3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0556e implements L1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.g f10140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.g f10141b;
    public final int c;

    public C0556e(androidx.compose.ui.g gVar, androidx.compose.ui.g gVar2, int i3) {
        this.f10140a = gVar;
        this.f10141b = gVar2;
        this.c = i3;
    }

    @Override // androidx.compose.material3.L1
    public final int a(T.j jVar, long j, int i3, LayoutDirection layoutDirection) {
        int iA = this.f10141b.a(0, jVar.a(), layoutDirection);
        int i10 = -this.f10140a.a(0, i3, layoutDirection);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        int i11 = this.c;
        if (layoutDirection != layoutDirection2) {
            i11 = -i11;
        }
        return D0.c.a(jVar.f4793a, iA, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0556e)) {
            return false;
        }
        C0556e c0556e = (C0556e) obj;
        return this.f10140a.equals(c0556e.f10140a) && this.f10141b.equals(c0556e.f10141b) && this.c == c0556e.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.appcompat.widget.d1.b(Float.hashCode(this.f10140a.f11104a) * 31, this.f10141b.f11104a, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Horizontal(menuAlignment=");
        sb2.append(this.f10140a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f10141b);
        sb2.append(", offset=");
        return D0.c.m(sb2, this.c, ')');
    }
}
