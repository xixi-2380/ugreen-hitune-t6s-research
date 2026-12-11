package androidx.compose.material3;

import androidx.compose.animation.core.InterfaceC0391t;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0470v;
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
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0559e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10150a = 400;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10151b = 240;
    public static final androidx.compose.animation.core.Y c = new androidx.compose.animation.core.Y(256, (InterfaceC0391t) null, 6);

    /* JADX WARN: Code duplicated, block: B:102:0x0118  */
    /* JADX WARN: Code duplicated, block: B:105:0x0122  */
    /* JADX WARN: Code duplicated, block: B:107:0x0129  */
    /* JADX WARN: Code duplicated, block: B:111:0x017a  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104 A[PHI: r2 r4 r6 r7 r11
  0x0104: PHI (r2v28 int) = (r2v21 int), (r2v29 int), (r2v30 int) binds: [B:106:0x0127, B:93:0x0101, B:94:0x0103] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r4v7 androidx.compose.ui.p) = (r4v3 androidx.compose.ui.p), (r4v2 androidx.compose.ui.p), (r4v2 androidx.compose.ui.p) binds: [B:106:0x0127, B:93:0x0101, B:94:0x0103] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r6v7 androidx.compose.ui.graphics.W) = (r6v3 androidx.compose.ui.graphics.W), (r6v2 androidx.compose.ui.graphics.W), (r6v2 androidx.compose.ui.graphics.W) binds: [B:106:0x0127, B:93:0x0101, B:94:0x0103] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r7v10 long) = (r7v7 long), (r7v6 long), (r7v6 long) binds: [B:106:0x0127, B:93:0x0101, B:94:0x0103] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r11v6 long) = (r11v3 long), (r11v2 long), (r11v2 long) binds: [B:106:0x0127, B:93:0x0101, B:94:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x010c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0111  */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1, kotlin.jvm.internal.Lambda] */
    public static final void a(final androidx.compose.foundation.layout.q0 q0Var, androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, long j, long j2, float f10, final p051dc.o oVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        androidx.compose.ui.p pVar2;
        int i12;
        androidx.compose.ui.graphics.W w3;
        int i13;
        long jA;
        long jB;
        int i14;
        float f11;
        int i15;
        int i16;
        float f12;
        long j3;
        long j9;
        androidx.compose.ui.graphics.W w10;
        C0691n c0691n;
        final androidx.compose.ui.p pVar3;
        final androidx.compose.ui.graphics.W w11;
        final long j10;
        final long j11;
        final float f13;
        C0699r0 c0699r0S;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(175072821);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n2.f(q0Var) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i17 = i10 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n2.f(pVar2) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i3 & 384) == 0) {
                    w3 = w;
                    if (c0691n2.f(w3)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i3 & 3072) == 0) {
                    if ((i10 & 8) == 0) {
                        jA = j;
                        int i18 = c0691n2.e(jA) ? 2048 : 1024;
                        i11 |= i18;
                    } else {
                        jA = j;
                    }
                    i11 |= i18;
                } else {
                    jA = j;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        jB = j2;
                        int i19 = c0691n2.e(jB) ? 16384 : 8192;
                        i11 |= i19;
                    } else {
                        jB = j2;
                    }
                    i11 |= i19;
                } else {
                    jB = j2;
                }
                i14 = i10 & 32;
                if (i14 != 0) {
                    if ((196608 & i3) == 0) {
                        f11 = f10;
                        if (c0691n2.c(f11)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 64) != 0) {
                        i11 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (c0691n2.h(oVar)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((599187 & i11) == 599186 || !c0691n2.z()) {
                        c0691n2.P();
                        if ((i3 & 1) != 0 || c0691n2.y()) {
                            if (i17 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            }
                            if (i12 != 0) {
                                w3 = androidx.compose.ui.graphics.C.f11108a;
                            }
                            if ((i10 & 8) != 0) {
                                jA = U0.a(c0691n2);
                                i11 &= -7169;
                            }
                            if ((i10 & 16) != 0) {
                                jB = AbstractC0572h0.b(jA, c0691n2);
                                i11 &= -57345;
                            }
                            if (i14 != 0) {
                                f12 = U0.f10023b;
                                j3 = jA;
                                j9 = jB;
                                w10 = w3;
                            }
                            c0691n2.r();
                            int i20 = i11 >> 3;
                            c0691n = c0691n2;
                            AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i21) {
                                    if ((i21 & 3) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                                    p051dc.o oVar2 = oVar;
                                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                    c0691n4.U(-483455358);
                                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                    c0691n4.U(-1323940314);
                                    int i22 = c0691n4.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                                    c0691n4.X();
                                    if (c0691n4.f10797O) {
                                        c0691n4.l(aVar);
                                    } else {
                                        c0691n4.g0();
                                    }
                                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function2 = C0775g.f11723g;
                                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i22))) {
                                        androidx.appcompat.widget.d1.v(i22, c0691n4, i22, function2);
                                    }
                                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                    oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                                    c0691n4.q(false);
                                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                                }
                            }), c0691n, (i20 & 112) | 12582912 | (i20 & 896) | (i20 & 7168) | (i20 & 57344), 96);
                            pVar3 = pVar2;
                            w11 = w10;
                            j10 = j3;
                            j11 = j9;
                            f13 = f12;
                        } else {
                            c0691n2.N();
                            if ((i10 & 8) != 0) {
                                i11 &= -7169;
                            }
                            if ((i10 & 16) != 0) {
                                i11 &= -57345;
                            }
                        }
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                        c0691n2.r();
                        int i21 = i11 >> 3;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                                if ((i22 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i23 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function2 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i23))) {
                                    androidx.appcompat.widget.d1.v(i23, c0691n4, i23, function2);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        }), c0691n, (i21 & 112) | 12582912 | (i21 & 896) | (i21 & 7168) | (i21 & 57344), 96);
                        pVar3 = pVar2;
                        w11 = w10;
                        j10 = j3;
                        j11 = j9;
                        f13 = f12;
                    } else {
                        c0691n2.N();
                        c0691n = c0691n2;
                        pVar3 = pVar2;
                        w11 = w3;
                        j10 = jA;
                        j11 = jB;
                        f13 = f11;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                                AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 196608;
                f11 = f10;
                if ((i10 & 64) != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.h(oVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((599187 & i11) == 599186) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    } else {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    }
                    c0691n2.r();
                    int i22 = i11 >> 3;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                            if ((i23 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i24 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i24))) {
                                androidx.appcompat.widget.d1.v(i24, c0691n4, i24, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    }), c0691n, (i22 & 112) | 12582912 | (i22 & 896) | (i22 & 7168) | (i22 & 57344), 96);
                    pVar3 = pVar2;
                    w11 = w10;
                    j10 = j3;
                    j11 = j9;
                    f13 = f12;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    } else {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    }
                    c0691n2.r();
                    int i23 = i11 >> 3;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i24) {
                            if ((i24 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i25 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i25))) {
                                androidx.appcompat.widget.d1.v(i25, c0691n4, i25, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    }), c0691n, (i23 & 112) | 12582912 | (i23 & 896) | (i23 & 7168) | (i23 & 57344), 96);
                    pVar3 = pVar2;
                    w11 = w10;
                    j10 = j3;
                    j11 = j9;
                    f13 = f12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i24) {
                            AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 384;
            w3 = w;
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    jA = j;
                    if (c0691n2.e(jA)) {
                    }
                    i11 |= i18;
                } else {
                    jA = j;
                }
                i11 |= i18;
            } else {
                jA = j;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    jB = j2;
                    if (c0691n2.e(jB)) {
                    }
                    i11 |= i19;
                } else {
                    jB = j2;
                }
                i11 |= i19;
            } else {
                jB = j2;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i3) == 0) {
                    f11 = f10;
                    if (c0691n2.c(f11)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((i10 & 64) != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.h(oVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((599187 & i11) == 599186) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    } else {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    }
                    c0691n2.r();
                    int i24 = i11 >> 3;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i25) {
                            if ((i25 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i26 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i26))) {
                                androidx.appcompat.widget.d1.v(i26, c0691n4, i26, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    }), c0691n, (i24 & 112) | 12582912 | (i24 & 896) | (i24 & 7168) | (i24 & 57344), 96);
                    pVar3 = pVar2;
                    w11 = w10;
                    j10 = j3;
                    j11 = j9;
                    f13 = f12;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    } else {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    }
                    c0691n2.r();
                    int i25 = i11 >> 3;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    }), c0691n, (i25 & 112) | 12582912 | (i25 & 896) | (i25 & 7168) | (i25 & 57344), 96);
                    pVar3 = pVar2;
                    w11 = w10;
                    j10 = j3;
                    j11 = j9;
                    f13 = f12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 196608;
            f11 = f10;
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.h(oVar)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((599187 & i11) == 599186) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                } else {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                }
                c0691n2.r();
                int i26 = i11 >> 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i27) {
                        if ((i27 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i28 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i28))) {
                            androidx.appcompat.widget.d1.v(i28, c0691n4, i28, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i26 & 112) | 12582912 | (i26 & 896) | (i26 & 7168) | (i26 & 57344), 96);
                pVar3 = pVar2;
                w11 = w10;
                j10 = j3;
                j11 = j9;
                f13 = f12;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                } else {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                }
                c0691n2.r();
                int i27 = i11 >> 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i28) {
                        if ((i28 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i29 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i29))) {
                            androidx.appcompat.widget.d1.v(i29, c0691n4, i29, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i27 & 112) | 12582912 | (i27 & 896) | (i27 & 7168) | (i27 & 57344), 96);
                pVar3 = pVar2;
                w11 = w10;
                j10 = j3;
                j11 = j9;
                f13 = f12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i28) {
                        AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i3 & 384) == 0) {
                w3 = w;
                if (c0691n2.f(w3)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    jA = j;
                    if (c0691n2.e(jA)) {
                    }
                    i11 |= i18;
                } else {
                    jA = j;
                }
                i11 |= i18;
            } else {
                jA = j;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    jB = j2;
                    if (c0691n2.e(jB)) {
                    }
                    i11 |= i19;
                } else {
                    jB = j2;
                }
                i11 |= i19;
            } else {
                jB = j2;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i3) == 0) {
                    f11 = f10;
                    if (c0691n2.c(f11)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((i10 & 64) != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.h(oVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((599187 & i11) == 599186) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    } else {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    }
                    c0691n2.r();
                    int i28 = i11 >> 3;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i29) {
                            if ((i29 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i210 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i210))) {
                                androidx.appcompat.widget.d1.v(i210, c0691n4, i210, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    }), c0691n, (i28 & 112) | 12582912 | (i28 & 896) | (i28 & 7168) | (i28 & 57344), 96);
                    pVar3 = pVar2;
                    w11 = w10;
                    j10 = j3;
                    j11 = j9;
                    f13 = f12;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    } else {
                        if (i17 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            w3 = androidx.compose.ui.graphics.C.f11108a;
                        }
                        if ((i10 & 8) != 0) {
                            jA = U0.a(c0691n2);
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = U0.f10023b;
                            j3 = jA;
                            j9 = jB;
                            w10 = w3;
                        } else {
                            j9 = jB;
                            f12 = f11;
                            w10 = w3;
                            j3 = jA;
                        }
                    }
                    c0691n2.r();
                    int i29 = i11 >> 3;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i210) {
                            if ((i210 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i211 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i211))) {
                                androidx.appcompat.widget.d1.v(i211, c0691n4, i211, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    }), c0691n, (i29 & 112) | 12582912 | (i29 & 896) | (i29 & 7168) | (i29 & 57344), 96);
                    pVar3 = pVar2;
                    w11 = w10;
                    j10 = j3;
                    j11 = j9;
                    f13 = f12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i210) {
                            AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 196608;
            f11 = f10;
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.h(oVar)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((599187 & i11) == 599186) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                } else {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                }
                c0691n2.r();
                int i210 = i11 >> 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i211) {
                        if ((i211 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i212 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i212))) {
                            androidx.appcompat.widget.d1.v(i212, c0691n4, i212, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i210 & 112) | 12582912 | (i210 & 896) | (i210 & 7168) | (i210 & 57344), 96);
                pVar3 = pVar2;
                w11 = w10;
                j10 = j3;
                j11 = j9;
                f13 = f12;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                } else {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                }
                c0691n2.r();
                int i211 = i11 >> 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i212) {
                        if ((i212 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i213 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i213))) {
                            androidx.appcompat.widget.d1.v(i213, c0691n4, i213, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i211 & 112) | 12582912 | (i211 & 896) | (i211 & 7168) | (i211 & 57344), 96);
                pVar3 = pVar2;
                w11 = w10;
                j10 = j3;
                j11 = j9;
                f13 = f12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i212) {
                        AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        w3 = w;
        if ((i3 & 3072) == 0) {
            if ((i10 & 8) == 0) {
                jA = j;
                if (c0691n2.e(jA)) {
                }
                i11 |= i18;
            } else {
                jA = j;
            }
            i11 |= i18;
        } else {
            jA = j;
        }
        if ((i3 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                jB = j2;
                if (c0691n2.e(jB)) {
                }
                i11 |= i19;
            } else {
                jB = j2;
            }
            i11 |= i19;
        } else {
            jB = j2;
        }
        i14 = i10 & 32;
        if (i14 != 0) {
            if ((196608 & i3) == 0) {
                f11 = f10;
                if (c0691n2.c(f11)) {
                    i15 = 131072;
                } else {
                    i15 = DataUtil.SIZE_64K;
                }
                i11 |= i15;
            }
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.h(oVar)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((599187 & i11) == 599186) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                } else {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                }
                c0691n2.r();
                int i212 = i11 >> 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i213) {
                        if ((i213 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i214 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i214))) {
                            androidx.appcompat.widget.d1.v(i214, c0691n4, i214, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i212 & 112) | 12582912 | (i212 & 896) | (i212 & 7168) | (i212 & 57344), 96);
                pVar3 = pVar2;
                w11 = w10;
                j10 = j3;
                j11 = j9;
                f13 = f12;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                } else {
                    if (i17 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        w3 = androidx.compose.ui.graphics.C.f11108a;
                    }
                    if ((i10 & 8) != 0) {
                        jA = U0.a(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = U0.f10023b;
                        j3 = jA;
                        j9 = jB;
                        w10 = w3;
                    } else {
                        j9 = jB;
                        f12 = f11;
                        w10 = w3;
                        j3 = jA;
                    }
                }
                c0691n2.r();
                int i213 = i11 >> 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i214) {
                        if ((i214 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i215 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i215))) {
                            androidx.appcompat.widget.d1.v(i215, c0691n4, i215, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i213 & 112) | 12582912 | (i213 & 896) | (i213 & 7168) | (i213 & 57344), 96);
                pVar3 = pVar2;
                w11 = w10;
                j10 = j3;
                j11 = j9;
                f13 = f12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i214) {
                        AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 196608;
        f11 = f10;
        if ((i10 & 64) != 0) {
            i11 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (c0691n2.h(oVar)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i11 |= i16;
        }
        if ((599187 & i11) == 599186) {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    w3 = androidx.compose.ui.graphics.C.f11108a;
                }
                if ((i10 & 8) != 0) {
                    jA = U0.a(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -57345;
                }
                if (i14 != 0) {
                    f12 = U0.f10023b;
                    j3 = jA;
                    j9 = jB;
                    w10 = w3;
                } else {
                    j9 = jB;
                    f12 = f11;
                    w10 = w3;
                    j3 = jA;
                }
            } else {
                if (i17 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    w3 = androidx.compose.ui.graphics.C.f11108a;
                }
                if ((i10 & 8) != 0) {
                    jA = U0.a(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -57345;
                }
                if (i14 != 0) {
                    f12 = U0.f10023b;
                    j3 = jA;
                    j9 = jB;
                    w10 = w3;
                } else {
                    j9 = jB;
                    f12 = f11;
                    w10 = w3;
                    j3 = jA;
                }
            }
            c0691n2.r();
            int i214 = i11 >> 3;
            c0691n = c0691n2;
            AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i215) {
                    if ((i215 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                    c0691n4.U(-1323940314);
                    int i216 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i216))) {
                        androidx.appcompat.widget.d1.v(i216, c0691n4, i216, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            }), c0691n, (i214 & 112) | 12582912 | (i214 & 896) | (i214 & 7168) | (i214 & 57344), 96);
            pVar3 = pVar2;
            w11 = w10;
            j10 = j3;
            j11 = j9;
            f13 = f12;
        } else {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    w3 = androidx.compose.ui.graphics.C.f11108a;
                }
                if ((i10 & 8) != 0) {
                    jA = U0.a(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -57345;
                }
                if (i14 != 0) {
                    f12 = U0.f10023b;
                    j3 = jA;
                    j9 = jB;
                    w10 = w3;
                } else {
                    j9 = jB;
                    f12 = f11;
                    w10 = w3;
                    j3 = jA;
                }
            } else {
                if (i17 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    w3 = androidx.compose.ui.graphics.C.f11108a;
                }
                if ((i10 & 8) != 0) {
                    jA = U0.a(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -57345;
                }
                if (i14 != 0) {
                    f12 = U0.f10023b;
                    j3 = jA;
                    j9 = jB;
                    w10 = w3;
                } else {
                    j9 = jB;
                    f12 = f11;
                    w10 = w3;
                    j3 = jA;
                }
            }
            c0691n2.r();
            int i215 = i11 >> 3;
            c0691n = c0691n2;
            AbstractC0550c3.a(androidx.compose.foundation.layout.j0.n(pVar2, f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10).f0(androidx.compose.foundation.layout.j0.f8718b), w10, j3, j9, f12, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 959363152, new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i216) {
                    if ((i216 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.n(androidx.compose.ui.m.f11532a, AbstractC0559e2.f10151b, CropImageView.DEFAULT_ASPECT_RATIO, U0.f10024d, 10), q0Var);
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                    c0691n4.U(-1323940314);
                    int i217 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i217))) {
                        androidx.appcompat.widget.d1.v(i217, c0691n4, i217, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar2.invoke(C0470v.f8785a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            }), c0691n, (i215 & 112) | 12582912 | (i215 & 896) | (i215 & 7168) | (i215 & 57344), 96);
            pVar3 = pVar2;
            w11 = w10;
            j10 = j3;
            j11 = j9;
            f13 = f12;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i216) {
                    AbstractC0559e2.a(q0Var, pVar3, w11, j10, j11, f13, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void b(final boolean z10, final p051dc.a aVar, final p051dc.a aVar2, final long j, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        boolean z11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2106487387);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(aVar2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.e(j) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            final String strL = AbstractC0581j.L(c0691n, R.string.close_drawer);
            c0691n.U(-1858700652);
            androidx.compose.ui.p pVarB = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (z10) {
                c0691n.U(-1858700588);
                int i11 = i10 & 112;
                boolean z12 = i11 == 32;
                Object objJ = c0691n.J();
                if (z12 || objJ == t3) {
                    objJ = new NavigationDrawerKt$Scrim$dismissDrawer$1$1(aVar, null);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarA = androidx.compose.ui.input.pointer.x.a(pVarB, aVar, (Function2) objJ);
                c0691n.U(-1858700504);
                boolean zF = (i11 == 32) | c0691n.f(strL);
                Object objJ2 = c0691n.J();
                if (zF || objJ2 == t3) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            final p051dc.a aVar3 = aVar;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$2$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    aVar3.invoke();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                z11 = true;
                pVarB = androidx.compose.ui.semantics.n.b(pVarA, true, (Function1) objJ2);
            } else {
                z11 = true;
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.c.f0(pVarB);
            c0691n.U(-1858700263);
            boolean z13 = ((i10 & 7168) == 2048 ? z11 : false) | ((i10 & 896) == 256 ? z11 : false);
            Object objJ3 = c0691n.J();
            if (z13 || objJ3 == t3) {
                objJ3 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$Scrim$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((G.e) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(G.e eVar) {
                        G.e.m0(eVar, j, 0L, 0L, ((Number) aVar2.invoke()).floatValue(), 118);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarF0, (Function1) objJ3, c0691n, 0);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.NavigationDrawerKt$Scrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    AbstractC0559e2.b(z10, aVar, aVar2, j, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final V0 c(final DrawerValue drawerValue, C0691n c0691n) {
        c0691n.U(2098699222);
        final NavigationDrawerKt$rememberDrawerState$1 navigationDrawerKt$rememberDrawerState$1 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$rememberDrawerState$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(DrawerValue drawerValue2) {
                return Boolean.TRUE;
            }
        };
        Object[] objArr = new Object[0];
        DrawerState$Companion$Saver$1 drawerState$Companion$Saver$1 = new Function2() { // from class: androidx.compose.material3.DrawerState$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final DrawerValue invoke(androidx.compose.runtime.saveable.l lVar, V0 v1) {
                return (DrawerValue) v1.f10039a.f10357g.getValue();
            }
        };
        Function1 function1 = new Function1() { // from class: androidx.compose.material3.DrawerState$Companion$Saver$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final V0 invoke(DrawerValue drawerValue2) {
                return new V0(drawerValue2, navigationDrawerKt$rememberDrawerState$1);
            }
        };
        X1.b bVar = androidx.compose.runtime.saveable.k.f10893a;
        X1.b bVar2 = new X1.b(15, drawerState$Companion$Saver$1, function1);
        c0691n.U(-21510967);
        boolean zF = c0691n.f(navigationDrawerKt$rememberDrawerState$1);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$rememberDrawerState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final V0 invoke() {
                    return new V0(drawerValue, navigationDrawerKt$rememberDrawerState$1);
                }
            };
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        V0 v1 = (V0) androidx.compose.runtime.saveable.a.d(objArr, bVar2, (p051dc.a) objJ, c0691n, 0, 4);
        c0691n.q(false);
        return v1;
    }
}
