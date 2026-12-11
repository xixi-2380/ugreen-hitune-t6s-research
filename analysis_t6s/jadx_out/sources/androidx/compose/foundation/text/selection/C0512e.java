package androidx.compose.foundation.text.selection;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0512e implements androidx.compose.ui.window.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandleReferencePoint f9442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0517j f9443b;
    public long c;

    public C0512e(HandleReferencePoint handleReferencePoint, InterfaceC0517j interfaceC0517j) {
        this.f9442a = handleReferencePoint;
        this.f9443b = interfaceC0517j;
        int i3 = F.c.f1552e;
        this.c = F.c.f1550b;
    }

    @Override // androidx.compose.ui.window.r
    public final long a(T.j jVar, long j, LayoutDirection layoutDirection, long j2) {
        int i3;
        long jA = this.f9443b.a();
        if (!p000a.a.Y(jA)) {
            jA = this.c;
        }
        this.c = jA;
        int i10 = AbstractC0511d.f9441a[this.f9442a.ordinal()];
        if (i10 == 1) {
            i3 = 0;
        } else if (i10 == 2) {
            i3 = ((int) (j2 >> 32)) / 2;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = (int) (j2 >> 32);
        }
        long jK = ve.a.k(p078fc.b.X(F.c.d(jA)), p078fc.b.X(F.c.e(jA)));
        int i11 = jVar.f4793a;
        int i12 = T.i.c;
        return ve.a.k((i11 + ((int) (jK >> 32))) - i3, jVar.f4794b + ((int) (jK & 4294967295L)));
    }
}
