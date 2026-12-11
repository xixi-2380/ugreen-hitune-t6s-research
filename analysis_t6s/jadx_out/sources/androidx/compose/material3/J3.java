package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9914b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9916e;

    public J3(long j, long j2, long j3, long j9, long j10) {
        this.f9913a = j;
        this.f9914b = j2;
        this.c = j3;
        this.f9915d = j9;
        this.f9916e = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof J3)) {
            return false;
        }
        J3 j3 = (J3) obj;
        return C0737u.c(this.f9913a, j3.f9913a) && C0737u.c(this.f9914b, j3.f9914b) && C0737u.c(this.c, j3.c) && C0737u.c(this.f9915d, j3.f9915d) && C0737u.c(this.f9916e, j3.f9916e);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f9916e) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f9913a) * 31, 31, this.f9914b), 31, this.c), 31, this.f9915d);
    }
}
