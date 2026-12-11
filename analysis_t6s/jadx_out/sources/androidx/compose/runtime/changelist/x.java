package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0671d;
import androidx.compose.runtime.v0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends C {
    public static final x c = new x(1, 0, 2);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        int iD = d10.d(0);
        int iO = b10.o();
        int i3 = b10.f10622u;
        int iD2 = b10.D(b10.p(i3), b10.f10606b);
        int iF = b10.f(b10.p(i3 + 1), b10.f10606b);
        for (int iMax = Math.max(iD2, iF - iD); iMax < iF; iMax++) {
            Object obj = b10.c[b10.g(iMax)];
            if (obj instanceof v0) {
                rVar.d(iO - iMax, ((v0) obj).f10988a, -1, -1);
            } else if (obj instanceof C0699r0) {
                ((C0699r0) obj).d();
            }
        }
        C0663c.P(iD > 0);
        int i10 = b10.f10622u;
        int iD3 = b10.D(b10.p(i10), b10.f10606b);
        int iF2 = b10.f(b10.p(i10 + 1), b10.f10606b) - iD;
        C0663c.P(iF2 >= iD3);
        b10.B(iF2, iD, i10);
        int i11 = b10.f10612i;
        if (i11 >= iD3) {
            b10.f10612i = i11 - iD;
        }
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String b(int i3) {
        return i3 == 0 ? "count" : super.b(i3);
    }
}
