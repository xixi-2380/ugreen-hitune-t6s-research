package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.AbstractC0744a;
import androidx.compose.ui.layout.C0753j;
import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0452c extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AbstractC0744a f8694n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8695o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8696p;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        long j3;
        long jB;
        final AbstractC0744a abstractC0744a = this.f8694n;
        final float f10 = this.f8695o;
        float f11 = this.f8696p;
        boolean z10 = abstractC0744a instanceof C0753j;
        if (z10) {
            j3 = j2;
            jB = T.a.b(0, j3, 0, 0, 0, 11);
        } else {
            j3 = j2;
            jB = T.a.b(0, j3, 0, 0, 0, 14);
        }
        final androidx.compose.ui.layout.V vC = g3.C(jB);
        int iP = vC.P(abstractC0744a);
        if (iP == Integer.MIN_VALUE) {
            iP = 0;
        }
        int i3 = z10 ? vC.f11484b : vC.f11483a;
        int iH = (z10 ? T.a.h(j3) : T.a.i(j3)) - i3;
        final int iP2 = p000a.a.p((!T.e.a(f10, Float.NaN) ? j.L(f10) : 0) - iP, 0, iH);
        final int iP3 = p000a.a.p(((!T.e.a(f11, Float.NaN) ? j.L(f11) : 0) - i3) + iP, 0, iH - iP2);
        final int iMax = z10 ? vC.f11483a : Math.max(vC.f11483a + iP2 + iP3, T.a.k(j3));
        final int iMax2 = z10 ? Math.max(vC.f11484b + iP2 + iP3, T.a.j(j3)) : vC.f11484b;
        return j.S(iMax, iMax2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$alignmentLineOffsetMeasure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                int i10;
                int i11 = 0;
                if (abstractC0744a instanceof C0753j) {
                    i10 = 0;
                } else {
                    i10 = !T.e.a(f10, Float.NaN) ? iP2 : (iMax - iP3) - vC.f11483a;
                }
                if (abstractC0744a instanceof C0753j) {
                    i11 = !T.e.a(f10, Float.NaN) ? iP2 : (iMax2 - iP3) - vC.f11484b;
                }
                androidx.compose.ui.layout.U.g(u3, vC, i10, i11);
            }
        });
    }
}
