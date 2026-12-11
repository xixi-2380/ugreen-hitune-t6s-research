package androidx.compose.material3;

import androidx.compose.animation.AbstractC0398d;
import androidx.compose.animation.InterfaceC0408n;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.InterfaceC0457h;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p285y.AbstractC2198m;
import p285y.AbstractC2201p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class FloatingActionButtonKt$ExtendedFloatingActionButton$6 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ C0593l1 $elevation;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ Function2 $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingActionButtonKt$ExtendedFloatingActionButton$6(Function2 function2, Function2 function3, p051dc.a aVar, androidx.compose.ui.p pVar, boolean z10, androidx.compose.ui.graphics.W w, long j, long j2, C0593l1 c0593l1, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$text = function2;
        this.$icon = function3;
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$expanded = z10;
        this.$shape = w;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$elevation = c0593l1;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$5, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        androidx.compose.ui.p pVar;
        final boolean z10;
        androidx.compose.foundation.interaction.m mVar;
        C0593l1 c0593l1;
        long j;
        long j2;
        androidx.compose.ui.graphics.W w;
        boolean z11;
        final Function2 function2 = this.$text;
        final Function2 function3 = this.$icon;
        p051dc.a aVar = this.$onClick;
        androidx.compose.ui.p pVar2 = this.$modifier;
        boolean z12 = this.$expanded;
        androidx.compose.ui.graphics.W wA = this.$shape;
        long jB = this.$containerColor;
        long jB2 = this.$contentColor;
        C0593l1 c0593l1A = this.$elevation;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i15 = this.$$default;
        float f10 = AbstractC0603n1.f10365a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1387401842);
        if ((i15 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i15 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i11 = i10 | 384;
        } else {
            int i16 = i10;
            if ((iV & 384) == 0) {
                i11 = i16 | (c0691n.h(aVar) ? 256 : 128);
            } else {
                i11 = i16;
            }
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i12 = i11 | 3072;
        } else {
            int i18 = i11;
            if ((iV & 3072) == 0) {
                i12 = i18 | (c0691n.f(pVar2) ? 2048 : 1024);
            } else {
                i12 = i18;
            }
        }
        int i19 = i15 & 16;
        if (i19 != 0) {
            i13 = i12 | 24576;
        } else {
            int i20 = i12;
            if ((iV & 24576) == 0) {
                i13 = i20 | (c0691n.g(z12) ? 16384 : 8192);
            } else {
                i13 = i20;
            }
        }
        if ((iV & 196608) == 0) {
            i13 |= ((i15 & 32) == 0 && c0691n.f(wA)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((iV & 1572864) == 0) {
            i13 |= ((i15 & 64) == 0 && c0691n.e(jB)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i13 |= ((i15 & 128) == 0 && c0691n.e(jB2)) ? 8388608 : 4194304;
        }
        if ((iV & 100663296) == 0) {
            i13 |= ((i15 & 256) == 0 && c0691n.f(c0593l1A)) ? 67108864 : 33554432;
        }
        int i21 = i13;
        int i22 = i15 & 512;
        int i23 = 805306368;
        if (i22 != 0) {
            i14 = i21 | i23;
        } else if ((iV & 805306368) == 0) {
            i23 = c0691n.f(mVar2) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i14 = i21 | i23;
        } else {
            i14 = i21;
        }
        if ((i14 & 306783379) == 306783378 && c0691n.z()) {
            c0691n.N();
            mVar = mVar2;
            c0593l1 = c0593l1A;
            j = jB2;
            j2 = jB;
            w = wA;
            z11 = z12;
            pVar = pVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                androidx.compose.ui.p pVar3 = i17 != 0 ? androidx.compose.ui.m.f11532a : pVar2;
                if (i19 != 0) {
                    z12 = true;
                }
                if ((i15 & 32) != 0) {
                    int i24 = AbstractC0583j1.f10298a;
                    c0691n.U(-536021915);
                    wA = J2.a(AbstractC2198m.f38985a, c0691n);
                    c0691n.q(false);
                    i14 &= -458753;
                }
                if ((i15 & 64) != 0) {
                    jB = AbstractC0583j1.b(c0691n);
                    i14 &= -3670017;
                }
                if ((i15 & 128) != 0) {
                    jB2 = AbstractC0572h0.b(jB, c0691n);
                    i14 &= -29360129;
                }
                if ((i15 & 256) != 0) {
                    c0593l1A = AbstractC0583j1.a(c0691n);
                    i14 &= -234881025;
                }
                if (i22 != 0) {
                    c0691n.U(-2039333397);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
                boolean z13 = z12;
                pVar = pVar3;
                z10 = z13;
            } else {
                c0691n.N();
                if ((i15 & 32) != 0) {
                    i14 &= -458753;
                }
                if ((i15 & 64) != 0) {
                    i14 &= -3670017;
                }
                if ((i15 & 128) != 0) {
                    i14 &= -29360129;
                }
                if ((i15 & 256) != 0) {
                    i14 &= -234881025;
                }
                z10 = z12;
                pVar = pVar2;
            }
            c0691n.r();
            boolean z14 = z10;
            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n, 1172118032, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r15v7, types: [androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$5$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i25) {
                    if ((i25 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    boolean z15 = z10;
                    androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, z15 ? AbstractC0603n1.f10367d : AbstractC2201p.f38994e, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14), z15 ? AbstractC0603n1.f10365a : 0, CropImageView.DEFAULT_ASPECT_RATIO, z15 ? AbstractC0603n1.c : 0, CropImageView.DEFAULT_ASPECT_RATIO, 10);
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    boolean z16 = z10;
                    InterfaceC0457h interfaceC0457h = z16 ? AbstractC0460k.f8723a : AbstractC0460k.f8726e;
                    Function2 function4 = function3;
                    final Function2 function5 = function2;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(interfaceC0457h, hVar, c0691n3);
                    c0691n3.U(-1323940314);
                    int i26 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar2);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function6 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i26))) {
                        androidx.appcompat.widget.d1.v(i26, c0691n3, i26, function6);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    function4.invoke(c0691n3, 0);
                    AbstractC0398d.f(androidx.compose.foundation.layout.f0.f8707a, z16, null, AbstractC0603n1.f10369f, AbstractC0603n1.f10368e, null, androidx.compose.runtime.internal.b.b(c0691n3, 176242764, new p051dc.o() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$5$1$1
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j3, int i27) {
                            AnonymousClass1 anonymousClass1 = new Function1() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$5$1$1.1
                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.semantics.v) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            androidx.compose.ui.m mVar3 = androidx.compose.ui.m.f11532a;
                            androidx.compose.ui.p pVarA = androidx.compose.ui.semantics.n.a(mVar3, anonymousClass1);
                            Function2 function7 = function5;
                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, androidx.compose.ui.b.f11024i, c0691n4);
                            c0691n4.U(-1323940314);
                            int i28 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar3 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarA);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar3);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA2, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M2, C0775g.f11721e);
                            Function2 function8 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i28))) {
                                androidx.appcompat.widget.d1.v(i28, c0691n4, i28, function8);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            AbstractC0451b.d(c0691n4, androidx.compose.foundation.layout.j0.o(mVar3, AbstractC0603n1.f10366b));
                            androidx.appcompat.widget.d1.D(function7, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    }), c0691n3, 1600518, 18);
                    androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                }
            });
            int i25 = i14 >> 6;
            int i26 = i14 >> 9;
            AbstractC0603n1.a(aVar, pVar, wA, jB, jB2, c0593l1A, mVar2, aVarB, c0691n, (i26 & 3670016) | (i25 & 14) | 12582912 | (i25 & 112) | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (i26 & 458752), 0);
            mVar = mVar2;
            c0593l1 = c0593l1A;
            j = jB2;
            j2 = jB;
            w = wA;
            z11 = z14;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new FloatingActionButtonKt$ExtendedFloatingActionButton$6(function2, function3, aVar, pVar, z11, w, j2, j, c0593l1, mVar, iV, i15);
        }
    }
}
