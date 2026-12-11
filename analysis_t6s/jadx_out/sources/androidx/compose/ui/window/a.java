package androidx.compose.ui.window;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.e f12505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12506b;

    public a(androidx.compose.ui.e eVar, long j) {
        this.f12505a = eVar;
        this.f12506b = j;
    }

    @Override // androidx.compose.ui.window.r
    public final long a(T.j jVar, long j, LayoutDirection layoutDirection, long j2) {
        int iA = jVar.a();
        int i3 = jVar.f4795d;
        int i10 = jVar.f4794b;
        long jA = F0.a.a(iA, i3 - i10);
        androidx.compose.ui.i iVar = (androidx.compose.ui.i) this.f12505a;
        long jA2 = iVar.a(0L, jA, layoutDirection);
        long jA3 = iVar.a(0L, j2, layoutDirection);
        int i11 = T.i.c;
        long jK = ve.a.k(-((int) (jA3 >> 32)), -((int) (jA3 & 4294967295L)));
        long j3 = this.f12506b;
        long jK2 = ve.a.k(((int) (j3 >> 32)) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1), (int) (j3 & 4294967295L));
        long jK3 = ve.a.k(jVar.f4793a, i10);
        long jK4 = ve.a.k(((int) (jK3 >> 32)) + ((int) (jA2 >> 32)), ((int) (jK3 & 4294967295L)) + ((int) (jA2 & 4294967295L)));
        long jK5 = ve.a.k(((int) (jK4 >> 32)) + ((int) (jK >> 32)), ((int) (jK4 & 4294967295L)) + ((int) (jK & 4294967295L)));
        return ve.a.k(((int) (jK5 >> 32)) + ((int) (jK2 >> 32)), ((int) (jK5 & 4294967295L)) + ((int) (jK2 & 4294967295L)));
    }
}
