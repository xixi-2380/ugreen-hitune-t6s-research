package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: renamed from: androidx.compose.material3.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0537a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10089b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f10093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f10094h;

    public C0537a0(long j, long j2, long j3, long j9, long j10, long j11, long j12, long j13) {
        this.f10088a = j;
        this.f10089b = j2;
        this.c = j3;
        this.f10090d = j9;
        this.f10091e = j10;
        this.f10092f = j11;
        this.f10093g = j12;
        this.f10094h = j13;
    }

    public final long a(boolean z10) {
        return z10 ? this.f10089b : this.f10092f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0537a0)) {
            return false;
        }
        C0537a0 c0537a0 = (C0537a0) obj;
        return C0737u.c(this.f10088a, c0537a0.f10088a) && C0737u.c(this.f10089b, c0537a0.f10089b) && C0737u.c(this.c, c0537a0.c) && C0737u.c(this.f10090d, c0537a0.f10090d) && C0737u.c(this.f10091e, c0537a0.f10091e) && C0737u.c(this.f10092f, c0537a0.f10092f) && C0737u.c(this.f10093g, c0537a0.f10093g) && C0737u.c(this.f10094h, c0537a0.f10094h);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f10094h) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f10088a) * 31, 31, this.f10089b), 31, this.c), 31, this.f10090d), 31, this.f10091e), 31, this.f10092f), 31, this.f10093g);
    }
}
