package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0661b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0671d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends C {
    public static final p c = new p(1, 0, 2);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) throws Throwable {
        C0661b c0661b;
        int iC;
        int iD = d10.d(0);
        Throwable th = null;
        if (b10.f10615n != 0) {
            C0663c.u("Cannot move a group while inserting");
            throw null;
        }
        if (iD < 0) {
            C0663c.u("Parameter offset is out of bounds");
            throw null;
        }
        if (iD == 0) {
            return;
        }
        int i3 = b10.f10620s;
        int i10 = b10.f10622u;
        int i11 = b10.f10621t;
        int i12 = i3;
        while (iD > 0) {
            i12 += b10.f10606b[(b10.p(i12) * 5) + 3];
            if (i12 > i11) {
                C0663c.u("Parameter offset is out of bounds");
                throw null;
            }
            iD--;
        }
        int i13 = b10.f10606b[(b10.p(i12) * 5) + 3];
        int iF = b10.f(b10.p(b10.f10620s), b10.f10606b);
        int iF2 = b10.f(b10.p(i12), b10.f10606b);
        int i14 = i12 + i13;
        int iF3 = b10.f(b10.p(i14), b10.f10606b);
        int i15 = iF3 - iF2;
        b10.s(i15, Math.max(b10.f10620s - 1, 0));
        b10.r(i13);
        int[] iArr = b10.f10606b;
        int iP = b10.p(i14) * 5;
        kotlin.collections.p.f0(b10.p(i3) * 5, iP, iArr, iArr, (i13 * 5) + iP);
        if (i15 > 0) {
            Object[] objArr = b10.c;
            kotlin.collections.p.i0(objArr, iF, objArr, b10.g(iF2 + i15), b10.g(iF3 + i15));
        }
        int i16 = iF2 + i15;
        int i17 = i16 - iF;
        int i18 = b10.k;
        int i19 = b10.f10613l;
        int length = b10.c.length;
        int i20 = b10.f10614m;
        int i21 = i3 + i13;
        int i22 = i3;
        while (i22 < i21) {
            Throwable th2 = th;
            int iP2 = b10.p(i22);
            int i23 = i22;
            int i24 = i17;
            iArr[(iP2 * 5) + 4] = B0.h(B0.h(b10.f(iP2, iArr) - i17, i20 < iP2 ? 0 : i18, i19, length), b10.k, b10.f10613l, b10.c.length);
            i22 = i23 + 1;
            th = th2;
            i17 = i24;
            i18 = i18;
        }
        Throwable th3 = th;
        int i25 = i14 + i13;
        int iN = b10.n();
        int iN2 = C0663c.n(b10.f10607d, i14, iN);
        ArrayList arrayList = new ArrayList();
        if (iN2 >= 0) {
            while (iN2 < b10.f10607d.size() && (iC = b10.c((c0661b = (C0661b) b10.f10607d.get(iN2)))) >= i14 && iC < i25) {
                arrayList.add(c0661b);
                b10.f10607d.remove(iN2);
            }
        }
        int i26 = i3 - i14;
        int size = arrayList.size();
        for (int i27 = 0; i27 < size; i27++) {
            C0661b c0661b2 = (C0661b) arrayList.get(i27);
            int iC2 = b10.c(c0661b2) + i26;
            if (iC2 >= b10.f10610g) {
                c0661b2.f10676a = -(iN - iC2);
            } else {
                c0661b2.f10676a = iC2;
            }
            b10.f10607d.add(C0663c.n(b10.f10607d, iC2, iN), c0661b2);
        }
        if (b10.A(i14, i13)) {
            C0663c.u("Unexpectedly removed anchors");
            throw th3;
        }
        b10.l(i10, b10.f10621t, i3);
        if (i15 > 0) {
            b10.B(i16, i15, i14 - 1);
        }
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String b(int i3) {
        return i3 == 0 ? "offset" : super.b(i3);
    }
}
