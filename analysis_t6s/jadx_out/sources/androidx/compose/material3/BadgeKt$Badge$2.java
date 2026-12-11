package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2187b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BadgeKt$Badge$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ androidx.compose.ui.p $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeKt$Badge$2(androidx.compose.ui.p pVar, long j, long j2, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.compose.material3.BadgeKt$Badge$1$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.graphics.W wA;
        long j;
        long j2;
        androidx.compose.ui.p pVar = this.$modifier;
        long jD = this.$containerColor;
        long jB = this.$contentColor;
        final p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = AbstractC0639v.f10522a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1298144073);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i11 & 2) == 0 && c0691n.e(jD)) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n.e(jB)) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(oVar) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
            j2 = jB;
        } else {
            c0691n.P();
            int i14 = iV & 1;
            androidx.compose.ui.p pVarP = androidx.compose.ui.m.f11532a;
            if (i14 == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = pVarP;
                }
                if ((i11 & 2) != 0) {
                    c0691n.U(-867931977);
                    jD = AbstractC0572h0.d(AbstractC2187b.f38745a, c0691n);
                    c0691n.q(false);
                    i10 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n);
                    i10 &= -897;
                }
                if (i13 != 0) {
                    oVar = null;
                }
            } else {
                c0691n.N();
                if ((i11 & 2) != 0) {
                    i10 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
            }
            c0691n.r();
            float f11 = oVar != null ? AbstractC2187b.f38747d : AbstractC2187b.f38749f;
            if (oVar != null) {
                c0691n.U(1947277315);
                wA = J2.a(AbstractC2187b.c, c0691n);
                c0691n.q(false);
            } else {
                c0691n.U(1947277365);
                wA = J2.a(AbstractC2187b.f38748e, c0691n);
                c0691n.q(false);
            }
            androidx.compose.ui.p pVarB = androidx.compose.ui.draw.f.b(AbstractC0446i.c(androidx.compose.foundation.layout.j0.a(pVar, f11, f11), jD, wA), wA);
            if (oVar != null) {
                pVarP = AbstractC0451b.p(pVarP, AbstractC0639v.f10522a, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            }
            androidx.compose.ui.p pVarF0 = pVarB.f0(pVarP);
            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
            C0455f c0455f = AbstractC0460k.f8726e;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0455f, hVar, c0691n);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            c0691n.U(1947277962);
            if (oVar != null) {
                androidx.compose.ui.text.B bA = Q3.a((O3) c0691n.k(Q3.f9996a), AbstractC2187b.f38746b);
                final androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.f8707a;
                j = jB;
                AbstractC0581j.n(j, bA, androidx.compose.runtime.internal.b.b(c0691n, 719214594, new Function2() { // from class: androidx.compose.material3.BadgeKt$Badge$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                        if ((i16 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        oVar.invoke(f0Var, interfaceC0683j2, 0);
                    }
                }), c0691n, ((i10 >> 6) & 14) | 384);
            } else {
                j = jB;
            }
            androidx.appcompat.widget.d1.A(c0691n, r11, r11, true, r11);
            c0691n.q(false);
            j2 = j;
        }
        androidx.compose.ui.p pVar2 = pVar;
        long j3 = jD;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BadgeKt$Badge$2(pVar2, j3, j2, oVar, iV, i11);
        }
    }
}
