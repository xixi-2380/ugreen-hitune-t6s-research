package androidx.compose.foundation.text2.input.internal;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0373a;
import androidx.compose.foundation.U;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.k0;
import androidx.compose.foundation.text.selection.S;
import androidx.compose.foundation.text.selection.T;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.Y;
import androidx.compose.ui.layout.G;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.node.InterfaceC0782n;
import androidx.compose.ui.node.InterfaceC0788u;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends AbstractC0779k implements InterfaceC0788u, InterfaceC0781m, InterfaceC0777i, InterfaceC0782n, l0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.selection.f f9617B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9618p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A f9619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C f9620r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.compose.foundation.text2.input.internal.selection.l f9621s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AbstractC0734q f9622t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9623u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public k0 f9624v;
    public Orientation w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public x0 f9625y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.compose.ui.text.A f9626z;
    public final C0373a x = AbstractC0374b.a(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public F.d f9616A = new F.d(-1.0f, -1.0f, -1.0f, -1.0f);

    public p(boolean z10, A a2, C c, androidx.compose.foundation.text2.input.internal.selection.l lVar, AbstractC0734q abstractC0734q, boolean z11, k0 k0Var, Orientation orientation) {
        this.f9618p = z10;
        this.f9619q = a2;
        this.f9620r = c;
        this.f9621s = lVar;
        this.f9622t = abstractC0734q;
        this.f9623u = z11;
        this.f9624v = k0Var;
        this.w = orientation;
        androidx.compose.foundation.text2.input.internal.selection.f hVar = U.a() ? new androidx.compose.foundation.text2.input.internal.selection.h(this.f9620r, this.f9621s, this.f9619q, this.f9618p) : new androidx.compose.foundation.text2.input.internal.selection.a();
        M0(hVar);
        this.f9617B = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    public static final int O0(p pVar, long j) {
        long j2;
        androidx.compose.ui.text.A a2 = pVar.f9626z;
        if (a2 != null) {
            int i3 = androidx.compose.ui.text.A.c;
            int i10 = (int) (j & 4294967295L);
            long j3 = a2.f12168a;
            if (i10 != ((int) (j3 & 4294967295L))) {
                int i11 = androidx.compose.ui.text.A.c;
                j2 = j & 4294967295L;
            } else {
                if (((int) (j >> 32)) == ((int) (j3 >> 32))) {
                    return -1;
                }
                j2 = j >> 32;
            }
        } else {
            int i12 = androidx.compose.ui.text.A.c;
            j2 = j & 4294967295L;
        }
        return (int) j2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    public static final void P0(p pVar, F.d dVar, int i3, int i10) {
        float f10;
        pVar.f9624v.f(i10 - i3);
        if (!pVar.Q0() || dVar == null) {
            return;
        }
        float f11 = dVar.f1556b;
        float f12 = dVar.f1555a;
        F.d dVar2 = pVar.f9616A;
        if (f12 == dVar2.f1555a && f11 == dVar2.f1556b) {
            return;
        }
        boolean z10 = pVar.w == Orientation.Vertical;
        if (!z10) {
            f11 = f12;
        }
        float f13 = z10 ? dVar.f1557d : dVar.c;
        int iK = pVar.f9624v.f8585a.k();
        float f14 = iK + i3;
        if (f13 > f14) {
            f10 = f13 - f14;
        } else {
            float f15 = iK;
            if (f11 >= f15 || f13 - f11 <= i3) {
                f10 = (f11 >= f15 || f13 - f11 > ((float) i3)) ? CropImageView.DEFAULT_ASPECT_RATIO : f11 - f15;
            } else {
                f10 = f13 - f14;
            }
        }
        pVar.f9616A = dVar;
        D.A(pVar.B0(), null, CoroutineStart.UNDISPATCHED, new TextFieldCoreModifierNode$updateScrollState$1(pVar, f10, null), 1);
    }

    public final boolean Q0() {
        if (!this.f9623u || !this.f9618p) {
            return false;
        }
        AbstractC0734q abstractC0734q = this.f9622t;
        androidx.compose.animation.core.B b10 = o.f9614a;
        return ((abstractC0734q instanceof Y) && ((Y) abstractC0734q).f11159a == C0737u.f11263f) ? false : true;
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(androidx.compose.ui.node.D d10) throws Throwable {
        G.b bVar = d10.f11578a;
        d10.a();
        androidx.compose.foundation.text2.input.i iVarC = this.f9620r.c();
        androidx.compose.ui.text.z zVarB = this.f9619q.b();
        if (zVarB == null) {
            return;
        }
        androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarC;
        if (androidx.compose.ui.text.A.c(jVar.f9709b)) {
            androidx.compose.ui.text.x.j(bVar.f2093b.B0(), zVarB);
            C0373a c0373a = this.x;
            if (((Number) c0373a.d()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO && Q0()) {
                float fO = p000a.a.o(((Number) c0373a.d()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                if (fO != CropImageView.DEFAULT_ASPECT_RATIO) {
                    F.d dVarL = this.f9621s.l();
                    G.e.D(d10, this.f9622t, p000a.a.b((dVarL.g() / 2.0f) + dVarL.f1555a, dVarL.f1556b), dVarL.b(), dVarL.g(), fO, 432);
                }
            }
        } else {
            long j = jVar.f9709b;
            int iF = androidx.compose.ui.text.A.f(j);
            int iE = androidx.compose.ui.text.A.e(j);
            if (iF != iE) {
                G.e.s0(d10, zVarB.n(iF, iE), ((S) E.o(this, T.f9434a)).f9433b, CropImageView.DEFAULT_ASPECT_RATIO, null, 60);
            }
            androidx.compose.ui.text.x.j(bVar.f2093b.B0(), zVarB);
        }
        this.f9617B.k(d10);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(final J j, G g3, long j2) {
        if (this.w == Orientation.Vertical) {
            final V vC = g3.C(T.a.b(0, j2, 0, 0, Integer.MAX_VALUE, 7));
            final int iMin = Math.min(vC.f11484b, T.a.h(j2));
            return j.S(vC.f11483a, iMin, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$measureVerticalScroll$1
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
                    F.d dVarA;
                    long j3 = ((androidx.compose.foundation.text2.input.j) this.this$0.f9620r.c()).f9709b;
                    int iO0 = p.O0(this.this$0, j3);
                    if (iO0 >= 0) {
                        dVarA = o.a(j, iO0, this.this$0.f9619q.b(), j.getLayoutDirection() == LayoutDirection.Rtl, vC.f11483a);
                    } else {
                        dVarA = null;
                    }
                    p.P0(this.this$0, dVarA, iMin, vC.f11484b);
                    p pVar = this.this$0;
                    if (pVar.f9618p) {
                        pVar.f9626z = new androidx.compose.ui.text.A(j3);
                    }
                    androidx.compose.ui.layout.U.g(u3, vC, 0, -this.this$0.f9624v.f8585a.k());
                }
            });
        }
        final V vC2 = g3.C(g3.B(T.a.h(j2)) < T.a.i(j2) ? j2 : T.a.b(0, j2, Integer.MAX_VALUE, 0, 0, 13));
        final int iMin2 = Math.min(vC2.f11483a, T.a.i(j2));
        return j.S(iMin2, vC2.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$measureHorizontalScroll$1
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
                F.d dVarA;
                long j3 = ((androidx.compose.foundation.text2.input.j) this.this$0.f9620r.c()).f9709b;
                int iO0 = p.O0(this.this$0, j3);
                if (iO0 >= 0) {
                    dVarA = o.a(j, iO0, this.this$0.f9619q.b(), j.getLayoutDirection() == LayoutDirection.Rtl, vC2.f11483a);
                } else {
                    dVarA = null;
                }
                p.P0(this.this$0, dVarA, iMin2, vC2.f11483a);
                p pVar = this.this$0;
                if (pVar.f9618p) {
                    pVar.f9626z = new androidx.compose.ui.text.A(j3);
                }
                androidx.compose.ui.layout.U.g(u3, vC2, -this.this$0.f9624v.f8585a.k(), 0);
            }
        });
    }

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(androidx.compose.ui.node.Y y6) {
        this.f9619q.f9553e.setValue(y6);
        this.f9617B.u(y6);
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        this.f9617B.w0(vVar);
    }
}
