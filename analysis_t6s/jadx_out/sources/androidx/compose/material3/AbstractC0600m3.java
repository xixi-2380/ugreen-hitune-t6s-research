package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.layout.C0470v;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0600m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10347b;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f10349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f10350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f10351g;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.N.f38634a;
        f10346a = p285y.N.f38637e;
        f10347b = 72;
        c = 16;
        f10348d = 14;
        f10349e = 6;
        f10350f = G2.a.w(20);
        f10351g = 8;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0132 A[PHI: r3 r7 r8 r13 r16
  0x0132: PHI (r3v6 androidx.compose.ui.p) = (r3v3 androidx.compose.ui.p), (r3v2 androidx.compose.ui.p), (r3v2 androidx.compose.ui.p) binds: [B:116:0x015f, B:103:0x012e, B:104:0x0130] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r7v14 boolean) = (r7v3 boolean), (r7v2 boolean), (r7v2 boolean) binds: [B:116:0x015f, B:103:0x012e, B:104:0x0130] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r8v12 long) = (r8v7 long), (r8v6 long), (r8v6 long) binds: [B:116:0x015f, B:103:0x012e, B:104:0x0130] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r13v5 long) = (r13v2 long), (r13v1 long), (r13v1 long) binds: [B:116:0x015f, B:103:0x012e, B:104:0x0130] A[DONT_GENERATE, DONT_INLINE]
  0x0132: PHI (r16v18 int) = (r16v13 int), (r16v20 int), (r16v21 int) binds: [B:116:0x015f, B:103:0x012e, B:104:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x013f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0144  */
    /* JADX WARN: Code duplicated, block: B:112:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0161  */
    /* JADX WARN: Code duplicated, block: B:119:0x016f  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x010f  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Type inference failed for: r13v4, types: [androidx.compose.material3.TabKt$Tab$5, kotlin.jvm.internal.Lambda] */
    public static final void a(final boolean z10, final p051dc.a aVar, androidx.compose.ui.p pVar, boolean z11, long j, long j2, androidx.compose.foundation.interaction.m mVar, final p051dc.o oVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        boolean z12;
        int i11;
        final androidx.compose.ui.p pVar2;
        int i12;
        boolean z13;
        int i13;
        long j3;
        long j9;
        int i14;
        androidx.compose.foundation.interaction.m mVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        Object objJ;
        final androidx.compose.ui.p pVar3;
        long j10;
        final boolean z14;
        int i19;
        final androidx.compose.foundation.interaction.m mVar3;
        long j11;
        final long j12;
        final long j13;
        final androidx.compose.foundation.interaction.m mVar4;
        final boolean z15;
        C0699r0 c0699r0S;
        int i20;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-202735880);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i3 & 6) == 0) {
                i11 = (c0691n.g(z12) ? 4 : 2) | i3;
            } else {
                i11 = i3;
            }
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.h(aVar) ? 32 : 16;
        }
        int i21 = i10 & 4;
        if (i21 == 0) {
            if ((i3 & 384) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i3 & 3072) == 0) {
                    z13 = z11;
                    if (c0691n.g(z13)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        j3 = j;
                        int i22 = c0691n.e(j3) ? 16384 : 8192;
                        i11 |= i22;
                    } else {
                        j3 = j;
                    }
                    i11 |= i22;
                } else {
                    j3 = j;
                }
                if ((196608 & i3) == 0) {
                    j9 = j2;
                    if ((i10 & 32) == 0 || !c0691n.e(j9)) {
                        i20 = DataUtil.SIZE_64K;
                    } else {
                        i20 = 131072;
                    }
                    i11 |= i20;
                } else {
                    j9 = j2;
                }
                i14 = i10 & 64;
                if (i14 != 0) {
                    if ((1572864 & i3) == 0) {
                        mVar2 = mVar;
                        if (c0691n.f(mVar2)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i11 |= i15;
                    }
                    i16 = i11;
                    if ((i10 & 128) != 0) {
                        i17 = i16 | 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (c0691n.h(oVar)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i17 = i16 | i18;
                    } else {
                        i17 = i16;
                    }
                    if ((i17 & 4793491) == 4793490 || !c0691n.z()) {
                        c0691n.P();
                        if ((i3 & 1) != 0 || c0691n.y()) {
                            if (i21 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            }
                            if (i12 != 0) {
                                z13 = true;
                            }
                            if ((i10 & 16) != 0) {
                                j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                                i17 &= -57345;
                            }
                            if ((i10 & 32) != 0) {
                                i17 &= -458753;
                                j9 = j3;
                            }
                            if (i14 != 0) {
                                c0691n.U(1665140773);
                                objJ = c0691n.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = androidx.appcompat.widget.d1.g(c0691n);
                                }
                                c0691n.q(false);
                                pVar3 = pVar2;
                                j10 = j9;
                                z14 = z13;
                                i19 = i17;
                                mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                                j11 = j3;
                            }
                            c0691n.r();
                            final androidx.compose.material.ripple.d dVarA = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                            final boolean z16 = z12;
                            int i23 = i19 >> 12;
                            b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                        if (c0691n2.z()) {
                                            c0691n2.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z16, mVar3, dVarA, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                                    C0455f c0455f = AbstractC0460k.f8726e;
                                    p051dc.o oVar2 = oVar;
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    c0691n3.U(-483455358);
                                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                                    c0691n3.U(-1323940314);
                                    int i25 = c0691n3.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar2 = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                                    c0691n3.X();
                                    if (c0691n3.f10797O) {
                                        c0691n3.l(aVar2);
                                    } else {
                                        c0691n3.g0();
                                    }
                                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function2 = C0775g.f11723g;
                                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i25))) {
                                        androidx.appcompat.widget.d1.v(i25, c0691n3, i25, function2);
                                    }
                                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                                    oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                                    c0691n3.q(false);
                                    androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                                }
                            }), c0691n, (i23 & 112) | (i23 & 14) | 3072 | ((i19 << 6) & 896));
                            j12 = j11;
                            j13 = j10;
                            pVar2 = pVar3;
                            mVar4 = mVar3;
                            z15 = z14;
                        } else {
                            c0691n.N();
                            if ((i10 & 16) != 0) {
                                i17 &= -57345;
                            }
                            if ((i10 & 32) != 0) {
                                i17 &= -458753;
                            }
                        }
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                        c0691n.r();
                        final androidx.compose.foundation.O dVarA2 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                        final boolean z17 = z12;
                        int i24 = i19 >> 12;
                        b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                    if (c0691n2.z()) {
                                        c0691n2.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z17, mVar3, dVarA2, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                                androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                c0691n3.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                                c0691n3.U(-1323940314);
                                int i26 = c0691n3.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar2 = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                                c0691n3.X();
                                if (c0691n3.f10797O) {
                                    c0691n3.l(aVar2);
                                } else {
                                    c0691n3.g0();
                                }
                                C0663c.R(c0691n3, hA, C0775g.f11722f);
                                C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function2 = C0775g.f11723g;
                                if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i26))) {
                                    androidx.appcompat.widget.d1.v(i26, c0691n3, i26, function2);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                                oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                                c0691n3.q(false);
                                androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                            }
                        }), c0691n, (i24 & 112) | (i24 & 14) | 3072 | ((i19 << 6) & 896));
                        j12 = j11;
                        j13 = j10;
                        pVar2 = pVar3;
                        mVar4 = mVar3;
                        z15 = z14;
                    } else {
                        c0691n.N();
                        z15 = z13;
                        j12 = j3;
                        j13 = j9;
                        mVar4 = mVar2;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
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
                                AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 1572864;
                mVar2 = mVar;
                i16 = i11;
                if ((i10 & 128) != 0) {
                    i17 = i16 | 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (c0691n.h(oVar)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i17 = i16 | i18;
                } else {
                    i17 = i16;
                }
                if ((i17 & 4793491) == 4793490) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    final androidx.compose.foundation.O dVarA3 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                    final boolean z18 = z12;
                    int i25 = i19 >> 12;
                    b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z18, mVar3, dVarA3, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                            c0691n3.U(-1323940314);
                            int i27 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar2);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hA, C0775g.f11722f);
                            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n3, i27, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                            c0691n3.q(false);
                            androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                        }
                    }), c0691n, (i25 & 112) | (i25 & 14) | 3072 | ((i19 << 6) & 896));
                    j12 = j11;
                    j13 = j10;
                    pVar2 = pVar3;
                    mVar4 = mVar3;
                    z15 = z14;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    final androidx.compose.foundation.O dVarA4 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                    final boolean z19 = z12;
                    int i26 = i19 >> 12;
                    b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z19, mVar3, dVarA4, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                            c0691n3.U(-1323940314);
                            int i28 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar2);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hA, C0775g.f11722f);
                            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i28))) {
                                androidx.appcompat.widget.d1.v(i28, c0691n3, i28, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                            c0691n3.q(false);
                            androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                        }
                    }), c0691n, (i26 & 112) | (i26 & 14) | 3072 | ((i19 << 6) & 896));
                    j12 = j11;
                    j13 = j10;
                    pVar2 = pVar3;
                    mVar4 = mVar3;
                    z15 = z14;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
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
                            AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            z13 = z11;
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    j3 = j;
                    if (c0691n.e(j3)) {
                    }
                    i11 |= i22;
                } else {
                    j3 = j;
                }
                i11 |= i22;
            } else {
                j3 = j;
            }
            if ((196608 & i3) == 0) {
                j9 = j2;
                if ((i10 & 32) == 0) {
                    i20 = DataUtil.SIZE_64K;
                } else {
                    i20 = DataUtil.SIZE_64K;
                }
                i11 |= i20;
            } else {
                j9 = j2;
            }
            i14 = i10 & 64;
            if (i14 != 0) {
                if ((1572864 & i3) == 0) {
                    mVar2 = mVar;
                    if (c0691n.f(mVar2)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i11 |= i15;
                }
                i16 = i11;
                if ((i10 & 128) != 0) {
                    i17 = i16 | 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (c0691n.h(oVar)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i17 = i16 | i18;
                } else {
                    i17 = i16;
                }
                if ((i17 & 4793491) == 4793490) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    final androidx.compose.foundation.O dVarA5 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                    final boolean z110 = z12;
                    int i27 = i19 >> 12;
                    b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z110, mVar3, dVarA5, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                            c0691n3.U(-1323940314);
                            int i29 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar2);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hA, C0775g.f11722f);
                            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i29))) {
                                androidx.appcompat.widget.d1.v(i29, c0691n3, i29, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                            c0691n3.q(false);
                            androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                        }
                    }), c0691n, (i27 & 112) | (i27 & 14) | 3072 | ((i19 << 6) & 896));
                    j12 = j11;
                    j13 = j10;
                    pVar2 = pVar3;
                    mVar4 = mVar3;
                    z15 = z14;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    final androidx.compose.foundation.O dVarA6 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                    final boolean z111 = z12;
                    int i28 = i19 >> 12;
                    b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z111, mVar3, dVarA6, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                            c0691n3.U(-1323940314);
                            int i210 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar2);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hA, C0775g.f11722f);
                            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i210))) {
                                androidx.appcompat.widget.d1.v(i210, c0691n3, i210, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                            c0691n3.q(false);
                            androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                        }
                    }), c0691n, (i28 & 112) | (i28 & 14) | 3072 | ((i19 << 6) & 896));
                    j12 = j11;
                    j13 = j10;
                    pVar2 = pVar3;
                    mVar4 = mVar3;
                    z15 = z14;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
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
                            AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 1572864;
            mVar2 = mVar;
            i16 = i11;
            if ((i10 & 128) != 0) {
                i17 = i16 | 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n.h(oVar)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i17 = i16 | i18;
            } else {
                i17 = i16;
            }
            if ((i17 & 4793491) == 4793490) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                final androidx.compose.foundation.O dVarA7 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                final boolean z112 = z12;
                int i29 = i19 >> 12;
                b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z112, mVar3, dVarA7, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                        c0691n3.U(-1323940314);
                        int i211 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar2 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar2);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i211))) {
                            androidx.appcompat.widget.d1.v(i211, c0691n3, i211, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                        c0691n3.q(false);
                        androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                    }
                }), c0691n, (i29 & 112) | (i29 & 14) | 3072 | ((i19 << 6) & 896));
                j12 = j11;
                j13 = j10;
                pVar2 = pVar3;
                mVar4 = mVar3;
                z15 = z14;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                final androidx.compose.foundation.O dVarA8 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                final boolean z113 = z12;
                int i210 = i19 >> 12;
                b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z113, mVar3, dVarA8, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                        c0691n3.U(-1323940314);
                        int i212 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar2 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar2);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i212))) {
                            androidx.appcompat.widget.d1.v(i212, c0691n3, i212, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                        c0691n3.q(false);
                        androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                    }
                }), c0691n, (i210 & 112) | (i210 & 14) | 3072 | ((i19 << 6) & 896));
                j12 = j11;
                j13 = j10;
                pVar2 = pVar3;
                mVar4 = mVar3;
                z15 = z14;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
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
                        AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        pVar2 = pVar;
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i3 & 3072) == 0) {
                z13 = z11;
                if (c0691n.g(z13)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    j3 = j;
                    if (c0691n.e(j3)) {
                    }
                    i11 |= i22;
                } else {
                    j3 = j;
                }
                i11 |= i22;
            } else {
                j3 = j;
            }
            if ((196608 & i3) == 0) {
                j9 = j2;
                if ((i10 & 32) == 0) {
                    i20 = DataUtil.SIZE_64K;
                } else {
                    i20 = DataUtil.SIZE_64K;
                }
                i11 |= i20;
            } else {
                j9 = j2;
            }
            i14 = i10 & 64;
            if (i14 != 0) {
                if ((1572864 & i3) == 0) {
                    mVar2 = mVar;
                    if (c0691n.f(mVar2)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i11 |= i15;
                }
                i16 = i11;
                if ((i10 & 128) != 0) {
                    i17 = i16 | 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (c0691n.h(oVar)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i17 = i16 | i18;
                } else {
                    i17 = i16;
                }
                if ((i17 & 4793491) == 4793490) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    final androidx.compose.foundation.O dVarA9 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                    final boolean z114 = z12;
                    int i211 = i19 >> 12;
                    b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z114, mVar3, dVarA9, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                            c0691n3.U(-1323940314);
                            int i213 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar2);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hA, C0775g.f11722f);
                            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i213))) {
                                androidx.appcompat.widget.d1.v(i213, c0691n3, i213, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                            c0691n3.q(false);
                            androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                        }
                    }), c0691n, (i211 & 112) | (i211 & 14) | 3072 | ((i19 << 6) & 896));
                    j12 = j11;
                    j13 = j10;
                    pVar2 = pVar3;
                    mVar4 = mVar3;
                    z15 = z14;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                        if ((i10 & 16) != 0) {
                            j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                            i17 &= -57345;
                        }
                        if ((i10 & 32) != 0) {
                            i17 &= -458753;
                            j9 = j3;
                        }
                        if (i14 != 0) {
                            c0691n.U(1665140773);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            i19 = i17;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            j11 = j3;
                        } else {
                            pVar3 = pVar2;
                            j10 = j9;
                            z14 = z13;
                            j11 = j3;
                            i19 = i17;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    final androidx.compose.foundation.O dVarA10 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                    final boolean z115 = z12;
                    int i212 = i19 >> 12;
                    b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z115, mVar3, dVarA10, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                            c0691n3.U(-1323940314);
                            int i214 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar2);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hA, C0775g.f11722f);
                            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i214))) {
                                androidx.appcompat.widget.d1.v(i214, c0691n3, i214, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                            oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                            c0691n3.q(false);
                            androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                        }
                    }), c0691n, (i212 & 112) | (i212 & 14) | 3072 | ((i19 << 6) & 896));
                    j12 = j11;
                    j13 = j10;
                    pVar2 = pVar3;
                    mVar4 = mVar3;
                    z15 = z14;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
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
                            AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 1572864;
            mVar2 = mVar;
            i16 = i11;
            if ((i10 & 128) != 0) {
                i17 = i16 | 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n.h(oVar)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i17 = i16 | i18;
            } else {
                i17 = i16;
            }
            if ((i17 & 4793491) == 4793490) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                final androidx.compose.foundation.O dVarA11 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                final boolean z116 = z12;
                int i213 = i19 >> 12;
                b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z116, mVar3, dVarA11, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                        c0691n3.U(-1323940314);
                        int i215 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar2 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar2);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i215))) {
                            androidx.appcompat.widget.d1.v(i215, c0691n3, i215, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                        c0691n3.q(false);
                        androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                    }
                }), c0691n, (i213 & 112) | (i213 & 14) | 3072 | ((i19 << 6) & 896));
                j12 = j11;
                j13 = j10;
                pVar2 = pVar3;
                mVar4 = mVar3;
                z15 = z14;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                final androidx.compose.foundation.O dVarA12 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                final boolean z117 = z12;
                int i214 = i19 >> 12;
                b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z117, mVar3, dVarA12, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                        c0691n3.U(-1323940314);
                        int i216 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar2 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar2);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i216))) {
                            androidx.appcompat.widget.d1.v(i216, c0691n3, i216, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                        c0691n3.q(false);
                        androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                    }
                }), c0691n, (i214 & 112) | (i214 & 14) | 3072 | ((i19 << 6) & 896));
                j12 = j11;
                j13 = j10;
                pVar2 = pVar3;
                mVar4 = mVar3;
                z15 = z14;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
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
                        AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 3072;
        z13 = z11;
        if ((i3 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                j3 = j;
                if (c0691n.e(j3)) {
                }
                i11 |= i22;
            } else {
                j3 = j;
            }
            i11 |= i22;
        } else {
            j3 = j;
        }
        if ((196608 & i3) == 0) {
            j9 = j2;
            if ((i10 & 32) == 0) {
                i20 = DataUtil.SIZE_64K;
            } else {
                i20 = DataUtil.SIZE_64K;
            }
            i11 |= i20;
        } else {
            j9 = j2;
        }
        i14 = i10 & 64;
        if (i14 != 0) {
            if ((1572864 & i3) == 0) {
                mVar2 = mVar;
                if (c0691n.f(mVar2)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i11 |= i15;
            }
            i16 = i11;
            if ((i10 & 128) != 0) {
                i17 = i16 | 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n.h(oVar)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i17 = i16 | i18;
            } else {
                i17 = i16;
            }
            if ((i17 & 4793491) == 4793490) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                final androidx.compose.foundation.O dVarA13 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                final boolean z118 = z12;
                int i215 = i19 >> 12;
                b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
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
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z118, mVar3, dVarA13, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                        c0691n3.U(-1323940314);
                        int i217 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar2 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar2);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i217))) {
                            androidx.appcompat.widget.d1.v(i217, c0691n3, i217, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                        c0691n3.q(false);
                        androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                    }
                }), c0691n, (i215 & 112) | (i215 & 14) | 3072 | ((i19 << 6) & 896));
                j12 = j11;
                j13 = j10;
                pVar2 = pVar3;
                mVar4 = mVar3;
                z15 = z14;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                    if ((i10 & 16) != 0) {
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i17 &= -57345;
                    }
                    if ((i10 & 32) != 0) {
                        i17 &= -458753;
                        j9 = j3;
                    }
                    if (i14 != 0) {
                        c0691n.U(1665140773);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        i19 = i17;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        j11 = j3;
                    } else {
                        pVar3 = pVar2;
                        j10 = j9;
                        z14 = z13;
                        j11 = j3;
                        i19 = i17;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                final androidx.compose.foundation.O dVarA14 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
                final boolean z119 = z12;
                int i216 = i19 >> 12;
                b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i217) {
                        if ((i217 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z119, mVar3, dVarA14, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                        c0691n3.U(-1323940314);
                        int i218 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar2 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar2);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i218))) {
                            androidx.appcompat.widget.d1.v(i218, c0691n3, i218, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                        c0691n3.q(false);
                        androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                    }
                }), c0691n, (i216 & 112) | (i216 & 14) | 3072 | ((i19 << 6) & 896));
                j12 = j11;
                j13 = j10;
                pVar2 = pVar3;
                mVar4 = mVar3;
                z15 = z14;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i217) {
                        AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 1572864;
        mVar2 = mVar;
        i16 = i11;
        if ((i10 & 128) != 0) {
            i17 = i16 | 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (c0691n.h(oVar)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i17 = i16 | i18;
        } else {
            i17 = i16;
        }
        if ((i17 & 4793491) == 4793490) {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    z13 = true;
                }
                if ((i10 & 16) != 0) {
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i17 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    i17 &= -458753;
                    j9 = j3;
                }
                if (i14 != 0) {
                    c0691n.U(1665140773);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    i19 = i17;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    j11 = j3;
                } else {
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    j11 = j3;
                    i19 = i17;
                    mVar3 = mVar2;
                }
            } else {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    z13 = true;
                }
                if ((i10 & 16) != 0) {
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i17 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    i17 &= -458753;
                    j9 = j3;
                }
                if (i14 != 0) {
                    c0691n.U(1665140773);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    i19 = i17;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    j11 = j3;
                } else {
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    j11 = j3;
                    i19 = i17;
                    mVar3 = mVar2;
                }
            }
            c0691n.r();
            final androidx.compose.foundation.O dVarA15 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
            final boolean z1110 = z12;
            int i217 = i19 >> 12;
            b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i218) {
                    if ((i218 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z1110, mVar3, dVarA15, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                    C0455f c0455f = AbstractC0460k.f8726e;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                    c0691n3.U(-1323940314);
                    int i219 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar2);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i219))) {
                        androidx.appcompat.widget.d1.v(i219, c0691n3, i219, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                    c0691n3.q(false);
                    androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                }
            }), c0691n, (i217 & 112) | (i217 & 14) | 3072 | ((i19 << 6) & 896));
            j12 = j11;
            j13 = j10;
            pVar2 = pVar3;
            mVar4 = mVar3;
            z15 = z14;
        } else {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    z13 = true;
                }
                if ((i10 & 16) != 0) {
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i17 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    i17 &= -458753;
                    j9 = j3;
                }
                if (i14 != 0) {
                    c0691n.U(1665140773);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    i19 = i17;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    j11 = j3;
                } else {
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    j11 = j3;
                    i19 = i17;
                    mVar3 = mVar2;
                }
            } else {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    z13 = true;
                }
                if ((i10 & 16) != 0) {
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i17 &= -57345;
                }
                if ((i10 & 32) != 0) {
                    i17 &= -458753;
                    j9 = j3;
                }
                if (i14 != 0) {
                    c0691n.U(1665140773);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    i19 = i17;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    j11 = j3;
                } else {
                    pVar3 = pVar2;
                    j10 = j9;
                    z14 = z13;
                    j11 = j3;
                    i19 = i17;
                    mVar3 = mVar2;
                }
            }
            c0691n.r();
            final androidx.compose.foundation.O dVarA16 = androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, j11, c0691n, ((i19 >> 6) & 896) | 6, 2);
            final boolean z1111 = z12;
            int i218 = i19 >> 12;
            b(j11, j10, z10, androidx.compose.runtime.internal.b.b(c0691n, -551896140, new Function2() { // from class: androidx.compose.material3.TabKt$Tab$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i219) {
                    if ((i219 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.a(pVar3, z1111, mVar3, dVarA16, z14, new androidx.compose.ui.semantics.h(4), aVar).f0(androidx.compose.foundation.layout.j0.f8717a);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
                    C0455f c0455f = AbstractC0460k.f8726e;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, gVar, c0691n3);
                    c0691n3.U(-1323940314);
                    int i2110 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar2);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i2110))) {
                        androidx.appcompat.widget.d1.v(i2110, c0691n3, i2110, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                    c0691n3.q(false);
                    androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                }
            }), c0691n, (i218 & 112) | (i218 & 14) | 3072 | ((i19 << 6) & 896));
            j12 = j11;
            j13 = j10;
            pVar2 = pVar3;
            mVar4 = mVar3;
            z15 = z14;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$Tab$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i219) {
                    AbstractC0600m3.a(z10, aVar, pVar2, z15, j12, j13, mVar4, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void b(final long j, final long j2, final boolean z10, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(735731848);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.e(j) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.e(j2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.g(z10) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            int i11 = i10 >> 6;
            androidx.compose.animation.core.W wA = AbstractC0374b.A(Boolean.valueOf(z10), null, c0691n, i11 & 14, 2);
            C0682i0 c0682i0 = wA.c;
            TabKt$TabTransition$color$2 tabKt$TabTransition$color$2 = new p051dc.o() { // from class: androidx.compose.material3.TabKt$TabTransition$color$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i12) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-899623535);
                    androidx.compose.animation.core.Y y6 = t3.c(Boolean.FALSE, Boolean.TRUE) ? new androidx.compose.animation.core.Y(150, 100, AbstractC0393v.f8275d) : AbstractC0374b.x(100, 0, AbstractC0393v.f8275d, 2);
                    c0691n2.q(false);
                    return y6;
                }
            };
            c0691n.U(-1939694975);
            boolean zBooleanValue = ((Boolean) c0682i0.getValue()).booleanValue();
            c0691n.U(-1997025499);
            long j3 = zBooleanValue ? j : j2;
            c0691n.q(false);
            androidx.compose.ui.graphics.colorspace.c cVarF = C0737u.f(j3);
            c0691n.U(1157296644);
            boolean zF = c0691n.f(cVarF);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = (androidx.compose.animation.core.Z) androidx.compose.animation.r.f8295a.invoke(cVarF);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.animation.core.Z z11 = (androidx.compose.animation.core.Z) objJ;
            c0691n.U(-142660079);
            boolean zBooleanValue2 = ((Boolean) wA.b()).booleanValue();
            c0691n.U(-1997025499);
            long j9 = zBooleanValue2 ? j : j2;
            c0691n.q(false);
            C0737u c0737u = new C0737u(j9);
            boolean zBooleanValue3 = ((Boolean) c0682i0.getValue()).booleanValue();
            c0691n.U(-1997025499);
            long j10 = zBooleanValue3 ? j : j2;
            c0691n.q(false);
            androidx.compose.animation.core.V vQ = AbstractC0374b.q(wA, c0737u, new C0737u(j10), (InterfaceC0394w) tabKt$TabTransition$color$2.invoke((Object) wA.c(), (Object) c0691n, (Object) 0), z11, c0691n);
            c0691n.q(false);
            c0691n.q(false);
            C0663c.a(androidx.compose.foundation.text.o.f(((C0737u) vQ.f8187h.getValue()).f11265a, AbstractC0640v0.f10525a), function2, c0691n, (i11 & 112) | 8);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$TabTransition$1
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
                    AbstractC0600m3.b(j, j2, z10, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0170  */
    /* JADX WARN: Code duplicated, block: B:74:0x0190  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a7  */
    public static final void c(final Function2 function2, final Function2 function3, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(514131524);
        if ((i3 & 6) == 0) {
            i10 = i3 | (c0691n.h(function2) ? 4 : 2);
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(150513508);
            int i14 = i10 & 14;
            boolean z12 = (i14 == 4) | ((i10 & 112) == 32);
            Object objJ = c0691n.J();
            if (z12 || objJ == C0681i.f10754a) {
                objJ = new C0595l3(function2, function3);
                c0691n.d0(objJ);
            }
            androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ;
            c0691n.q(false);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function4 = C0775g.f11722f;
            C0663c.R(c0691n, h10, function4);
            Function2 function5 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function5);
            Function2 function6 = C0775g.f11723g;
            if (c0691n.f10797O) {
                i11 = i10;
            } else {
                i11 = i10;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                c0691n.U(720851373);
                if (function2 != null) {
                    androidx.compose.ui.p pVarP = AbstractC0451b.p(AbstractC0760q.k(mVar, "text"), c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
                    c0691n.U(-1323940314);
                    i13 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarP);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC, function4);
                    C0663c.R(c0691n, interfaceC0688l0M2, function5);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                        androidx.appcompat.widget.d1.v(i13, c0691n, i13, function6);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                    z10 = false;
                    androidx.appcompat.widget.d1.x(i14, function2, c0691n, false, true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    z10 = false;
                }
                c0691n.q(z10);
                c0691n.U(150513400);
                if (function3 != null) {
                    androidx.compose.ui.p pVarK = AbstractC0760q.k(mVar, "icon");
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, z10, c0691n);
                    c0691n.U(-1323940314);
                    i12 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarK);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC2, function4);
                    C0663c.R(c0691n, interfaceC0688l0M3, function5);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                        androidx.appcompat.widget.d1.v(i12, c0691n, i12, function6);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                    z11 = true;
                    z10 = false;
                    androidx.appcompat.widget.d1.x((i11 >> 3) & 14, function3, c0691n, false, true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    z11 = true;
                }
                androidx.appcompat.widget.d1.A(c0691n, z10, z10, z11, z10);
            }
            androidx.appcompat.widget.d1.v(i15, c0691n, i15, function6);
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            c0691n.U(720851373);
            if (function2 != null) {
                androidx.compose.ui.p pVarP2 = AbstractC0451b.p(AbstractC0760q.k(mVar, "text"), c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i13 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarP2);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC3, function4);
                C0663c.R(c0691n, interfaceC0688l0M4, function5);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function6);
                } else {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function6);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
                z10 = false;
                androidx.appcompat.widget.d1.x(i14, function2, c0691n, false, true);
                c0691n.q(false);
                c0691n.q(false);
            } else {
                z10 = false;
            }
            c0691n.q(z10);
            c0691n.U(150513400);
            if (function3 != null) {
                androidx.compose.ui.p pVarK2 = AbstractC0760q.k(mVar, "icon");
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(iVar, z10, c0691n);
                c0691n.U(-1323940314);
                i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarK2);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC4, function4);
                C0663c.R(c0691n, interfaceC0688l0M5, function5);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function6);
                } else {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function6);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
                z11 = true;
                z10 = false;
                androidx.appcompat.widget.d1.x((i11 >> 3) & 14, function3, c0691n, false, true);
                c0691n.q(false);
                c0691n.q(false);
            } else {
                z11 = true;
            }
            androidx.appcompat.widget.d1.A(c0691n, z10, z10, z11, z10);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabKt$TabBaselineLayout$3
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
                    AbstractC0600m3.c(function2, function3, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
