package androidx.compose.material3;

import androidx.compose.animation.core.InterfaceC0391t;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.foundation.layout.InterfaceC0465p;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: renamed from: androidx.compose.material3.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0580i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10273b;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f10275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.animation.core.Y f10276f;

    static {
        float f10 = p285y.a0.k;
        f10272a = f10;
        f10273b = p285y.a0.f38743u;
        float f11 = p285y.a0.f38740r;
        c = f11;
        float f12 = p285y.a0.f38737o;
        f10274d = f12;
        f10275e = (f11 - f10) - ((f12 - f10) / 2);
        f10276f = new androidx.compose.animation.core.Y(100, (InterfaceC0391t) null, 6);
    }

    public static final void a(final InterfaceC0465p interfaceC0465p, final boolean z10, final boolean z11, final C0570g3 c0570g3, final androidx.compose.runtime.Q0 q3, final Function2 function2, final androidx.compose.foundation.interaction.l lVar, androidx.compose.ui.graphics.W w, final float f10, final float f11, final float f12, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        int i12;
        long j;
        float f13;
        final float fFloatValue;
        androidx.compose.ui.i iVar;
        long j2;
        p051dc.a aVar;
        Function2 function3;
        long j3;
        androidx.compose.ui.graphics.W w3;
        long j9;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1968109941);
        if ((i3 & 6) == 0) {
            i11 = (c0691n.f(interfaceC0465p) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i3 & 48) == 0) {
            i11 |= c0691n.g(z10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i11 |= c0691n.g(z11) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i11 |= c0691n.f(c0570g3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i11 |= c0691n.f(q3) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i11 |= c0691n.h(function2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i3 & 1572864) == 0) {
            i11 |= c0691n.f(lVar) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i11 |= c0691n.f(w) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i11 |= c0691n.c(f10) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i11 |= c0691n.c(f11) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        int i13 = i11;
        if ((i10 & 6) == 0) {
            i12 = i10 | (c0691n.c(f12) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i13 & 306783379) == 306783378 && (i12 & 3) == 2 && c0691n.z()) {
            c0691n.N();
            w3 = w;
        } else {
            if (z11) {
                j = z10 ? c0570g3.f10238b : c0570g3.f10241f;
            } else {
                j = z10 ? c0570g3.j : c0570g3.f10247n;
            }
            InterfaceC0662b0 interfaceC0662b0C = androidx.compose.foundation.interaction.h.c(lVar, c0691n, (i13 >> 18) & 14);
            androidx.compose.runtime.R0 r3 = AbstractC0801d0.f11932e;
            float fC0 = ((T.b) c0691n.k(r3)).c0(((Number) q3.getValue()).floatValue());
            if (((Boolean) interfaceC0662b0C.getValue()).booleanValue()) {
                f13 = p285y.a0.f38733i;
            } else {
                f13 = (((fC0 - f11) / (f12 - f11)) * (f10272a - f10)) + f10;
            }
            c0691n.U(-993794132);
            if (((Boolean) interfaceC0662b0C.getValue()).booleanValue()) {
                fFloatValue = ((T.b) c0691n.k(r3)).k0(z10 ? f10275e - p285y.a0.f38738p : p285y.a0.f38738p);
            } else {
                fFloatValue = ((Number) q3.getValue()).floatValue();
            }
            c0691n.q(false);
            androidx.compose.ui.graphics.W wA = J2.a(p285y.a0.f38739q, c0691n);
            androidx.compose.ui.i iVar2 = androidx.compose.ui.b.f11019d;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.j0.o(interfaceC0465p.b(mVar, iVar2), c), f10274d);
            float f14 = p285y.a0.f38738p;
            if (z11) {
                iVar = iVar2;
                j2 = z10 ? c0570g3.c : c0570g3.f10242g;
            } else {
                iVar = iVar2;
                j2 = z10 ? c0570g3.k : c0570g3.f10248o;
            }
            androidx.compose.ui.p pVarC2 = AbstractC0446i.c(pVarC.f0(new BorderModifierNodeElement(f14, new androidx.compose.ui.graphics.Y(j2), wA)), j, wA);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            int i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar2 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar2);
            } else {
                c0691n.g0();
            }
            Function2 function4 = C0775g.f11722f;
            C0663c.R(c0691n, hC, function4);
            Function2 function5 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function5);
            Function2 function6 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            if (z11) {
                aVar = aVar2;
                function3 = function4;
                j3 = z10 ? c0570g3.f10237a : c0570g3.f10240e;
            } else {
                aVar = aVar2;
                function3 = function4;
                j3 = z10 ? c0570g3.f10244i : c0570g3.f10246m;
            }
            androidx.compose.ui.p pVarB = C0466q.f8750b.b(mVar, androidx.compose.ui.b.c);
            c0691n.U(1420969929);
            boolean zC = c0691n.c(fFloatValue);
            Object objJ = c0691n.J();
            if (zC || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.material3.SwitchKt$SwitchImpl$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new T.i(m258invokeBjo55l4((T.b) obj));
                    }

                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                    public final long m258invokeBjo55l4(T.b bVar) {
                        return ve.a.k(p078fc.b.X(fFloatValue), 0);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarK = AbstractC0451b.k(pVarB, (Function1) objJ);
            androidx.compose.material.ripple.d dVarA = androidx.compose.material.ripple.m.a(false, p285y.a0.f38736n / 2, 0L, c0691n, 54, 4);
            c0691n = c0691n;
            androidx.compose.ui.p pVarH = androidx.compose.foundation.layout.j0.h(androidx.compose.foundation.Q.a(pVarK, lVar, dVarA), f13);
            w3 = w;
            androidx.compose.ui.p pVarC3 = AbstractC0446i.c(pVarH, j3, w3);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarC3);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC2, function3);
            C0663c.R(c0691n, interfaceC0688l0M2, function5);
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                androidx.appcompat.widget.d1.v(i15, c0691n, i15, function6);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
            c0691n.U(1420970455);
            if (function2 != null) {
                if (z11) {
                    j9 = z10 ? c0570g3.f10239d : c0570g3.f10243h;
                } else {
                    j9 = z10 ? c0570g3.f10245l : c0570g3.f10249p;
                }
                C0663c.a(androidx.compose.foundation.text.o.f(j9, AbstractC0640v0.f10525a), function2, c0691n, ((i13 >> 12) & 112) | 8);
            }
            androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
            androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final androidx.compose.ui.graphics.W w10 = w3;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SwitchKt$SwitchImpl$2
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
                    AbstractC0580i3.a(interfaceC0465p, z10, z11, c0570g3, q3, function2, lVar, w10, f10, f11, f12, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10));
                }
            };
        }
    }
}
