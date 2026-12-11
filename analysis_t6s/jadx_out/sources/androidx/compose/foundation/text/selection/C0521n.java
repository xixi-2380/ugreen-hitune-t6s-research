package androidx.compose.foundation.text.selection;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0521n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0520m f9461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0520m f9462b;
    public final boolean c;

    public C0521n(C0520m c0520m, C0520m c0520m2, boolean z10) {
        this.f9461a = c0520m;
        this.f9462b = c0520m2;
        this.c = z10;
    }

    public static C0521n a(C0521n c0521n, C0520m c0520m, C0520m c0520m2, boolean z10, int i3) {
        if ((i3 & 1) != 0) {
            c0520m = c0521n.f9461a;
        }
        if ((i3 & 2) != 0) {
            c0520m2 = c0521n.f9462b;
        }
        if ((i3 & 4) != 0) {
            z10 = c0521n.c;
        }
        c0521n.getClass();
        return new C0521n(c0520m, c0520m2, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0521n)) {
            return false;
        }
        C0521n c0521n = (C0521n) obj;
        return kotlin.jvm.internal.h.b(this.f9461a, c0521n.f9461a) && kotlin.jvm.internal.h.b(this.f9462b, c0521n.f9462b) && this.c == c0521n.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.f9462b.hashCode() + (this.f9461a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Selection(start=");
        sb2.append(this.f9461a);
        sb2.append(", end=");
        sb2.append(this.f9462b);
        sb2.append(", handlesCrossed=");
        return d1.u(sb2, this.c, ')');
    }
}
