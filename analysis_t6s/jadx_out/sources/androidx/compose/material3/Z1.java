package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10081b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f10085g;

    public Z1(long j, long j2, long j3, long j9, long j10, long j11, long j12) {
        this.f10080a = j;
        this.f10081b = j2;
        this.c = j3;
        this.f10082d = j9;
        this.f10083e = j10;
        this.f10084f = j11;
        this.f10085g = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Z1)) {
            return false;
        }
        Z1 z10 = (Z1) obj;
        return C0737u.c(this.f10080a, z10.f10080a) && C0737u.c(this.f10082d, z10.f10082d) && C0737u.c(this.f10081b, z10.f10081b) && C0737u.c(this.f10083e, z10.f10083e) && C0737u.c(this.c, z10.c) && C0737u.c(this.f10084f, z10.f10084f) && C0737u.c(this.f10085g, z10.f10085g);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f10085g) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f10080a) * 31, 31, this.f10082d), 31, this.f10081b), 31, this.f10083e), 31, this.c), 31, this.f10084f);
    }
}
