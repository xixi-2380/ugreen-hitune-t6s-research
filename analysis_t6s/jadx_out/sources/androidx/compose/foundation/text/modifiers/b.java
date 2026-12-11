package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.B;
import androidx.compose.ui.text.x;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f9275h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutDirection f9276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f9277b;
    public final T.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.font.j f9278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f9279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9280f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9281g = Float.NaN;

    public b(LayoutDirection layoutDirection, B b10, T.b bVar, androidx.compose.ui.text.font.j jVar) {
        this.f9276a = layoutDirection;
        this.f9277b = b10;
        this.c = bVar;
        this.f9278d = jVar;
        this.f9279e = x.k(b10, layoutDirection);
    }

    public final long a(int i3, long j) {
        int iJ;
        float f10 = this.f9281g;
        float f11 = this.f9280f;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            float fB = x.a(c.f9282a, this.f9279e, kotlin.reflect.full.a.b(0, 0, 15), this.c, this.f9278d, null, 1, 96).b();
            float fB2 = x.a(c.f9283b, this.f9279e, kotlin.reflect.full.a.b(0, 0, 15), this.c, this.f9278d, null, 2, 96).b() - fB;
            this.f9281g = fB;
            this.f9280f = fB2;
            f11 = fB2;
            f10 = fB;
        }
        if (i3 != 1) {
            int iX = p078fc.b.X((f11 * (i3 - 1)) + f10);
            iJ = iX >= 0 ? iX : 0;
            int iH = T.a.h(j);
            if (iJ > iH) {
                iJ = iH;
            }
        } else {
            iJ = T.a.j(j);
        }
        return kotlin.reflect.full.a.a(T.a.k(j), T.a.i(j), iJ, T.a.h(j));
    }
}
