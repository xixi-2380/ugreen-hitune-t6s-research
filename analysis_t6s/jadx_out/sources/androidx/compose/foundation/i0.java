package androidx.compose.foundation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends g0 {
    @Override // androidx.compose.foundation.g0, androidx.compose.foundation.e0
    public final void a(long j, long j2, float f10) {
        if (!Float.isNaN(f10)) {
            this.f8427a.setZoom(f10);
        }
        if (p000a.a.Y(j2)) {
            this.f8427a.show(F.c.d(j), F.c.e(j), F.c.d(j2), F.c.e(j2));
        } else {
            this.f8427a.show(F.c.d(j), F.c.e(j));
        }
    }
}
