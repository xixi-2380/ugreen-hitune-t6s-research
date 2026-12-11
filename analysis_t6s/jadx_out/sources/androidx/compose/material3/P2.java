package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9981b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f9987i;
    public final long j;

    public P2(long j, long j2, long j3, long j9, long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f9980a = j;
        this.f9981b = j2;
        this.c = j3;
        this.f9982d = j9;
        this.f9983e = j10;
        this.f9984f = j11;
        this.f9985g = j12;
        this.f9986h = j13;
        this.f9987i = j14;
        this.j = j15;
    }

    public final long a(boolean z10, boolean z11) {
        if (z10) {
            return z11 ? this.c : this.f9983e;
        }
        return z11 ? this.f9986h : this.j;
    }

    public final long b(boolean z10, boolean z11) {
        if (z10) {
            return z11 ? this.f9981b : this.f9982d;
        }
        return z11 ? this.f9985g : this.f9987i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof P2)) {
            return false;
        }
        P2 p3 = (P2) obj;
        return C0737u.c(this.f9980a, p3.f9980a) && C0737u.c(this.f9981b, p3.f9981b) && C0737u.c(this.c, p3.c) && C0737u.c(this.f9982d, p3.f9982d) && C0737u.c(this.f9983e, p3.f9983e) && C0737u.c(this.f9984f, p3.f9984f) && C0737u.c(this.f9985g, p3.f9985g) && C0737u.c(this.f9986h, p3.f9986h) && C0737u.c(this.f9987i, p3.f9987i) && C0737u.c(this.j, p3.j);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.j) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f9980a) * 31, 31, this.f9981b), 31, this.c), 31, this.f9982d), 31, this.f9983e), 31, this.f9984f), 31, this.f9985g), 31, this.f9986h), 31, this.f9987i);
    }
}
