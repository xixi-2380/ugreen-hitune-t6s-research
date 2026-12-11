package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2198m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class FloatingActionButtonKt$ExtendedFloatingActionButton$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ C0593l1 $elevation;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingActionButtonKt$ExtendedFloatingActionButton$3(p051dc.a aVar, androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, long j, long j2, C0593l1 c0593l1, androidx.compose.foundation.interaction.m mVar, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$shape = w;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$elevation = c0593l1;
        this.$interactionSource = mVar;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        p051dc.a aVar;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.p pVar = this.$modifier;
        androidx.compose.ui.graphics.W wA = this.$shape;
        long jB = this.$containerColor;
        long jB2 = this.$contentColor;
        C0593l1 c0593l1A = this.$elevation;
        androidx.compose.foundation.interaction.m mVar = this.$interactionSource;
        final p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f10 = AbstractC0603n1.f10365a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-326283107);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(aVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i12 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i12 & 4) == 0 && c0691n.f(wA)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i12 & 8) == 0 && c0691n.e(jB)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i12 & 16) == 0 && c0691n.e(jB2)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i12 & 32) == 0 && c0691n.f(c0593l1A)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i14 = i12 & 64;
        int i15 = 1572864;
        if (i14 != 0) {
            i10 |= i15;
        } else if ((iV & 1572864) == 0) {
            i15 = c0691n.f(mVar) ? 1048576 : 524288;
            i10 |= i15;
        }
        if ((i12 & 128) != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n.h(oVar) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n.z()) {
            c0691n.N();
            aVar = aVar2;
            i11 = i12;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if ((i12 & 4) != 0) {
                    int i16 = AbstractC0583j1.f10298a;
                    c0691n.U(-536021915);
                    wA = J2.a(AbstractC2198m.f38985a, c0691n);
                    c0691n.q(false);
                    i10 &= -897;
                }
                if ((i12 & 8) != 0) {
                    jB = AbstractC0583j1.b(c0691n);
                    i10 &= -7169;
                }
                if ((i12 & 16) != 0) {
                    jB2 = AbstractC0572h0.b(jB, c0691n);
                    i10 &= -57345;
                }
                if ((i12 & 32) != 0) {
                    c0593l1A = AbstractC0583j1.a(c0691n);
                    i10 &= -458753;
                }
                if (i14 != 0) {
                    c0691n.U(-2039336939);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
            } else {
                c0691n.N();
                if ((i12 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i12 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i12 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i12 & 32) != 0) {
                    i10 &= -458753;
                }
            }
            c0691n.r();
            i11 = i12;
            aVar = aVar2;
            AbstractC0603n1.a(aVar, pVar, wA, jB, jB2, c0593l1A, mVar, androidx.compose.runtime.internal.b.b(c0691n, 398457247, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                    if ((i17 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarP = AbstractC0451b.p(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0603n1.f10367d, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14), AbstractC0603n1.c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                    C0455f c0455f = AbstractC0460k.f8726e;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0455f, hVar, c0691n3);
                    c0691n3.U(-1323940314);
                    int i18 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar3 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarP);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar3);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i18))) {
                        androidx.appcompat.widget.d1.v(i18, c0691n3, i18, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n3, 6);
                    c0691n3.q(false);
                    androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                }
            }), c0691n, (i10 & 3670016) | (i10 & 14) | 12582912 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10), 0);
        }
        androidx.compose.foundation.interaction.m mVar2 = mVar;
        C0593l1 c0593l1 = c0593l1A;
        long j = jB2;
        long j2 = jB;
        androidx.compose.ui.graphics.W w = wA;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new FloatingActionButtonKt$ExtendedFloatingActionButton$3(aVar, pVar2, w, j2, j, c0593l1, mVar2, oVar, iV, i11);
        }
    }
}
