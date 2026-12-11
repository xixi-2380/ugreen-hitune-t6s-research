package androidx.compose.material3;

import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: renamed from: androidx.compose.material3.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0638u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10513b;
    public final C0624r3 c;

    public C0638u2(long j, long j2, C0624r3 c0624r3) {
        this.f10512a = j;
        this.f10513b = j2;
        this.c = c0624r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0638u2.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.material3.SearchBarColors");
        C0638u2 c0638u2 = (C0638u2) obj;
        return C0737u.c(this.f10512a, c0638u2.f10512a) && C0737u.c(this.f10513b, c0638u2.f10513b) && kotlin.jvm.internal.h.b(this.c, c0638u2.c);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return this.c.hashCode() + androidx.appcompat.widget.d1.d(Long.hashCode(this.f10512a) * 31, 31, this.f10513b);
    }
}
