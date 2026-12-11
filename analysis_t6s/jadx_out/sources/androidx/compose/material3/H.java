package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9888b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9889d;

    public H(long j, long j2, long j3, long j9) {
        this.f9887a = j;
        this.f9888b = j2;
        this.c = j3;
        this.f9889d = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        return C0737u.c(this.f9887a, h10.f9887a) && C0737u.c(this.f9888b, h10.f9888b) && C0737u.c(this.c, h10.c) && C0737u.c(this.f9889d, h10.f9889d);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f9889d) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f9887a) * 31, 31, this.f9888b), 31, this.c);
    }
}
