package p093h0;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f30714e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30716b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30717d;

    public c(int i3, int i10, int i11, int i12) {
        this.f30715a = i3;
        this.f30716b = i10;
        this.c = i11;
        this.f30717d = i12;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f30715a, cVar2.f30715a), Math.max(cVar.f30716b, cVar2.f30716b), Math.max(cVar.c, cVar2.c), Math.max(cVar.f30717d, cVar2.f30717d));
    }

    public static c b(int i3, int i10, int i11, int i12) {
        return (i3 == 0 && i10 == 0 && i11 == 0 && i12 == 0) ? f30714e : new c(i3, i10, i11, i12);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return T4.c.i(this.f30715a, this.f30716b, this.c, this.f30717d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f30717d == cVar.f30717d && this.f30715a == cVar.f30715a && this.c == cVar.c && this.f30716b == cVar.f30716b;
    }

    public final int hashCode() {
        return (((((this.f30715a * 31) + this.f30716b) * 31) + this.c) * 31) + this.f30717d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f30715a);
        sb2.append(", top=");
        sb2.append(this.f30716b);
        sb2.append(", right=");
        sb2.append(this.c);
        sb2.append(", bottom=");
        return D0.c.m(sb2, this.f30717d, '}');
    }
}
