package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: renamed from: androidx.compose.material3.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0608o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10381b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10382d;

    public C0608o1(long j, long j2, long j3, long j9) {
        this.f10380a = j;
        this.f10381b = j2;
        this.c = j3;
        this.f10382d = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0608o1)) {
            return false;
        }
        C0608o1 c0608o1 = (C0608o1) obj;
        return C0737u.c(this.f10380a, c0608o1.f10380a) && C0737u.c(this.f10381b, c0608o1.f10381b) && C0737u.c(this.c, c0608o1.c) && C0737u.c(this.f10382d, c0608o1.f10382d);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f10382d) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f10380a) * 31, 31, this.f10381b), 31, this.c);
    }
}
