package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: renamed from: androidx.compose.material3.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0604n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10371b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10372d;

    public C0604n2(long j, long j2, long j3, long j9) {
        this.f10370a = j;
        this.f10371b = j2;
        this.c = j3;
        this.f10372d = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0604n2)) {
            return false;
        }
        C0604n2 c0604n2 = (C0604n2) obj;
        return C0737u.c(this.f10370a, c0604n2.f10370a) && C0737u.c(this.f10371b, c0604n2.f10371b) && C0737u.c(this.c, c0604n2.c) && C0737u.c(this.f10372d, c0604n2.f10372d);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f10372d) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f10370a) * 31, 31, this.f10371b), 31, this.c);
    }
}
