package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final w2.c k = new w2.c(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f11296l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11298b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f11301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f11302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f11304i;
    public final int j;

    public e(String str, float f10, float f11, float f12, float f13, u uVar, long j, int i3, boolean z10) {
        int i10;
        synchronized (k) {
            i10 = f11296l;
            f11296l = i10 + 1;
        }
        this.f11297a = str;
        this.f11298b = f10;
        this.c = f11;
        this.f11299d = f12;
        this.f11300e = f13;
        this.f11301f = uVar;
        this.f11302g = j;
        this.f11303h = i3;
        this.f11304i = z10;
        this.j = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f11297a, eVar.f11297a) && T.e.a(this.f11298b, eVar.f11298b) && T.e.a(this.c, eVar.c) && this.f11299d == eVar.f11299d && this.f11300e == eVar.f11300e && this.f11301f.equals(eVar.f11301f) && C0737u.c(this.f11302g, eVar.f11302g) && this.f11303h == eVar.f11303h && this.f11304i == eVar.f11304i;
    }

    public final int hashCode() {
        int iHashCode = (this.f11301f.hashCode() + d1.b(d1.b(d1.b(d1.b(this.f11297a.hashCode() * 31, this.f11298b, 31), this.c, 31), this.f11299d, 31), this.f11300e, 31)) * 31;
        int i3 = C0737u.f11264g;
        return Boolean.hashCode(this.f11304i) + androidx.compose.foundation.text.o.c(this.f11303h, d1.d(iHashCode, 31, this.f11302g), 31);
    }
}
