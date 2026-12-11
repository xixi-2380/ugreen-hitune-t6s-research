package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9976b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9977d;

    public P(long j, long j2, long j3, long j9) {
        this.f9975a = j;
        this.f9976b = j2;
        this.c = j3;
        this.f9977d = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        return C0737u.c(this.f9975a, p3.f9975a) && C0737u.c(this.f9976b, p3.f9976b) && C0737u.c(this.c, p3.c) && C0737u.c(this.f9977d, p3.f9977d);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f9977d) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f9975a) * 31, 31, this.f9976b), 31, this.c);
    }
}
