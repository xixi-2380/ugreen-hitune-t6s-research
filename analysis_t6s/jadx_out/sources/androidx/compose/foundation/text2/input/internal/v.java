package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.layout.J;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f9689g = new u(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f9690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutDirection f9691b;
    public final androidx.compose.ui.text.font.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9694f;

    public v(J j, LayoutDirection layoutDirection, androidx.compose.ui.text.font.j jVar, long j2) {
        this.f9690a = j;
        this.f9691b = layoutDirection;
        this.c = jVar;
        this.f9692d = j2;
        this.f9693e = j.b();
        this.f9694f = j.i0();
    }

    public final String toString() {
        return "MeasureInputs(density=" + this.f9690a + ", densityValue=" + this.f9693e + ", fontScale=" + this.f9694f + ", layoutDirection=" + this.f9691b + ", fontFamilyResolver=" + this.c + ", constraints=" + ((Object) T.a.l(this.f9692d)) + ')';
    }
}
