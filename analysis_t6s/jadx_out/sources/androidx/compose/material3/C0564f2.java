package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: renamed from: androidx.compose.material3.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0564f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10220b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f10224g;

    public C0564f2(long j, long j2, long j3, long j9, long j10, long j11, long j12) {
        this.f10219a = j;
        this.f10220b = j2;
        this.c = j3;
        this.f10221d = j9;
        this.f10222e = j10;
        this.f10223f = j11;
        this.f10224g = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0564f2)) {
            return false;
        }
        C0564f2 c0564f2 = (C0564f2) obj;
        return C0737u.c(this.f10219a, c0564f2.f10219a) && C0737u.c(this.f10221d, c0564f2.f10221d) && C0737u.c(this.f10220b, c0564f2.f10220b) && C0737u.c(this.f10222e, c0564f2.f10222e) && C0737u.c(this.c, c0564f2.c) && C0737u.c(this.f10223f, c0564f2.f10223f) && C0737u.c(this.f10224g, c0564f2.f10224g);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f10224g) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f10219a) * 31, 31, this.f10221d), 31, this.f10220b), 31, this.f10222e), 31, this.c), 31, this.f10223f);
    }
}
