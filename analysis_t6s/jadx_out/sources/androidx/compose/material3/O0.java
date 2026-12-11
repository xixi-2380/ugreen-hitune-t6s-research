package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O0 implements InterfaceC0549c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9956b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9961h;

    public O0(long j, long j2, long j3, long j9, long j10, long j11, long j12, long j13) {
        this.f9955a = j;
        this.f9956b = j2;
        this.c = j3;
        this.f9957d = j9;
        this.f9958e = j10;
        this.f9959f = j11;
        this.f9960g = j12;
        this.f9961h = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O0)) {
            return false;
        }
        O0 o3 = (O0) obj;
        if (C0737u.c(this.f9955a, o3.f9955a) && C0737u.c(this.f9956b, o3.f9956b) && C0737u.c(this.c, o3.c) && C0737u.c(this.f9957d, o3.f9957d) && C0737u.c(this.f9958e, o3.f9958e) && C0737u.c(this.f9959f, o3.f9959f) && C0737u.c(this.f9960g, o3.f9960g)) {
            return C0737u.c(this.f9961h, o3.f9961h);
        }
        return false;
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f9961h) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f9955a) * 31, 31, this.f9956b), 31, this.c), 31, this.f9957d), 31, this.f9958e), 31, this.f9959f), 31, this.f9960g);
    }
}
