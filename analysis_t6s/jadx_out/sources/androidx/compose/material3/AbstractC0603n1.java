package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.C0388p;
import androidx.compose.foundation.layout.AbstractC0463n;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p285y.AbstractC2198m;
import p285y.AbstractC2201p;

/* JADX INFO: renamed from: androidx.compose.material3.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0603n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10365a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10366b = 12;
    public static final float c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10367d = 80;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.animation.D f10368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.animation.B f10369f;

    static {
        C0388p c0388p = p285y.C.c;
        androidx.compose.animation.D dG = androidx.compose.animation.x.g(AbstractC0374b.x(100, 0, c0388p, 2), 2);
        C0388p c0388p2 = p285y.C.f38524a;
        f10368e = dG.a(androidx.compose.animation.x.i(AbstractC0374b.x(500, 0, c0388p2, 2), 12));
        f10369f = androidx.compose.animation.x.f(new androidx.compose.animation.core.Y(200, 100, c0388p), 2).a(androidx.compose.animation.x.b(AbstractC0374b.x(500, 0, c0388p2, 2), 12));
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0144  */
    /* JADX WARN: Code duplicated, block: B:115:0x014a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0161  */
    /* JADX WARN: Code duplicated, block: B:121:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0175  */
    /* JADX WARN: Code duplicated, block: B:126:0x017d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0189  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d7 A[PHI: r32
  0x01d7: PHI (r32v3 androidx.compose.ui.p) = (r32v1 androidx.compose.ui.p), (r32v4 androidx.compose.ui.p) binds: [B:137:0x01d5, B:135:0x01ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x01da  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:148:0x0215  */
    /* JADX WARN: Code duplicated, block: B:150:0x021b  */
    /* JADX WARN: Code duplicated, block: B:156:0x022b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x022d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0247  */
    /* JADX WARN: Code duplicated, block: B:162:0x024d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0260 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0262  */
    /* JADX WARN: Code duplicated, block: B:173:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Type inference failed for: r2v28, types: [androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3, kotlin.jvm.internal.Lambda] */
    public static final void a(final p051dc.a aVar, androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, long j, long j2, C0593l1 c0593l1, androidx.compose.foundation.interaction.m mVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        p051dc.a aVar2;
        int i11;
        androidx.compose.ui.p pVar2;
        androidx.compose.ui.graphics.W wA;
        long jB;
        final long jB2;
        C0593l1 c0593l1A;
        int i12;
        androidx.compose.foundation.interaction.m mVar2;
        int i13;
        int i14;
        int i15;
        androidx.compose.runtime.T t3;
        Object objJ;
        int i16;
        int i17;
        androidx.compose.ui.p pVar3;
        boolean z10;
        Object objJ2;
        C0598m1 c0598m1;
        boolean zH;
        Object objJ3;
        boolean zH2;
        Object objJ4;
        C0691n c0691n;
        final androidx.compose.ui.p pVar4;
        final C0593l1 c0593l2;
        final androidx.compose.ui.graphics.W w3;
        final long j3;
        final long j9;
        final androidx.compose.foundation.interaction.m mVar3;
        C0699r0 c0699r0S;
        int i18;
        int i19;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-731723913);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
            if ((i3 & 6) == 0) {
                i11 = (c0691n2.h(aVar2) ? 4 : 2) | i3;
            } else {
                i11 = i3;
            }
        }
        int i20 = i10 & 2;
        if (i20 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n2.f(pVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i10 & 4) == 0) {
                    wA = w;
                    int i21 = c0691n2.f(wA) ? 256 : 128;
                    i11 |= i21;
                } else {
                    wA = w;
                }
                i11 |= i21;
            } else {
                wA = w;
            }
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    jB = j;
                    int i22 = c0691n2.e(jB) ? 2048 : 1024;
                    i11 |= i22;
                } else {
                    jB = j;
                }
                i11 |= i22;
            } else {
                jB = j;
            }
            if ((i3 & 24576) == 0) {
                jB2 = j2;
                if ((i10 & 16) == 0 || !c0691n2.e(jB2)) {
                    i19 = 8192;
                } else {
                    i19 = 16384;
                }
                i11 |= i19;
            } else {
                jB2 = j2;
            }
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    c0593l1A = c0593l1;
                    if (c0691n2.f(c0593l1A)) {
                        i18 = 131072;
                    }
                    i11 |= i18;
                } else {
                    c0593l1A = c0593l1;
                }
                i18 = DataUtil.SIZE_64K;
                i11 |= i18;
            } else {
                c0593l1A = c0593l1;
            }
            i12 = i10 & 64;
            if (i12 != 0) {
                i11 |= 1572864;
                mVar2 = mVar;
            } else {
                mVar2 = mVar;
                if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(mVar2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i11 |= i13;
                }
            }
            if ((i10 & 128) != 0) {
                i11 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n2.h(function2)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i11 |= i14;
            }
            if ((4793491 & i11) == 4793490 || !c0691n2.z()) {
                c0691n2.P();
                i15 = i3 & 1;
                t3 = C0681i.f10754a;
                if (i15 != 0 || c0691n2.y()) {
                    if (i20 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i10 & 4) != 0) {
                        int i23 = AbstractC0583j1.f10298a;
                        c0691n2.U(-53247565);
                        wA = J2.a(AbstractC2201p.f38993d, c0691n2);
                        c0691n2.q(false);
                        i11 &= -897;
                    }
                    if ((i10 & 8) != 0) {
                        jB = AbstractC0583j1.b(c0691n2);
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB2 = AbstractC0572h0.b(jB, c0691n2);
                        i11 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        c0593l1A = AbstractC0583j1.a(c0691n2);
                        i11 &= -458753;
                    }
                    if (i12 != 0) {
                        c0691n2.U(2094975814);
                        objJ = c0691n2.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    }
                } else {
                    c0691n2.N();
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                    }
                }
                androidx.compose.ui.graphics.W w10 = wA;
                c0691n2.r();
                androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar2, false, new Function1() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.p(vVar, 0);
                    }
                });
                float f10 = c0593l1A.f10320a;
                i16 = ((i11 >> 18) & 14) | ((i11 >> 12) & 112);
                int i24 = i11;
                c0691n2.U(-424810125);
                c0691n2.U(-1845106002);
                c0691n2.U(1849274698);
                i17 = (i16 & 14) ^ 6;
                boolean z11 = true;
                if (i17 > 4 || !c0691n2.f(mVar2)) {
                    pVar3 = pVar2;
                    if ((i16 & 6) != 4) {
                        z10 = false;
                    }
                    objJ2 = c0691n2.J();
                    if (z10 || objJ2 == t3) {
                        objJ2 = new C0598m1(c0593l1A.f10320a, c0593l1A.f10321b, c0593l1A.f10322d, c0593l1A.c);
                        c0691n2.d0(objJ2);
                    }
                    c0598m1 = (C0598m1) objJ2;
                    c0691n2.q(false);
                    c0691n2.U(1849275046);
                    zH = c0691n2.h(c0598m1) | ((((i16 & 112) ^ 48) <= 32 && c0691n2.f(c0593l1A)) || (i16 & 48) == 32);
                    objJ3 = c0691n2.J();
                    if (zH || objJ3 == t3) {
                        objJ3 = new FloatingActionButtonElevation$animateElevation$1$1(c0598m1, c0593l1A, null);
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    C0663c.e(c0691n2, c0593l1A, (Function2) objJ3);
                    c0691n2.U(1849275366);
                    if ((i17 > 4 || !c0691n2.f(mVar2)) && (i16 & 6) != 4) {
                    }
                    zH2 = z11 | c0691n2.h(c0598m1);
                    objJ4 = c0691n2.J();
                    if (zH2 || objJ4 == t3) {
                        objJ4 = new FloatingActionButtonElevation$animateElevation$2$1(mVar2, c0598m1, null);
                        c0691n2.d0(objJ4);
                    }
                    c0691n2.q(false);
                    C0663c.e(c0691n2, mVar2, (Function2) objJ4);
                    C0380h c0380h = c0598m1.f10335e.c;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    int i25 = i24 << 3;
                    long j10 = jB2;
                    long j11 = jB;
                    c0691n = c0691n2;
                    androidx.compose.foundation.interaction.m mVar4 = mVar2;
                    AbstractC0550c3.d(aVar2, pVarB, false, w10, j11, j10, f10, ((T.e) c0380h.f8246b.getValue()).f4783a, null, mVar4, androidx.compose.runtime.internal.b.b(c0691n2, 1249316354, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            long j12 = jB2;
                            androidx.compose.ui.text.B bA = Q3.a((O3) ((C0691n) interfaceC0683j2).k(Q3.f9996a), AbstractC2198m.f38986b);
                            final Function2 function3 = function2;
                            AbstractC0581j.n(j12, bA, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1771489750, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3.1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i27) {
                                    if ((i27 & 3) == 2) {
                                        C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                        if (c0691n4.z()) {
                                            c0691n4.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarA = androidx.compose.foundation.layout.j0.a(androidx.compose.ui.m.f11532a, AbstractC2201p.f38994e, AbstractC2201p.c);
                                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                                    Function2 function4 = function3;
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    c0691n5.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n5);
                                    c0691n5.U(-1323940314);
                                    int i28 = c0691n5.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n5.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar3 = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                                    c0691n5.X();
                                    if (c0691n5.f10797O) {
                                        c0691n5.l(aVar3);
                                    } else {
                                        c0691n5.g0();
                                    }
                                    C0663c.R(c0691n5, hC, C0775g.f11722f);
                                    C0663c.R(c0691n5, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function5 = C0775g.f11723g;
                                    if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i28))) {
                                        androidx.appcompat.widget.d1.v(i28, c0691n5, i28, function5);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n5, aVarL, c0691n5, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function4, c0691n5, 0, false, true);
                                    c0691n5.q(false);
                                    c0691n5.q(false);
                                }
                            }), interfaceC0683j2, 384);
                        }
                    }), c0691n, (i24 & 14) | (i25 & 7168) | (57344 & i25) | (i25 & 458752) | (1879048192 & (i24 << 9)), 260);
                    pVar4 = pVar3;
                    c0593l2 = c0593l1A;
                    w3 = w10;
                    j3 = j11;
                    j9 = j10;
                    mVar3 = mVar4;
                } else {
                    pVar3 = pVar2;
                }
                z10 = true;
                objJ2 = c0691n2.J();
                if (z10) {
                    objJ2 = new C0598m1(c0593l1A.f10320a, c0593l1A.f10321b, c0593l1A.f10322d, c0593l1A.c);
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new C0598m1(c0593l1A.f10320a, c0593l1A.f10321b, c0593l1A.f10322d, c0593l1A.c);
                    c0691n2.d0(objJ2);
                }
                c0598m1 = (C0598m1) objJ2;
                c0691n2.q(false);
                c0691n2.U(1849275046);
                zH = c0691n2.h(c0598m1) | ((((i16 & 112) ^ 48) <= 32 && c0691n2.f(c0593l1A)) || (i16 & 48) == 32);
                objJ3 = c0691n2.J();
                if (zH) {
                    objJ3 = new FloatingActionButtonElevation$animateElevation$1$1(c0598m1, c0593l1A, null);
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new FloatingActionButtonElevation$animateElevation$1$1(c0598m1, c0593l1A, null);
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                C0663c.e(c0691n2, c0593l1A, (Function2) objJ3);
                c0691n2.U(1849275366);
                z11 = i17 > 4 ? false : false;
                zH2 = z11 | c0691n2.h(c0598m1);
                objJ4 = c0691n2.J();
                if (zH2) {
                    objJ4 = new FloatingActionButtonElevation$animateElevation$2$1(mVar2, c0598m1, null);
                    c0691n2.d0(objJ4);
                } else {
                    objJ4 = new FloatingActionButtonElevation$animateElevation$2$1(mVar2, c0598m1, null);
                    c0691n2.d0(objJ4);
                }
                c0691n2.q(false);
                C0663c.e(c0691n2, mVar2, (Function2) objJ4);
                C0380h c0380h2 = c0598m1.f10335e.c;
                c0691n2.q(false);
                c0691n2.q(false);
                int i26 = i24 << 3;
                long j12 = jB2;
                long j13 = jB;
                c0691n = c0691n2;
                androidx.compose.foundation.interaction.m mVar5 = mVar2;
                AbstractC0550c3.d(aVar2, pVarB, false, w10, j13, j12, f10, ((T.e) c0380h2.f8246b.getValue()).f4783a, null, mVar5, androidx.compose.runtime.internal.b.b(c0691n2, 1249316354, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i27) {
                        if ((i27 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        long j14 = jB2;
                        androidx.compose.ui.text.B bA = Q3.a((O3) ((C0691n) interfaceC0683j2).k(Q3.f9996a), AbstractC2198m.f38986b);
                        final Function2 function3 = function2;
                        AbstractC0581j.n(j14, bA, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1771489750, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3.1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i28) {
                                if ((i28 & 3) == 2) {
                                    C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                    if (c0691n4.z()) {
                                        c0691n4.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarA = androidx.compose.foundation.layout.j0.a(androidx.compose.ui.m.f11532a, AbstractC2201p.f38994e, AbstractC2201p.c);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                                Function2 function4 = function3;
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                c0691n5.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n5);
                                c0691n5.U(-1323940314);
                                int i29 = c0691n5.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n5.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar3 = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                                c0691n5.X();
                                if (c0691n5.f10797O) {
                                    c0691n5.l(aVar3);
                                } else {
                                    c0691n5.g0();
                                }
                                C0663c.R(c0691n5, hC, C0775g.f11722f);
                                C0663c.R(c0691n5, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function5 = C0775g.f11723g;
                                if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i29))) {
                                    androidx.appcompat.widget.d1.v(i29, c0691n5, i29, function5);
                                }
                                androidx.appcompat.widget.d1.y(c0691n5, aVarL, c0691n5, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function4, c0691n5, 0, false, true);
                                c0691n5.q(false);
                                c0691n5.q(false);
                            }
                        }), interfaceC0683j2, 384);
                    }
                }), c0691n, (i24 & 14) | (i26 & 7168) | (57344 & i26) | (i26 & 458752) | (1879048192 & (i24 << 9)), 260);
                pVar4 = pVar3;
                c0593l2 = c0593l1A;
                w3 = w10;
                j3 = j13;
                j9 = j12;
                mVar3 = mVar5;
            } else {
                c0691n2.N();
                c0691n = c0691n2;
                pVar4 = pVar2;
                w3 = wA;
                C0593l1 c0593l3 = c0593l1A;
                mVar3 = mVar2;
                j3 = jB;
                c0593l2 = c0593l3;
                j9 = jB2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$4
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
                        AbstractC0603n1.a(aVar, pVar4, w3, j3, j9, c0593l2, mVar3, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                wA = w;
                if (c0691n2.f(wA)) {
                }
                i11 |= i21;
            } else {
                wA = w;
            }
            i11 |= i21;
        } else {
            wA = w;
        }
        if ((i3 & 3072) == 0) {
            if ((i10 & 8) == 0) {
                jB = j;
                if (c0691n2.e(jB)) {
                }
                i11 |= i22;
            } else {
                jB = j;
            }
            i11 |= i22;
        } else {
            jB = j;
        }
        if ((i3 & 24576) == 0) {
            jB2 = j2;
            if ((i10 & 16) == 0) {
                i19 = 8192;
            } else {
                i19 = 8192;
            }
            i11 |= i19;
        } else {
            jB2 = j2;
        }
        if ((196608 & i3) == 0) {
            if ((i10 & 32) == 0) {
                c0593l1A = c0593l1;
                if (c0691n2.f(c0593l1A)) {
                    i18 = 131072;
                }
                i11 |= i18;
            } else {
                c0593l1A = c0593l1;
            }
            i18 = DataUtil.SIZE_64K;
            i11 |= i18;
        } else {
            c0593l1A = c0593l1;
        }
        i12 = i10 & 64;
        if (i12 != 0) {
            i11 |= 1572864;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            if ((i3 & 1572864) == 0) {
                if (c0691n2.f(mVar2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i11 |= i13;
            }
        }
        if ((i10 & 128) != 0) {
            i11 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (c0691n2.h(function2)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i11 |= i14;
        }
        if ((4793491 & i11) == 4793490) {
            c0691n2.P();
            i15 = i3 & 1;
            t3 = C0681i.f10754a;
            if (i15 != 0) {
                if (i20 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i10 & 4) != 0) {
                    int i27 = AbstractC0583j1.f10298a;
                    c0691n2.U(-53247565);
                    wA = J2.a(AbstractC2201p.f38993d, c0691n2);
                    c0691n2.q(false);
                    i11 &= -897;
                }
                if ((i10 & 8) != 0) {
                    jB = AbstractC0583j1.b(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB2 = AbstractC0572h0.b(jB, c0691n2);
                    i11 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    c0593l1A = AbstractC0583j1.a(c0691n2);
                    i11 &= -458753;
                }
                if (i12 != 0) {
                    c0691n2.U(2094975814);
                    objJ = c0691n2.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                if (i20 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i10 & 4) != 0) {
                    int i28 = AbstractC0583j1.f10298a;
                    c0691n2.U(-53247565);
                    wA = J2.a(AbstractC2201p.f38993d, c0691n2);
                    c0691n2.q(false);
                    i11 &= -897;
                }
                if ((i10 & 8) != 0) {
                    jB = AbstractC0583j1.b(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB2 = AbstractC0572h0.b(jB, c0691n2);
                    i11 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    c0593l1A = AbstractC0583j1.a(c0691n2);
                    i11 &= -458753;
                }
                if (i12 != 0) {
                    c0691n2.U(2094975814);
                    objJ = c0691n2.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            }
            androidx.compose.ui.graphics.W w11 = wA;
            c0691n2.r();
            androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVar2, false, new Function1() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 0);
                }
            });
            float f11 = c0593l1A.f10320a;
            i16 = ((i11 >> 18) & 14) | ((i11 >> 12) & 112);
            int i29 = i11;
            c0691n2.U(-424810125);
            c0691n2.U(-1845106002);
            c0691n2.U(1849274698);
            i17 = (i16 & 14) ^ 6;
            boolean z12 = true;
            if (i17 > 4) {
                pVar3 = pVar2;
                if ((i16 & 6) != 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                pVar3 = pVar2;
                if ((i16 & 6) != 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            objJ2 = c0691n2.J();
            if (z10) {
                objJ2 = new C0598m1(c0593l1A.f10320a, c0593l1A.f10321b, c0593l1A.f10322d, c0593l1A.c);
                c0691n2.d0(objJ2);
            } else {
                objJ2 = new C0598m1(c0593l1A.f10320a, c0593l1A.f10321b, c0593l1A.f10322d, c0593l1A.c);
                c0691n2.d0(objJ2);
            }
            c0598m1 = (C0598m1) objJ2;
            c0691n2.q(false);
            c0691n2.U(1849275046);
            zH = c0691n2.h(c0598m1) | ((((i16 & 112) ^ 48) <= 32 && c0691n2.f(c0593l1A)) || (i16 & 48) == 32);
            objJ3 = c0691n2.J();
            if (zH) {
                objJ3 = new FloatingActionButtonElevation$animateElevation$1$1(c0598m1, c0593l1A, null);
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new FloatingActionButtonElevation$animateElevation$1$1(c0598m1, c0593l1A, null);
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            C0663c.e(c0691n2, c0593l1A, (Function2) objJ3);
            c0691n2.U(1849275366);
            if (i17 > 4) {
            }
            zH2 = z12 | c0691n2.h(c0598m1);
            objJ4 = c0691n2.J();
            if (zH2) {
                objJ4 = new FloatingActionButtonElevation$animateElevation$2$1(mVar2, c0598m1, null);
                c0691n2.d0(objJ4);
            } else {
                objJ4 = new FloatingActionButtonElevation$animateElevation$2$1(mVar2, c0598m1, null);
                c0691n2.d0(objJ4);
            }
            c0691n2.q(false);
            C0663c.e(c0691n2, mVar2, (Function2) objJ4);
            C0380h c0380h3 = c0598m1.f10335e.c;
            c0691n2.q(false);
            c0691n2.q(false);
            int i210 = i29 << 3;
            long j14 = jB2;
            long j15 = jB;
            c0691n = c0691n2;
            androidx.compose.foundation.interaction.m mVar6 = mVar2;
            AbstractC0550c3.d(aVar2, pVarB2, false, w11, j15, j14, f11, ((T.e) c0380h3.f8246b.getValue()).f4783a, null, mVar6, androidx.compose.runtime.internal.b.b(c0691n2, 1249316354, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i211) {
                    if ((i211 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    long j16 = jB2;
                    androidx.compose.ui.text.B bA = Q3.a((O3) ((C0691n) interfaceC0683j2).k(Q3.f9996a), AbstractC2198m.f38986b);
                    final Function2 function3 = function2;
                    AbstractC0581j.n(j16, bA, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1771489750, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3.1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i212) {
                            if ((i212 & 3) == 2) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = androidx.compose.foundation.layout.j0.a(androidx.compose.ui.m.f11532a, AbstractC2201p.f38994e, AbstractC2201p.c);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                            Function2 function4 = function3;
                            C0691n c0691n5 = (C0691n) interfaceC0683j3;
                            c0691n5.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n5);
                            c0691n5.U(-1323940314);
                            int i213 = c0691n5.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n5.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar3 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n5.X();
                            if (c0691n5.f10797O) {
                                c0691n5.l(aVar3);
                            } else {
                                c0691n5.g0();
                            }
                            C0663c.R(c0691n5, hC, C0775g.f11722f);
                            C0663c.R(c0691n5, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function5 = C0775g.f11723g;
                            if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i213))) {
                                androidx.appcompat.widget.d1.v(i213, c0691n5, i213, function5);
                            }
                            androidx.appcompat.widget.d1.y(c0691n5, aVarL, c0691n5, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function4, c0691n5, 0, false, true);
                            c0691n5.q(false);
                            c0691n5.q(false);
                        }
                    }), interfaceC0683j2, 384);
                }
            }), c0691n, (i29 & 14) | (i210 & 7168) | (57344 & i210) | (i210 & 458752) | (1879048192 & (i29 << 9)), 260);
            pVar4 = pVar3;
            c0593l2 = c0593l1A;
            w3 = w11;
            j3 = j15;
            j9 = j14;
            mVar3 = mVar6;
        } else {
            c0691n2.P();
            i15 = i3 & 1;
            t3 = C0681i.f10754a;
            if (i15 != 0) {
                if (i20 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i10 & 4) != 0) {
                    int i211 = AbstractC0583j1.f10298a;
                    c0691n2.U(-53247565);
                    wA = J2.a(AbstractC2201p.f38993d, c0691n2);
                    c0691n2.q(false);
                    i11 &= -897;
                }
                if ((i10 & 8) != 0) {
                    jB = AbstractC0583j1.b(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB2 = AbstractC0572h0.b(jB, c0691n2);
                    i11 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    c0593l1A = AbstractC0583j1.a(c0691n2);
                    i11 &= -458753;
                }
                if (i12 != 0) {
                    c0691n2.U(2094975814);
                    objJ = c0691n2.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                if (i20 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i10 & 4) != 0) {
                    int i212 = AbstractC0583j1.f10298a;
                    c0691n2.U(-53247565);
                    wA = J2.a(AbstractC2201p.f38993d, c0691n2);
                    c0691n2.q(false);
                    i11 &= -897;
                }
                if ((i10 & 8) != 0) {
                    jB = AbstractC0583j1.b(c0691n2);
                    i11 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB2 = AbstractC0572h0.b(jB, c0691n2);
                    i11 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    c0593l1A = AbstractC0583j1.a(c0691n2);
                    i11 &= -458753;
                }
                if (i12 != 0) {
                    c0691n2.U(2094975814);
                    objJ = c0691n2.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            }
            androidx.compose.ui.graphics.W w12 = wA;
            c0691n2.r();
            androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVar2, false, new Function1() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 0);
                }
            });
            float f12 = c0593l1A.f10320a;
            i16 = ((i11 >> 18) & 14) | ((i11 >> 12) & 112);
            int i213 = i11;
            c0691n2.U(-424810125);
            c0691n2.U(-1845106002);
            c0691n2.U(1849274698);
            i17 = (i16 & 14) ^ 6;
            boolean z13 = true;
            if (i17 > 4) {
                pVar3 = pVar2;
                if ((i16 & 6) != 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                pVar3 = pVar2;
                if ((i16 & 6) != 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            objJ2 = c0691n2.J();
            if (z10) {
                objJ2 = new C0598m1(c0593l1A.f10320a, c0593l1A.f10321b, c0593l1A.f10322d, c0593l1A.c);
                c0691n2.d0(objJ2);
            } else {
                objJ2 = new C0598m1(c0593l1A.f10320a, c0593l1A.f10321b, c0593l1A.f10322d, c0593l1A.c);
                c0691n2.d0(objJ2);
            }
            c0598m1 = (C0598m1) objJ2;
            c0691n2.q(false);
            c0691n2.U(1849275046);
            zH = c0691n2.h(c0598m1) | ((((i16 & 112) ^ 48) <= 32 && c0691n2.f(c0593l1A)) || (i16 & 48) == 32);
            objJ3 = c0691n2.J();
            if (zH) {
                objJ3 = new FloatingActionButtonElevation$animateElevation$1$1(c0598m1, c0593l1A, null);
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new FloatingActionButtonElevation$animateElevation$1$1(c0598m1, c0593l1A, null);
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            C0663c.e(c0691n2, c0593l1A, (Function2) objJ3);
            c0691n2.U(1849275366);
            if (i17 > 4) {
            }
            zH2 = z13 | c0691n2.h(c0598m1);
            objJ4 = c0691n2.J();
            if (zH2) {
                objJ4 = new FloatingActionButtonElevation$animateElevation$2$1(mVar2, c0598m1, null);
                c0691n2.d0(objJ4);
            } else {
                objJ4 = new FloatingActionButtonElevation$animateElevation$2$1(mVar2, c0598m1, null);
                c0691n2.d0(objJ4);
            }
            c0691n2.q(false);
            C0663c.e(c0691n2, mVar2, (Function2) objJ4);
            C0380h c0380h4 = c0598m1.f10335e.c;
            c0691n2.q(false);
            c0691n2.q(false);
            int i214 = i213 << 3;
            long j16 = jB2;
            long j17 = jB;
            c0691n = c0691n2;
            androidx.compose.foundation.interaction.m mVar7 = mVar2;
            AbstractC0550c3.d(aVar2, pVarB3, false, w12, j17, j16, f12, ((T.e) c0380h4.f8246b.getValue()).f4783a, null, mVar7, androidx.compose.runtime.internal.b.b(c0691n2, 1249316354, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i215) {
                    if ((i215 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    long j18 = jB2;
                    androidx.compose.ui.text.B bA = Q3.a((O3) ((C0691n) interfaceC0683j2).k(Q3.f9996a), AbstractC2198m.f38986b);
                    final Function2 function3 = function2;
                    AbstractC0581j.n(j18, bA, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1771489750, new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3.1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i216) {
                            if ((i216 & 3) == 2) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = androidx.compose.foundation.layout.j0.a(androidx.compose.ui.m.f11532a, AbstractC2201p.f38994e, AbstractC2201p.c);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                            Function2 function4 = function3;
                            C0691n c0691n5 = (C0691n) interfaceC0683j3;
                            c0691n5.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n5);
                            c0691n5.U(-1323940314);
                            int i217 = c0691n5.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n5.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar3 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n5.X();
                            if (c0691n5.f10797O) {
                                c0691n5.l(aVar3);
                            } else {
                                c0691n5.g0();
                            }
                            C0663c.R(c0691n5, hC, C0775g.f11722f);
                            C0663c.R(c0691n5, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function5 = C0775g.f11723g;
                            if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i217))) {
                                androidx.appcompat.widget.d1.v(i217, c0691n5, i217, function5);
                            }
                            androidx.appcompat.widget.d1.y(c0691n5, aVarL, c0691n5, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function4, c0691n5, 0, false, true);
                            c0691n5.q(false);
                            c0691n5.q(false);
                        }
                    }), interfaceC0683j2, 384);
                }
            }), c0691n, (i213 & 14) | (i214 & 7168) | (57344 & i214) | (i214 & 458752) | (1879048192 & (i213 << 9)), 260);
            pVar4 = pVar3;
            c0593l2 = c0593l1A;
            w3 = w12;
            j3 = j17;
            j9 = j16;
            mVar3 = mVar7;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$4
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
                    AbstractC0603n1.a(aVar, pVar4, w3, j3, j9, c0593l2, mVar3, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
