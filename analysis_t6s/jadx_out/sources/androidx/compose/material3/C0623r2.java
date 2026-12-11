package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: renamed from: androidx.compose.material3.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0623r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10436b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10437d;

    public C0623r2(long j, long j2, long j3, long j9) {
        this.f10435a = j;
        this.f10436b = j2;
        this.c = j3;
        this.f10437d = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0623r2)) {
            return false;
        }
        C0623r2 c0623r2 = (C0623r2) obj;
        return C0737u.c(this.f10435a, c0623r2.f10435a) && C0737u.c(this.f10436b, c0623r2.f10436b) && C0737u.c(this.c, c0623r2.c) && C0737u.c(this.f10437d, c0623r2.f10437d);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f10437d) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f10435a) * 31, 31, this.f10436b), 31, this.c);
    }
}
