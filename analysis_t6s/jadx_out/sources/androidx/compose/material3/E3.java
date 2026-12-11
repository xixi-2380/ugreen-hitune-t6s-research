package androidx.compose.material3;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E3 implements androidx.compose.ui.window.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9858a;

    public E3(int i3) {
        this.f9858a = i3;
    }

    @Override // androidx.compose.ui.window.r
    public final long a(T.j jVar, long j, LayoutDirection layoutDirection, long j2) {
        int iA = ((jVar.a() - ((int) (j2 >> 32))) / 2) + jVar.f4793a;
        int i3 = jVar.f4794b - ((int) (j2 & 4294967295L));
        int i10 = this.f9858a;
        int i11 = i3 - i10;
        if (i11 < 0) {
            i11 = jVar.f4795d + i10;
        }
        return ve.a.k(iA, i11);
    }
}
