package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9908b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9911f;

    public J1(long j, long j2, long j3, long j9, long j10, long j11) {
        this.f9907a = j;
        this.f9908b = j2;
        this.c = j3;
        this.f9909d = j9;
        this.f9910e = j10;
        this.f9911f = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof J1)) {
            return false;
        }
        J1 j2 = (J1) obj;
        return C0737u.c(this.f9907a, j2.f9907a) && C0737u.c(this.f9908b, j2.f9908b) && C0737u.c(this.c, j2.c) && C0737u.c(this.f9909d, j2.f9909d) && C0737u.c(this.f9910e, j2.f9910e) && C0737u.c(this.f9911f, j2.f9911f);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f9911f) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f9907a) * 31, 31, this.f9908b), 31, this.c), 31, this.f9909d), 31, this.f9910e);
    }
}
