package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.C0388p;
import androidx.compose.animation.core.C0392u;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p285y.AbstractC2190e;
import p285y.AbstractC2210z;

/* JADX INFO: renamed from: androidx.compose.material3.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0599m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.ui.p f10339b;
    public static final float c = 240;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10340d = AbstractC2210z.c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f10341e = AbstractC2190e.c - (AbstractC2190e.f38792b * 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0388p f10342f = new C0388p(0.2f, CropImageView.DEFAULT_ASPECT_RATIO, 0.8f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0388p f10343g = new C0388p(0.4f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0388p f10344h = new C0388p(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0.65f, 1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0388p f10345i = new C0388p(0.1f, CropImageView.DEFAULT_ASPECT_RATIO, 0.45f, 1.0f);
    public static final C0388p j = new C0388p(0.4f, CropImageView.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);

    static {
        float f10 = 10;
        f10338a = f10;
        f10339b = AbstractC0451b.p(androidx.compose.ui.semantics.n.b(AbstractC0760q.j(androidx.compose.ui.m.f11532a, new p051dc.o() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1
            @Override // p051dc.o
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m237invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
            }

            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final androidx.compose.ui.layout.I m237invoke3p2s80s(androidx.compose.ui.layout.J j2, androidx.compose.ui.layout.G g3, long j3) {
                final int iL = j2.L(AbstractC0599m2.f10338a);
                int i3 = iL * 2;
                final androidx.compose.ui.layout.V vC = g3.C(kotlin.reflect.full.a.M(0, i3, j3));
                return j2.S(vC.f11483a, vC.f11484b - i3, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1.1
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
                        androidx.compose.ui.layout.U.d(u3, vC, 0, -iL);
                    }
                });
            }
        }), true, new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$2
            public final void invoke(androidx.compose.ui.semantics.v vVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.v) obj);
                return kotlin.m.f33901a;
            }
        }), CropImageView.DEFAULT_ASPECT_RATIO, f10, 1);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0133  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:110:0x015e  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x009e  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9 A[PHI: r2 r5 r6 r10 r11
  0x00e9: PHI (r2v25 int) = (r2v19 int), (r2v27 int), (r2v28 int) binds: [B:96:0x0111, B:83:0x00e5, B:84:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r5v13 androidx.compose.ui.p) = (r5v3 androidx.compose.ui.p), (r5v2 androidx.compose.ui.p), (r5v2 androidx.compose.ui.p) binds: [B:96:0x0111, B:83:0x00e5, B:84:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r6v14 long) = (r6v7 long), (r6v6 long), (r6v6 long) binds: [B:96:0x0111, B:83:0x00e5, B:84:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r10v7 float) = (r10v3 float), (r10v2 float), (r10v2 float) binds: [B:96:0x0111, B:83:0x00e5, B:84:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r11v11 long) = (r11v7 long), (r11v6 long), (r11v6 long) binds: [B:96:0x0111, B:83:0x00e5, B:84:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    public static final void a(final float f10, androidx.compose.ui.p pVar, long j2, float f11, long j3, int i3, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.p pVar2;
        long jA;
        int i13;
        float f12;
        int i14;
        long jB;
        int i15;
        int i16;
        int i17;
        int i18;
        float f13;
        long j9;
        int i19;
        androidx.compose.ui.p pVar3;
        long j10;
        boolean z10;
        Object objJ;
        C0691n c0691n;
        final androidx.compose.ui.p pVar4;
        final long j11;
        final float f14;
        final long j12;
        final int i20;
        C0699r0 c0699r0S;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1472321743);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c0691n2.c(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 == 0) {
            if ((i10 & 48) == 0) {
                pVar2 = pVar;
                i12 |= c0691n2.f(pVar2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i11 & 4) == 0) {
                    jA = j2;
                    int i22 = c0691n2.e(jA) ? 256 : 128;
                    i12 |= i22;
                } else {
                    jA = j2;
                }
                i12 |= i22;
            } else {
                jA = j2;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    f12 = f11;
                    if (c0691n2.c(f12)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jB = j3;
                        int i23 = c0691n2.e(jB) ? 16384 : 8192;
                        i12 |= i23;
                    } else {
                        jB = j3;
                    }
                    i12 |= i23;
                } else {
                    jB = j3;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        i16 = i3;
                        if (c0691n2.d(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = DataUtil.SIZE_64K;
                        }
                        i12 |= i17;
                    }
                    if ((74899 & i12) == 74898 || !c0691n2.z()) {
                        c0691n2.P();
                        if ((i10 & 1) != 0 || c0691n2.y()) {
                            if (i21 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            }
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                                jA = AbstractC0594l2.a(c0691n2);
                            }
                            if (i13 != 0) {
                                f12 = AbstractC0594l2.f10323a;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                jB = AbstractC0594l2.b(c0691n2);
                            }
                            if (i15 != 0) {
                                float f15 = AbstractC0594l2.f10323a;
                                i18 = i12;
                                f13 = f12;
                                j9 = jB;
                                i19 = 0;
                                pVar3 = pVar2;
                                j10 = jA;
                            }
                            c0691n2.r();
                            c0691n2.U(821871588);
                            if ((i18 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objJ = c0691n2.J();
                            if (z10 || objJ == C0681i.f10754a) {
                                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Float invoke() {
                                        return Float.valueOf(f10);
                                    }
                                };
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n = c0691n2;
                            long j13 = j9;
                            b((p051dc.a) objJ, pVar3, j10, f13, j13, i19, c0691n, i18 & 524272, 0);
                            pVar4 = pVar3;
                            j11 = j10;
                            f14 = f13;
                            j12 = j13;
                            i20 = i19;
                        } else {
                            c0691n2.N();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                        }
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                        c0691n2.r();
                        c0691n2.U(821871588);
                        if ((i18 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objJ = c0691n2.J();
                        if (z10) {
                            objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(f10);
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(f10);
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n = c0691n2;
                        long j14 = j9;
                        b((p051dc.a) objJ, pVar3, j10, f13, j14, i19, c0691n, i18 & 524272, 0);
                        pVar4 = pVar3;
                        j11 = j10;
                        f14 = f13;
                        j12 = j14;
                        i20 = i19;
                    } else {
                        c0691n2.N();
                        c0691n = c0691n2;
                        pVar4 = pVar2;
                        j11 = jA;
                        f14 = f12;
                        j12 = jB;
                        i20 = i16;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                                AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                            }
                        };
                    }
                }
                i12 |= 196608;
                i16 = i3;
                if ((74899 & i12) == 74898) {
                    c0691n2.P();
                    if ((i10 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f16 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f17 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    }
                    c0691n2.r();
                    c0691n2.U(821871588);
                    if ((i18 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n = c0691n2;
                    long j15 = j9;
                    b((p051dc.a) objJ, pVar3, j10, f13, j15, i19, c0691n, i18 & 524272, 0);
                    pVar4 = pVar3;
                    j11 = j10;
                    f14 = f13;
                    j12 = j15;
                    i20 = i19;
                } else {
                    c0691n2.P();
                    if ((i10 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f18 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f19 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    }
                    c0691n2.r();
                    c0691n2.U(821871588);
                    if ((i18 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n = c0691n2;
                    long j16 = j9;
                    b((p051dc.a) objJ, pVar3, j10, f13, j16, i19, c0691n, i18 & 524272, 0);
                    pVar4 = pVar3;
                    j11 = j10;
                    f14 = f13;
                    j12 = j16;
                    i20 = i19;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                            AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 3072;
            f12 = f11;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    jB = j3;
                    if (c0691n2.e(jB)) {
                    }
                    i12 |= i23;
                } else {
                    jB = j3;
                }
                i12 |= i23;
            } else {
                jB = j3;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    i16 = i3;
                    if (c0691n2.d(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = DataUtil.SIZE_64K;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    c0691n2.P();
                    if ((i10 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f110 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f111 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    }
                    c0691n2.r();
                    c0691n2.U(821871588);
                    if ((i18 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n = c0691n2;
                    long j17 = j9;
                    b((p051dc.a) objJ, pVar3, j10, f13, j17, i19, c0691n, i18 & 524272, 0);
                    pVar4 = pVar3;
                    j11 = j10;
                    f14 = f13;
                    j12 = j17;
                    i20 = i19;
                } else {
                    c0691n2.P();
                    if ((i10 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f112 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f113 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    }
                    c0691n2.r();
                    c0691n2.U(821871588);
                    if ((i18 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n = c0691n2;
                    long j18 = j9;
                    b((p051dc.a) objJ, pVar3, j10, f13, j18, i19, c0691n, i18 & 524272, 0);
                    pVar4 = pVar3;
                    j11 = j10;
                    f14 = f13;
                    j12 = j18;
                    i20 = i19;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                            AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 196608;
            i16 = i3;
            if ((74899 & i12) == 74898) {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f114 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f115 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                }
                c0691n2.r();
                c0691n2.U(821871588);
                if ((i18 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j19 = j9;
                b((p051dc.a) objJ, pVar3, j10, f13, j19, i19, c0691n, i18 & 524272, 0);
                pVar4 = pVar3;
                j11 = j10;
                f14 = f13;
                j12 = j19;
                i20 = i19;
            } else {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f116 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f117 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                }
                c0691n2.r();
                c0691n2.U(821871588);
                if ((i18 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j110 = j9;
                b((p051dc.a) objJ, pVar3, j10, f13, j110, i19, c0691n, i18 & 524272, 0);
                pVar4 = pVar3;
                j11 = j10;
                f14 = f13;
                j12 = j110;
                i20 = i19;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                        AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 48;
        pVar2 = pVar;
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                jA = j2;
                if (c0691n2.e(jA)) {
                }
                i12 |= i22;
            } else {
                jA = j2;
            }
            i12 |= i22;
        } else {
            jA = j2;
        }
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                f12 = f11;
                if (c0691n2.c(f12)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    jB = j3;
                    if (c0691n2.e(jB)) {
                    }
                    i12 |= i23;
                } else {
                    jB = j3;
                }
                i12 |= i23;
            } else {
                jB = j3;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    i16 = i3;
                    if (c0691n2.d(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = DataUtil.SIZE_64K;
                    }
                    i12 |= i17;
                }
                if ((74899 & i12) == 74898) {
                    c0691n2.P();
                    if ((i10 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f118 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f119 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    }
                    c0691n2.r();
                    c0691n2.U(821871588);
                    if ((i18 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n = c0691n2;
                    long j111 = j9;
                    b((p051dc.a) objJ, pVar3, j10, f13, j111, i19, c0691n, i18 & 524272, 0);
                    pVar4 = pVar3;
                    j11 = j10;
                    f14 = f13;
                    j12 = j111;
                    i20 = i19;
                } else {
                    c0691n2.P();
                    if ((i10 & 1) != 0) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f1110 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    } else {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n2);
                        }
                        if (i13 != 0) {
                            f12 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n2);
                        }
                        if (i15 != 0) {
                            float f1111 = AbstractC0594l2.f10323a;
                            i18 = i12;
                            f13 = f12;
                            j9 = jB;
                            i19 = 0;
                            pVar3 = pVar2;
                            j10 = jA;
                        } else {
                            i18 = i12;
                            j9 = jB;
                            i19 = i16;
                            pVar3 = pVar2;
                            j10 = jA;
                            f13 = f12;
                        }
                    }
                    c0691n2.r();
                    c0691n2.U(821871588);
                    if ((i18 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n = c0691n2;
                    long j112 = j9;
                    b((p051dc.a) objJ, pVar3, j10, f13, j112, i19, c0691n, i18 & 524272, 0);
                    pVar4 = pVar3;
                    j11 = j10;
                    f14 = f13;
                    j12 = j112;
                    i20 = i19;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                            AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 196608;
            i16 = i3;
            if ((74899 & i12) == 74898) {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1112 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1113 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                }
                c0691n2.r();
                c0691n2.U(821871588);
                if ((i18 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j113 = j9;
                b((p051dc.a) objJ, pVar3, j10, f13, j113, i19, c0691n, i18 & 524272, 0);
                pVar4 = pVar3;
                j11 = j10;
                f14 = f13;
                j12 = j113;
                i20 = i19;
            } else {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1114 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1115 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                }
                c0691n2.r();
                c0691n2.U(821871588);
                if ((i18 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j114 = j9;
                b((p051dc.a) objJ, pVar3, j10, f13, j114, i19, c0691n, i18 & 524272, 0);
                pVar4 = pVar3;
                j11 = j10;
                f14 = f13;
                j12 = j114;
                i20 = i19;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                        AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 3072;
        f12 = f11;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                jB = j3;
                if (c0691n2.e(jB)) {
                }
                i12 |= i23;
            } else {
                jB = j3;
            }
            i12 |= i23;
        } else {
            jB = j3;
        }
        i15 = i11 & 32;
        if (i15 != 0) {
            if ((196608 & i10) == 0) {
                i16 = i3;
                if (c0691n2.d(i16)) {
                    i17 = 131072;
                } else {
                    i17 = DataUtil.SIZE_64K;
                }
                i12 |= i17;
            }
            if ((74899 & i12) == 74898) {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1116 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1117 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                }
                c0691n2.r();
                c0691n2.U(821871588);
                if ((i18 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j115 = j9;
                b((p051dc.a) objJ, pVar3, j10, f13, j115, i19, c0691n, i18 & 524272, 0);
                pVar4 = pVar3;
                j11 = j10;
                f14 = f13;
                j12 = j115;
                i20 = i19;
            } else {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1118 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n2);
                    }
                    if (i13 != 0) {
                        f12 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n2);
                    }
                    if (i15 != 0) {
                        float f1119 = AbstractC0594l2.f10323a;
                        i18 = i12;
                        f13 = f12;
                        j9 = jB;
                        i19 = 0;
                        pVar3 = pVar2;
                        j10 = jA;
                    } else {
                        i18 = i12;
                        j9 = jB;
                        i19 = i16;
                        pVar3 = pVar2;
                        j10 = jA;
                        f13 = f12;
                    }
                }
                c0691n2.r();
                c0691n2.U(821871588);
                if ((i18 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j116 = j9;
                b((p051dc.a) objJ, pVar3, j10, f13, j116, i19, c0691n, i18 & 524272, 0);
                pVar4 = pVar3;
                j11 = j10;
                f14 = f13;
                j12 = j116;
                i20 = i19;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                        AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 196608;
        i16 = i3;
        if ((74899 & i12) == 74898) {
            c0691n2.P();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n2);
                }
                if (i13 != 0) {
                    f12 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n2);
                }
                if (i15 != 0) {
                    float f11110 = AbstractC0594l2.f10323a;
                    i18 = i12;
                    f13 = f12;
                    j9 = jB;
                    i19 = 0;
                    pVar3 = pVar2;
                    j10 = jA;
                } else {
                    i18 = i12;
                    j9 = jB;
                    i19 = i16;
                    pVar3 = pVar2;
                    j10 = jA;
                    f13 = f12;
                }
            } else {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n2);
                }
                if (i13 != 0) {
                    f12 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n2);
                }
                if (i15 != 0) {
                    float f11111 = AbstractC0594l2.f10323a;
                    i18 = i12;
                    f13 = f12;
                    j9 = jB;
                    i19 = 0;
                    pVar3 = pVar2;
                    j10 = jA;
                } else {
                    i18 = i12;
                    j9 = jB;
                    i19 = i16;
                    pVar3 = pVar2;
                    j10 = jA;
                    f13 = f12;
                }
            }
            c0691n2.r();
            c0691n2.U(821871588);
            if ((i18 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n2.J();
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            c0691n = c0691n2;
            long j117 = j9;
            b((p051dc.a) objJ, pVar3, j10, f13, j117, i19, c0691n, i18 & 524272, 0);
            pVar4 = pVar3;
            j11 = j10;
            f14 = f13;
            j12 = j117;
            i20 = i19;
        } else {
            c0691n2.P();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n2);
                }
                if (i13 != 0) {
                    f12 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n2);
                }
                if (i15 != 0) {
                    float f11112 = AbstractC0594l2.f10323a;
                    i18 = i12;
                    f13 = f12;
                    j9 = jB;
                    i19 = 0;
                    pVar3 = pVar2;
                    j10 = jA;
                } else {
                    i18 = i12;
                    j9 = jB;
                    i19 = i16;
                    pVar3 = pVar2;
                    j10 = jA;
                    f13 = f12;
                }
            } else {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n2);
                }
                if (i13 != 0) {
                    f12 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n2);
                }
                if (i15 != 0) {
                    float f11113 = AbstractC0594l2.f10323a;
                    i18 = i12;
                    f13 = f12;
                    j9 = jB;
                    i19 = 0;
                    pVar3 = pVar2;
                    j10 = jA;
                } else {
                    i18 = i12;
                    j9 = jB;
                    i19 = i16;
                    pVar3 = pVar2;
                    j10 = jA;
                    f13 = f12;
                }
            }
            c0691n2.r();
            c0691n2.U(821871588);
            if ((i18 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n2.J();
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            c0691n = c0691n2;
            long j118 = j9;
            b((p051dc.a) objJ, pVar3, j10, f13, j118, i19, c0691n, i18 & 524272, 0);
            pVar4 = pVar3;
            j11 = j10;
            f14 = f13;
            j12 = j118;
            i20 = i19;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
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
                    AbstractC0599m2.a(f10, pVar4, j11, f14, j12, i20, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x016a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x016c  */
    /* JADX WARN: Code duplicated, block: B:109:0x019c  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:125:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void b(final p051dc.a aVar, androidx.compose.ui.p pVar, long j2, float f10, long j3, int i3, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.p pVar2;
        long jA;
        int i13;
        float f11;
        int i14;
        long jB;
        int i15;
        int i16;
        int i17;
        boolean z10;
        Object objJ;
        final p051dc.a aVar2;
        final G.i iVar;
        boolean zF;
        Object objJ2;
        boolean zF2;
        Object objJ3;
        final androidx.compose.ui.p pVar3;
        final float f12;
        final long j9;
        final int i18;
        final long j10;
        C0699r0 c0699r0S;
        int i19;
        int i20;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-761680467);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c0691n.h(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 == 0) {
            if ((i10 & 48) == 0) {
                pVar2 = pVar;
                i12 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                jA = j2;
                if ((i11 & 4) == 0 || !c0691n.e(jA)) {
                    i20 = 128;
                } else {
                    i20 = 256;
                }
                i12 |= i20;
            } else {
                jA = j2;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    f11 = f10;
                    if (c0691n.c(f11)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                if ((i10 & 24576) == 0) {
                    jB = j3;
                    if ((i11 & 16) == 0 || !c0691n.e(jB)) {
                        i19 = 8192;
                    } else {
                        i19 = 16384;
                    }
                    i12 |= i19;
                } else {
                    jB = j3;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    i12 |= 196608;
                    i16 = i3;
                } else {
                    i16 = i3;
                    if ((i10 & 196608) == 0) {
                        if (c0691n.d(i16)) {
                            i17 = 131072;
                        } else {
                            i17 = DataUtil.SIZE_64K;
                        }
                        i12 |= i17;
                    }
                }
                if ((i12 & 74899) == 74898 || !c0691n.z()) {
                    c0691n.P();
                    if ((i10 & 1) != 0 || c0691n.y()) {
                        if (i21 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jA = AbstractC0594l2.a(c0691n);
                        }
                        if (i13 != 0) {
                            f11 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jB = AbstractC0594l2.b(c0691n);
                        }
                        if (i15 != 0) {
                            float f13 = AbstractC0594l2.f10323a;
                            i16 = 0;
                        }
                    } else {
                        c0691n.N();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                    }
                    c0691n.r();
                    c0691n.U(821866314);
                    if ((i12 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n.J();
                    androidx.compose.runtime.T t3 = C0681i.f10754a;
                    if (z10 || objJ == t3) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n.d0(objJ);
                    }
                    aVar2 = (p051dc.a) objJ;
                    c0691n.q(false);
                    iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i16, 0, 26);
                    c0691n.U(821866535);
                    zF = c0691n.f(aVar2);
                    objJ2 = c0691n.J();
                    if (zF || objJ2 == t3) {
                        objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                            }
                        };
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarL = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.semantics.n.b(pVar2, true, (Function1) objJ2), f10341e);
                    c0691n.U(821866689);
                    androidx.compose.ui.p pVar4 = pVar2;
                    zF2 = ((((i12 & 57344) ^ 24576) <= 16384 && c0691n.e(jB)) || (i12 & 24576) == 16384) | c0691n.f(aVar2) | c0691n.h(iVar) | ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jA)) || (i12 & 384) == 256);
                    objJ3 = c0691n.J();
                    if (zF2 || objJ3 == t3) {
                        final long j11 = jA;
                        final long j12 = jB;
                        objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                                float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                                AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                                AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j11, iVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    AbstractC0446i.b(pVarL, (Function1) objJ3, c0691n, 0);
                    pVar3 = pVar4;
                } else {
                    c0691n.N();
                    pVar3 = pVar2;
                }
                f12 = f11;
                j9 = jA;
                i18 = i16;
                j10 = jB;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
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
                            AbstractC0599m2.b(aVar, pVar3, j9, f12, j10, i18, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 3072;
            f11 = f10;
            if ((i10 & 24576) == 0) {
                jB = j3;
                if ((i11 & 16) == 0) {
                    i19 = 8192;
                } else {
                    i19 = 8192;
                }
                i12 |= i19;
            } else {
                jB = j3;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                i12 |= 196608;
                i16 = i3;
            } else {
                i16 = i3;
                if ((i10 & 196608) == 0) {
                    if (c0691n.d(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = DataUtil.SIZE_64K;
                    }
                    i12 |= i17;
                }
            }
            if ((i12 & 74899) == 74898) {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f14 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f15 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                }
                c0691n.r();
                c0691n.U(821866314);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t8 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i16, 0, 26);
                c0691n.U(821866535);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarL2 = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.semantics.n.b(pVar2, true, (Function1) objJ2), f10341e);
                c0691n.U(821866689);
                androidx.compose.ui.p pVar5 = pVar2;
                zF2 = ((((i12 & 57344) ^ 24576) <= 16384 && c0691n.e(jB)) || (i12 & 24576) == 16384) | c0691n.f(aVar2) | c0691n.h(iVar) | ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jA)) || (i12 & 384) == 256);
                objJ3 = c0691n.J();
                if (zF2) {
                    final long j13 = jA;
                    final long j14 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j14, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j13, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    final long j15 = jA;
                    final long j16 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j16, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j15, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL2, (Function1) objJ3, c0691n, 0);
                pVar3 = pVar5;
            } else {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f16 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f17 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                }
                c0691n.r();
                c0691n.U(821866314);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t10 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i16, 0, 26);
                c0691n.U(821866535);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarL3 = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.semantics.n.b(pVar2, true, (Function1) objJ2), f10341e);
                c0691n.U(821866689);
                androidx.compose.ui.p pVar6 = pVar2;
                zF2 = ((((i12 & 57344) ^ 24576) <= 16384 && c0691n.e(jB)) || (i12 & 24576) == 16384) | c0691n.f(aVar2) | c0691n.h(iVar) | ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jA)) || (i12 & 384) == 256);
                objJ3 = c0691n.J();
                if (zF2) {
                    final long j17 = jA;
                    final long j18 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j18, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j17, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    final long j19 = jA;
                    final long j110 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j110, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j19, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL3, (Function1) objJ3, c0691n, 0);
                pVar3 = pVar6;
            }
            f12 = f11;
            j9 = jA;
            i18 = i16;
            j10 = jB;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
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
                        AbstractC0599m2.b(aVar, pVar3, j9, f12, j10, i18, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 48;
        pVar2 = pVar;
        if ((i10 & 384) == 0) {
            jA = j2;
            if ((i11 & 4) == 0) {
                i20 = 128;
            } else {
                i20 = 128;
            }
            i12 |= i20;
        } else {
            jA = j2;
        }
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                f11 = f10;
                if (c0691n.c(f11)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                jB = j3;
                if ((i11 & 16) == 0) {
                    i19 = 8192;
                } else {
                    i19 = 8192;
                }
                i12 |= i19;
            } else {
                jB = j3;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                i12 |= 196608;
                i16 = i3;
            } else {
                i16 = i3;
                if ((i10 & 196608) == 0) {
                    if (c0691n.d(i16)) {
                        i17 = 131072;
                    } else {
                        i17 = DataUtil.SIZE_64K;
                    }
                    i12 |= i17;
                }
            }
            if ((i12 & 74899) == 74898) {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f18 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f19 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                }
                c0691n.r();
                c0691n.U(821866314);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t11 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i16, 0, 26);
                c0691n.U(821866535);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarL4 = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.semantics.n.b(pVar2, true, (Function1) objJ2), f10341e);
                c0691n.U(821866689);
                androidx.compose.ui.p pVar7 = pVar2;
                zF2 = ((((i12 & 57344) ^ 24576) <= 16384 && c0691n.e(jB)) || (i12 & 24576) == 16384) | c0691n.f(aVar2) | c0691n.h(iVar) | ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jA)) || (i12 & 384) == 256);
                objJ3 = c0691n.J();
                if (zF2) {
                    final long j111 = jA;
                    final long j112 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j112, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j111, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    final long j113 = jA;
                    final long j114 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j114, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j113, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL4, (Function1) objJ3, c0691n, 0);
                pVar3 = pVar7;
            } else {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f110 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                } else {
                    if (i21 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jA = AbstractC0594l2.a(c0691n);
                    }
                    if (i13 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        jB = AbstractC0594l2.b(c0691n);
                    }
                    if (i15 != 0) {
                        float f111 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    }
                }
                c0691n.r();
                c0691n.U(821866314);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t12 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i16, 0, 26);
                c0691n.U(821866535);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarL5 = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.semantics.n.b(pVar2, true, (Function1) objJ2), f10341e);
                c0691n.U(821866689);
                androidx.compose.ui.p pVar8 = pVar2;
                zF2 = ((((i12 & 57344) ^ 24576) <= 16384 && c0691n.e(jB)) || (i12 & 24576) == 16384) | c0691n.f(aVar2) | c0691n.h(iVar) | ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jA)) || (i12 & 384) == 256);
                objJ3 = c0691n.J();
                if (zF2) {
                    final long j115 = jA;
                    final long j116 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j116, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j115, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    final long j117 = jA;
                    final long j118 = jB;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j118, iVar);
                            AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j117, iVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL5, (Function1) objJ3, c0691n, 0);
                pVar3 = pVar8;
            }
            f12 = f11;
            j9 = jA;
            i18 = i16;
            j10 = jB;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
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
                        AbstractC0599m2.b(aVar, pVar3, j9, f12, j10, i18, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 3072;
        f11 = f10;
        if ((i10 & 24576) == 0) {
            jB = j3;
            if ((i11 & 16) == 0) {
                i19 = 8192;
            } else {
                i19 = 8192;
            }
            i12 |= i19;
        } else {
            jB = j3;
        }
        i15 = i11 & 32;
        if (i15 != 0) {
            i12 |= 196608;
            i16 = i3;
        } else {
            i16 = i3;
            if ((i10 & 196608) == 0) {
                if (c0691n.d(i16)) {
                    i17 = 131072;
                } else {
                    i17 = DataUtil.SIZE_64K;
                }
                i12 |= i17;
            }
        }
        if ((i12 & 74899) == 74898) {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n);
                }
                if (i13 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n);
                }
                if (i15 != 0) {
                    float f112 = AbstractC0594l2.f10323a;
                    i16 = 0;
                }
            } else {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n);
                }
                if (i13 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n);
                }
                if (i15 != 0) {
                    float f113 = AbstractC0594l2.f10323a;
                    i16 = 0;
                }
            }
            c0691n.r();
            c0691n.U(821866314);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n.J();
            androidx.compose.runtime.T t13 = C0681i.f10754a;
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            }
            aVar2 = (p051dc.a) objJ;
            c0691n.q(false);
            iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i16, 0, 26);
            c0691n.U(821866535);
            zF = c0691n.f(aVar2);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            } else {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarL6 = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.semantics.n.b(pVar2, true, (Function1) objJ2), f10341e);
            c0691n.U(821866689);
            androidx.compose.ui.p pVar9 = pVar2;
            zF2 = ((((i12 & 57344) ^ 24576) <= 16384 && c0691n.e(jB)) || (i12 & 24576) == 16384) | c0691n.f(aVar2) | c0691n.h(iVar) | ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jA)) || (i12 & 384) == 256);
            objJ3 = c0691n.J();
            if (zF2) {
                final long j119 = jA;
                final long j1110 = jB;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                        float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j1110, iVar);
                        AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j119, iVar);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                final long j1111 = jA;
                final long j1112 = jB;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                        float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j1112, iVar);
                        AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j1111, iVar);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarL6, (Function1) objJ3, c0691n, 0);
            pVar3 = pVar9;
        } else {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n);
                }
                if (i13 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n);
                }
                if (i15 != 0) {
                    float f114 = AbstractC0594l2.f10323a;
                    i16 = 0;
                }
            } else {
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jA = AbstractC0594l2.a(c0691n);
                }
                if (i13 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    jB = AbstractC0594l2.b(c0691n);
                }
                if (i15 != 0) {
                    float f115 = AbstractC0594l2.f10323a;
                    i16 = 0;
                }
            }
            c0691n.r();
            c0691n.U(821866314);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n.J();
            androidx.compose.runtime.T t14 = C0681i.f10754a;
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            }
            aVar2 = (p051dc.a) objJ;
            c0691n.q(false);
            iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i16, 0, 26);
            c0691n.U(821866535);
            zF = c0691n.f(aVar2);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            } else {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarL7 = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.semantics.n.b(pVar2, true, (Function1) objJ2), f10341e);
            c0691n.U(821866689);
            androidx.compose.ui.p pVar10 = pVar2;
            zF2 = ((((i12 & 57344) ^ 24576) <= 16384 && c0691n.e(jB)) || (i12 & 24576) == 16384) | c0691n.f(aVar2) | c0691n.h(iVar) | ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jA)) || (i12 & 384) == 256);
            objJ3 = c0691n.J();
            if (zF2) {
                final long j1113 = jA;
                final long j1114 = jB;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                        float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j1114, iVar);
                        AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j1113, iVar);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                final long j1115 = jA;
                final long j1116 = jB;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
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
                        float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j1116, iVar);
                        AbstractC0599m2.g(eVar, 270.0f, fFloatValue, j1115, iVar);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarL7, (Function1) objJ3, c0691n, 0);
            pVar3 = pVar10;
        }
        f12 = f11;
        j9 = jA;
        i18 = i16;
        j10 = jB;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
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
                    AbstractC0599m2.b(aVar, pVar3, j9, f12, j10, i18, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:102:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01df  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:121:0x0228  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7  */
    public static final void c(float f10, int i3, final int i10, final int i11, long j2, long j3, InterfaceC0683j interfaceC0683j, androidx.compose.ui.p pVar) {
        final androidx.compose.ui.p pVar2;
        int i12;
        long jA;
        float f11;
        long j9;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.p pVar3;
        long jB;
        androidx.compose.ui.p pVar4;
        int i16;
        int i17;
        long j10;
        final G.i iVar;
        final float f12;
        final androidx.compose.animation.core.C cK;
        final androidx.compose.animation.core.C cH;
        final androidx.compose.animation.core.C cH2;
        final androidx.compose.animation.core.C cH3;
        boolean z10;
        boolean z11;
        Object objJ;
        final long j11;
        final long j12;
        final long j13;
        final float f13;
        final long j14;
        final int i18;
        C0699r0 c0699r0S;
        int i19;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-115871647);
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 = i10 | 6;
            pVar2 = pVar;
        } else if ((i10 & 6) == 0) {
            pVar2 = pVar;
            i12 = (c0691n.f(pVar2) ? 4 : 2) | i10;
        } else {
            pVar2 = pVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jA = j2;
                int i21 = c0691n.e(jA) ? 32 : 16;
                i12 |= i21;
            } else {
                jA = j2;
            }
            i12 |= i21;
        } else {
            jA = j2;
        }
        int i22 = i11 & 4;
        if (i22 == 0) {
            if ((i10 & 384) == 0) {
                f11 = f10;
                i12 |= c0691n.c(f11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                j9 = j3;
                if ((i11 & 8) == 0 || !c0691n.e(j9)) {
                    i19 = 1024;
                } else {
                    i19 = 2048;
                }
                i12 |= i19;
            } else {
                j9 = j3;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    i14 = i3;
                    if (c0691n.d(i14)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i12 & 9363) == 9362 || !c0691n.z()) {
                    c0691n.P();
                    if ((i10 & 1) != 0 || c0691n.y()) {
                        if (i20 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i11 & 2) != 0) {
                            jA = AbstractC0594l2.a(c0691n);
                            i12 &= -113;
                        }
                        if (i22 != 0) {
                            f11 = AbstractC0594l2.f10323a;
                        }
                        if ((i11 & 8) != 0) {
                            jB = AbstractC0594l2.b(c0691n);
                            i12 &= -7169;
                        } else {
                            jB = j9;
                        }
                        if (i13 != 0) {
                            pVar4 = pVar3;
                            i17 = AbstractC0594l2.f10324b;
                        } else {
                            pVar4 = pVar3;
                            i16 = i12;
                            i17 = i14;
                        }
                        j10 = jA;
                        c0691n.r();
                        iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
                        int i23 = i17;
                        androidx.compose.animation.core.D dV = AbstractC0374b.v(c0691n);
                        androidx.compose.animation.core.a0 a0Var = androidx.compose.animation.core.b0.f8221b;
                        C0392u c0392u = AbstractC0393v.f8275d;
                        f12 = f11;
                        cK = AbstractC0374b.k(dV, 0, 5, a0Var, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u, 2), 0L, 6), c0691n, 16);
                        cH = AbstractC0374b.h(dV, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u, 2), 0L, 6), c0691n);
                        cH2 = AbstractC0374b.h(dV, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                            public final void invoke(androidx.compose.animation.core.G g3) {
                                g3.f8149a = 1332;
                                g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                                g3.a(666, Float.valueOf(290.0f));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.animation.core.G) obj);
                                return kotlin.m.f33901a;
                            }
                        }), 0L, 6), c0691n);
                        androidx.compose.ui.p pVar5 = pVar4;
                        cH3 = AbstractC0374b.h(dV, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                            public final void invoke(androidx.compose.animation.core.G g3) {
                                g3.f8149a = 1332;
                                g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                                g3.a(g3.f8149a, Float.valueOf(290.0f));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.animation.core.G) obj);
                                return kotlin.m.f33901a;
                            }
                        }), 0L, 6), c0691n);
                        androidx.compose.ui.p pVarL = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar5), f10341e);
                        c0691n.U(821870113);
                        boolean z12 = true;
                        boolean zH = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
                        if ((i16 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z13 = zH | z10;
                        if ((((i16 & 112) ^ 48) > 32 || !c0691n.e(j10)) && (i16 & 48) != 32) {
                        }
                        z11 = z13 | z12;
                        objJ = c0691n.J();
                        if (!z11 || objJ == C0681i.f10754a) {
                            j11 = j10;
                            j12 = jB;
                            objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                                    AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                                    float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                                    float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                                    float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                                    float f14 = f12;
                                    long j15 = j11;
                                    G.i iVar2 = iVar;
                                    AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                                }
                            };
                            c0691n.d0(objJ);
                        } else {
                            j11 = j10;
                            j12 = jB;
                        }
                        c0691n.q(false);
                        AbstractC0446i.b(pVarL, (Function1) objJ, c0691n, 0);
                        pVar2 = pVar5;
                        j13 = j12;
                        f13 = f12;
                        j14 = j11;
                        i18 = i23;
                    } else {
                        c0691n.N();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        pVar4 = pVar2;
                        i17 = i14;
                        jB = j9;
                    }
                    i16 = i12;
                    j10 = jA;
                    c0691n.r();
                    iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
                    int i24 = i17;
                    androidx.compose.animation.core.D dV2 = AbstractC0374b.v(c0691n);
                    androidx.compose.animation.core.a0 a0Var2 = androidx.compose.animation.core.b0.f8221b;
                    C0392u c0392u2 = AbstractC0393v.f8275d;
                    f12 = f11;
                    cK = AbstractC0374b.k(dV2, 0, 5, a0Var2, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u2, 2), 0L, 6), c0691n, 16);
                    cH = AbstractC0374b.h(dV2, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u2, 2), 0L, 6), c0691n);
                    cH2 = AbstractC0374b.h(dV2, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                        public final void invoke(androidx.compose.animation.core.G g3) {
                            g3.f8149a = 1332;
                            g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                            g3.a(666, Float.valueOf(290.0f));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.animation.core.G) obj);
                            return kotlin.m.f33901a;
                        }
                    }), 0L, 6), c0691n);
                    androidx.compose.ui.p pVar6 = pVar4;
                    cH3 = AbstractC0374b.h(dV2, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                        public final void invoke(androidx.compose.animation.core.G g3) {
                            g3.f8149a = 1332;
                            g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                            g3.a(g3.f8149a, Float.valueOf(290.0f));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.animation.core.G) obj);
                            return kotlin.m.f33901a;
                        }
                    }), 0L, 6), c0691n);
                    androidx.compose.ui.p pVarL2 = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar6), f10341e);
                    c0691n.U(821870113);
                    boolean z14 = true;
                    boolean zH2 = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
                    if ((i16 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z15 = zH2 | z10;
                    z14 = ((i16 & 112) ^ 48) > 32 ? false : false;
                    z11 = z15 | z14;
                    objJ = c0691n.J();
                    if (z11) {
                        j11 = j10;
                        j12 = jB;
                        objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                                AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                                float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                                float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                                float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                                float f14 = f12;
                                long j15 = j11;
                                G.i iVar2 = iVar;
                                AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                            }
                        };
                        c0691n.d0(objJ);
                    } else {
                        j11 = j10;
                        j12 = jB;
                        objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                                AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                                float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                                float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                                float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                                float f14 = f12;
                                long j15 = j11;
                                G.i iVar2 = iVar;
                                AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                            }
                        };
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    AbstractC0446i.b(pVarL2, (Function1) objJ, c0691n, 0);
                    pVar2 = pVar6;
                    j13 = j12;
                    f13 = f12;
                    j14 = j11;
                    i18 = i24;
                } else {
                    c0691n.N();
                    j14 = jA;
                    i18 = i14;
                    f13 = f11;
                    j13 = j9;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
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
                            androidx.compose.ui.p pVar7 = pVar2;
                            long j15 = j14;
                            AbstractC0599m2.c(f13, i18, C0663c.V(i10 | 1), i11, j15, j13, interfaceC0683j2, pVar7);
                        }
                    };
                }
            }
            i12 |= 24576;
            i14 = i3;
            if ((i12 & 9363) == 9362) {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                }
                j10 = jA;
                c0691n.r();
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
                int i25 = i17;
                androidx.compose.animation.core.D dV3 = AbstractC0374b.v(c0691n);
                androidx.compose.animation.core.a0 a0Var3 = androidx.compose.animation.core.b0.f8221b;
                C0392u c0392u3 = AbstractC0393v.f8275d;
                f12 = f11;
                cK = AbstractC0374b.k(dV3, 0, 5, a0Var3, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u3, 2), 0L, 6), c0691n, 16);
                cH = AbstractC0374b.h(dV3, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u3, 2), 0L, 6), c0691n);
                cH2 = AbstractC0374b.h(dV3, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(666, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVar7 = pVar4;
                cH3 = AbstractC0374b.h(dV3, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(g3.f8149a, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVarL3 = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar7), f10341e);
                c0691n.U(821870113);
                boolean z16 = true;
                boolean zH3 = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
                if ((i16 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z17 = zH3 | z10;
                if (((i16 & 112) ^ 48) > 32) {
                }
                z11 = z17 | z16;
                objJ = c0691n.J();
                if (z11) {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL3, (Function1) objJ, c0691n, 0);
                pVar2 = pVar7;
                j13 = j12;
                f13 = f12;
                j14 = j11;
                i18 = i25;
            } else {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                }
                j10 = jA;
                c0691n.r();
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
                int i26 = i17;
                androidx.compose.animation.core.D dV4 = AbstractC0374b.v(c0691n);
                androidx.compose.animation.core.a0 a0Var4 = androidx.compose.animation.core.b0.f8221b;
                C0392u c0392u4 = AbstractC0393v.f8275d;
                f12 = f11;
                cK = AbstractC0374b.k(dV4, 0, 5, a0Var4, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u4, 2), 0L, 6), c0691n, 16);
                cH = AbstractC0374b.h(dV4, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u4, 2), 0L, 6), c0691n);
                cH2 = AbstractC0374b.h(dV4, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(666, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVar8 = pVar4;
                cH3 = AbstractC0374b.h(dV4, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(g3.f8149a, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVarL4 = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar8), f10341e);
                c0691n.U(821870113);
                boolean z18 = true;
                boolean zH4 = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
                if ((i16 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z19 = zH4 | z10;
                if (((i16 & 112) ^ 48) > 32) {
                }
                z11 = z19 | z18;
                objJ = c0691n.J();
                if (z11) {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL4, (Function1) objJ, c0691n, 0);
                pVar2 = pVar8;
                j13 = j12;
                f13 = f12;
                j14 = j11;
                i18 = i26;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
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
                        androidx.compose.ui.p pVar9 = pVar2;
                        long j15 = j14;
                        AbstractC0599m2.c(f13, i18, C0663c.V(i10 | 1), i11, j15, j13, interfaceC0683j2, pVar9);
                    }
                };
            }
        }
        i12 |= 384;
        f11 = f10;
        if ((i10 & 3072) == 0) {
            j9 = j3;
            if ((i11 & 8) == 0) {
                i19 = 1024;
            } else {
                i19 = 1024;
            }
            i12 |= i19;
        } else {
            j9 = j3;
        }
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                i14 = i3;
                if (c0691n.d(i14)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            if ((i12 & 9363) == 9362) {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                }
                j10 = jA;
                c0691n.r();
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
                int i27 = i17;
                androidx.compose.animation.core.D dV5 = AbstractC0374b.v(c0691n);
                androidx.compose.animation.core.a0 a0Var5 = androidx.compose.animation.core.b0.f8221b;
                C0392u c0392u5 = AbstractC0393v.f8275d;
                f12 = f11;
                cK = AbstractC0374b.k(dV5, 0, 5, a0Var5, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u5, 2), 0L, 6), c0691n, 16);
                cH = AbstractC0374b.h(dV5, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u5, 2), 0L, 6), c0691n);
                cH2 = AbstractC0374b.h(dV5, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(666, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVar9 = pVar4;
                cH3 = AbstractC0374b.h(dV5, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(g3.f8149a, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVarL5 = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar9), f10341e);
                c0691n.U(821870113);
                boolean z110 = true;
                boolean zH5 = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
                if ((i16 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z111 = zH5 | z10;
                if (((i16 & 112) ^ 48) > 32) {
                }
                z11 = z111 | z110;
                objJ = c0691n.J();
                if (z11) {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL5, (Function1) objJ, c0691n, 0);
                pVar2 = pVar9;
                j13 = j12;
                f13 = f12;
                j14 = j11;
                i18 = i27;
            } else {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jA = AbstractC0594l2.a(c0691n);
                        i12 &= -113;
                    }
                    if (i22 != 0) {
                        f11 = AbstractC0594l2.f10323a;
                    }
                    if ((i11 & 8) != 0) {
                        jB = AbstractC0594l2.b(c0691n);
                        i12 &= -7169;
                    } else {
                        jB = j9;
                    }
                    if (i13 != 0) {
                        pVar4 = pVar3;
                        i17 = AbstractC0594l2.f10324b;
                        i16 = i12;
                    } else {
                        pVar4 = pVar3;
                        i16 = i12;
                        i17 = i14;
                    }
                }
                j10 = jA;
                c0691n.r();
                iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
                int i28 = i17;
                androidx.compose.animation.core.D dV6 = AbstractC0374b.v(c0691n);
                androidx.compose.animation.core.a0 a0Var6 = androidx.compose.animation.core.b0.f8221b;
                C0392u c0392u6 = AbstractC0393v.f8275d;
                f12 = f11;
                cK = AbstractC0374b.k(dV6, 0, 5, a0Var6, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u6, 2), 0L, 6), c0691n, 16);
                cH = AbstractC0374b.h(dV6, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u6, 2), 0L, 6), c0691n);
                cH2 = AbstractC0374b.h(dV6, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(666, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVar10 = pVar4;
                cH3 = AbstractC0374b.h(dV6, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1332;
                        g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                        g3.a(g3.f8149a, Float.valueOf(290.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVarL6 = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar10), f10341e);
                c0691n.U(821870113);
                boolean z112 = true;
                boolean zH6 = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
                if ((i16 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z113 = zH6 | z10;
                if (((i16 & 112) ^ 48) > 32) {
                }
                z11 = z113 | z112;
                objJ = c0691n.J();
                if (z11) {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    j11 = j10;
                    j12 = jB;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                            AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                            float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                            float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                            float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                            float f14 = f12;
                            long j15 = j11;
                            G.i iVar2 = iVar;
                            AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarL6, (Function1) objJ, c0691n, 0);
                pVar2 = pVar10;
                j13 = j12;
                f13 = f12;
                j14 = j11;
                i18 = i28;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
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
                        androidx.compose.ui.p pVar11 = pVar2;
                        long j15 = j14;
                        AbstractC0599m2.c(f13, i18, C0663c.V(i10 | 1), i11, j15, j13, interfaceC0683j2, pVar11);
                    }
                };
            }
        }
        i12 |= 24576;
        i14 = i3;
        if ((i12 & 9363) == 9362) {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jA = AbstractC0594l2.a(c0691n);
                    i12 &= -113;
                }
                if (i22 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 8) != 0) {
                    jB = AbstractC0594l2.b(c0691n);
                    i12 &= -7169;
                } else {
                    jB = j9;
                }
                if (i13 != 0) {
                    pVar4 = pVar3;
                    i17 = AbstractC0594l2.f10324b;
                    i16 = i12;
                } else {
                    pVar4 = pVar3;
                    i16 = i12;
                    i17 = i14;
                }
            } else {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jA = AbstractC0594l2.a(c0691n);
                    i12 &= -113;
                }
                if (i22 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 8) != 0) {
                    jB = AbstractC0594l2.b(c0691n);
                    i12 &= -7169;
                } else {
                    jB = j9;
                }
                if (i13 != 0) {
                    pVar4 = pVar3;
                    i17 = AbstractC0594l2.f10324b;
                    i16 = i12;
                } else {
                    pVar4 = pVar3;
                    i16 = i12;
                    i17 = i14;
                }
            }
            j10 = jA;
            c0691n.r();
            iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
            int i29 = i17;
            androidx.compose.animation.core.D dV7 = AbstractC0374b.v(c0691n);
            androidx.compose.animation.core.a0 a0Var7 = androidx.compose.animation.core.b0.f8221b;
            C0392u c0392u7 = AbstractC0393v.f8275d;
            f12 = f11;
            cK = AbstractC0374b.k(dV7, 0, 5, a0Var7, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u7, 2), 0L, 6), c0691n, 16);
            cH = AbstractC0374b.h(dV7, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u7, 2), 0L, 6), c0691n);
            cH2 = AbstractC0374b.h(dV7, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1332;
                    g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                    g3.a(666, Float.valueOf(290.0f));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }
            }), 0L, 6), c0691n);
            androidx.compose.ui.p pVar11 = pVar4;
            cH3 = AbstractC0374b.h(dV7, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1332;
                    g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                    g3.a(g3.f8149a, Float.valueOf(290.0f));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }
            }), 0L, 6), c0691n);
            androidx.compose.ui.p pVarL7 = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar11), f10341e);
            c0691n.U(821870113);
            boolean z114 = true;
            boolean zH7 = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
            if ((i16 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z115 = zH7 | z10;
            if (((i16 & 112) ^ 48) > 32) {
            }
            z11 = z115 | z114;
            objJ = c0691n.J();
            if (z11) {
                j11 = j10;
                j12 = jB;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                        float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                        float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                        float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                        float f14 = f12;
                        long j15 = j11;
                        G.i iVar2 = iVar;
                        AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                    }
                };
                c0691n.d0(objJ);
            } else {
                j11 = j10;
                j12 = jB;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                        float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                        float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                        float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                        float f14 = f12;
                        long j15 = j11;
                        G.i iVar2 = iVar;
                        AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarL7, (Function1) objJ, c0691n, 0);
            pVar2 = pVar11;
            j13 = j12;
            f13 = f12;
            j14 = j11;
            i18 = i29;
        } else {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jA = AbstractC0594l2.a(c0691n);
                    i12 &= -113;
                }
                if (i22 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 8) != 0) {
                    jB = AbstractC0594l2.b(c0691n);
                    i12 &= -7169;
                } else {
                    jB = j9;
                }
                if (i13 != 0) {
                    pVar4 = pVar3;
                    i17 = AbstractC0594l2.f10324b;
                    i16 = i12;
                } else {
                    pVar4 = pVar3;
                    i16 = i12;
                    i17 = i14;
                }
            } else {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jA = AbstractC0594l2.a(c0691n);
                    i12 &= -113;
                }
                if (i22 != 0) {
                    f11 = AbstractC0594l2.f10323a;
                }
                if ((i11 & 8) != 0) {
                    jB = AbstractC0594l2.b(c0691n);
                    i12 &= -7169;
                } else {
                    jB = j9;
                }
                if (i13 != 0) {
                    pVar4 = pVar3;
                    i17 = AbstractC0594l2.f10324b;
                    i16 = i12;
                } else {
                    pVar4 = pVar3;
                    i16 = i12;
                    i17 = i14;
                }
            }
            j10 = jA;
            c0691n.r();
            iVar = new G.i(((T.b) c0691n.k(AbstractC0801d0.f11932e)).k0(f11), CropImageView.DEFAULT_ASPECT_RATIO, i17, 0, 26);
            int i210 = i17;
            androidx.compose.animation.core.D dV8 = AbstractC0374b.v(c0691n);
            androidx.compose.animation.core.a0 a0Var8 = androidx.compose.animation.core.b0.f8221b;
            C0392u c0392u8 = AbstractC0393v.f8275d;
            f12 = f11;
            cK = AbstractC0374b.k(dV8, 0, 5, a0Var8, AbstractC0374b.t(AbstractC0374b.x(6660, 0, c0392u8, 2), 0L, 6), c0691n, 16);
            cH = AbstractC0374b.h(dV8, 286.0f, AbstractC0374b.t(AbstractC0374b.x(1332, 0, c0392u8, 2), 0L, 6), c0691n);
            cH2 = AbstractC0374b.h(dV8, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1332;
                    g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                    g3.a(666, Float.valueOf(290.0f));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }
            }), 0L, 6), c0691n);
            androidx.compose.ui.p pVar12 = pVar4;
            cH3 = AbstractC0374b.h(dV8, 290.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1332;
                    g3.a(666, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.j;
                    g3.a(g3.f8149a, Float.valueOf(290.0f));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }
            }), 0L, 6), c0691n);
            androidx.compose.ui.p pVarL8 = androidx.compose.foundation.layout.j0.l(AbstractC0446i.k(pVar12), f10341e);
            c0691n.U(821870113);
            boolean z116 = true;
            boolean zH8 = ((((i16 & 7168) ^ 3072) <= 2048 && c0691n.e(jB)) || (i16 & 3072) == 2048) | c0691n.h(iVar) | c0691n.f(cK) | c0691n.f(cH2) | c0691n.f(cH3) | c0691n.f(cH);
            if ((i16 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z117 = zH8 | z10;
            if (((i16 & 112) ^ 48) > 32) {
            }
            z11 = z117 | z116;
            objJ = c0691n.J();
            if (z11) {
                j11 = j10;
                j12 = jB;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                        float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                        float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                        float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                        float f14 = f12;
                        long j15 = j11;
                        G.i iVar2 = iVar;
                        AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                    }
                };
                c0691n.d0(objJ);
            } else {
                j11 = j10;
                j12 = jB;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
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
                        AbstractC0599m2.g(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 360.0f, j12, iVar);
                        float fFloatValue = (((Number) cK.getValue()).floatValue() * 216.0f) % 360.0f;
                        float fAbs = Math.abs(((Number) cH2.getValue()).floatValue() - ((Number) cH3.getValue()).floatValue());
                        float fFloatValue2 = ((Number) cH3.getValue()).floatValue() + ((Number) cH.getValue()).floatValue() + (fFloatValue - 90.0f);
                        float f14 = f12;
                        long j15 = j11;
                        G.i iVar2 = iVar;
                        AbstractC0599m2.g(eVar, fFloatValue2 + (iVar2.c == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((f14 / (AbstractC0599m2.f10341e / 2)) * 57.29578f) / 2.0f), Math.max(fAbs, 0.1f), j15, iVar2);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarL8, (Function1) objJ, c0691n, 0);
            pVar2 = pVar12;
            j13 = j12;
            f13 = f12;
            j14 = j11;
            i18 = i210;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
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
                    androidx.compose.ui.p pVar13 = pVar2;
                    long j15 = j14;
                    AbstractC0599m2.c(f13, i18, C0663c.V(i10 | 1), i11, j15, j13, interfaceC0683j2, pVar13);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0185  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab A[PHI: r1 r3 r8 r10
  0x00ab: PHI (r1v6 androidx.compose.ui.p) = (r1v3 androidx.compose.ui.p), (r1v9 androidx.compose.ui.p) binds: [B:72:0x00c9, B:61:0x00aa] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r3v21 int) = (r3v12 int), (r3v23 int) binds: [B:72:0x00c9, B:61:0x00aa] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r8v5 long) = (r8v2 long), (r8v1 long) binds: [B:72:0x00c9, B:61:0x00aa] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r10v5 long) = (r10v2 long), (r10v1 long) binds: [B:72:0x00c9, B:61:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0134  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:85:0x0149  */
    /* JADX WARN: Code duplicated, block: B:88:0x015d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0163  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b  */
    public static final void d(androidx.compose.ui.p pVar, long j2, long j3, int i3, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        androidx.compose.ui.p pVar2;
        int i12;
        long jC;
        long jD;
        int i13;
        final androidx.compose.ui.p pVar3;
        final int i14;
        final androidx.compose.animation.core.C cH;
        final androidx.compose.animation.core.C cH2;
        final androidx.compose.animation.core.C cH3;
        final androidx.compose.animation.core.C cH4;
        boolean z10;
        boolean zF;
        Object objJ;
        final long j9;
        final long j10;
        final long j11;
        final int i15;
        final long j12;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-476865359);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            pVar2 = pVar;
        } else if ((i10 & 6) == 0) {
            pVar2 = pVar;
            i12 = (c0691n.f(pVar2) ? 4 : 2) | i10;
        } else {
            pVar2 = pVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jC = j2;
            i12 |= ((i11 & 2) == 0 && c0691n.e(jC)) ? 32 : 16;
        } else {
            jC = j2;
        }
        if ((i10 & 384) == 0) {
            jD = j3;
            i12 |= ((i11 & 4) == 0 && c0691n.e(jD)) ? 256 : 128;
        } else {
            jD = j3;
        }
        int i17 = i11 & 8;
        if (i17 == 0) {
            if ((i10 & 3072) == 0) {
                i13 = i3;
                i12 |= c0691n.d(i13) ? 2048 : 1024;
            }
            if ((i12 & 1171) == 1170 || !c0691n.z()) {
                c0691n.P();
                if ((i10 & 1) != 0 || c0691n.y()) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 2) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -897;
                    }
                    if (i17 != 0) {
                        float f10 = AbstractC0594l2.f10323a;
                        i14 = 0;
                    }
                    c0691n.r();
                    androidx.compose.animation.core.D dV = AbstractC0374b.v(c0691n);
                    cH = AbstractC0374b.h(dV, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.animation.core.G) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.animation.core.G g3) {
                            g3.f8149a = 1800;
                            g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10342f;
                            g3.a(750, Float.valueOf(1.0f));
                        }
                    }), 0L, 6), c0691n);
                    cH2 = AbstractC0374b.h(dV, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.animation.core.G) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.animation.core.G g3) {
                            g3.f8149a = 1800;
                            g3.a(333, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10343g;
                            g3.a(1183, Float.valueOf(1.0f));
                        }
                    }), 0L, 6), c0691n);
                    cH3 = AbstractC0374b.h(dV, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.animation.core.G) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.animation.core.G g3) {
                            g3.f8149a = 1800;
                            g3.a(1000, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10344h;
                            g3.a(1567, Float.valueOf(1.0f));
                        }
                    }), 0L, 6), c0691n);
                    cH4 = AbstractC0374b.h(dV, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.animation.core.G) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.animation.core.G g3) {
                            g3.f8149a = 1800;
                            g3.a(1267, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10345i;
                            g3.a(1800, Float.valueOf(1.0f));
                        }
                    }), 0L, 6), c0691n);
                    androidx.compose.ui.p pVarM = androidx.compose.foundation.layout.j0.m(AbstractC0446i.k(pVar3.f0(f10339b)), c, f10340d);
                    c0691n.U(-1348537245);
                    boolean z11 = true;
                    boolean z12 = (((i12 & 896) ^ 384) <= 256 && c0691n.e(jD)) || (i12 & 384) == 256;
                    if ((i12 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zF2 = z12 | z10 | c0691n.f(cH) | c0691n.f(cH2);
                    if ((((i12 & 112) ^ 48) > 32 || !c0691n.e(jC)) && (i12 & 48) != 32) {
                    }
                    zF = zF2 | z11 | c0691n.f(cH3) | c0691n.f(cH4);
                    objJ = c0691n.J();
                    if (!zF || objJ == C0681i.f10754a) {
                        j9 = jC;
                        j10 = jD;
                        objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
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
                                float fB = F.f.b(eVar.c());
                                AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i14);
                                if (((Number) cH.getValue()).floatValue() - ((Number) cH2.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    AbstractC0599m2.h(eVar, ((Number) cH.getValue()).floatValue(), ((Number) cH2.getValue()).floatValue(), j9, fB, i14);
                                }
                                if (((Number) cH3.getValue()).floatValue() - ((Number) cH4.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    AbstractC0599m2.h(eVar, ((Number) cH3.getValue()).floatValue(), ((Number) cH4.getValue()).floatValue(), j9, fB, i14);
                                }
                            }
                        };
                        c0691n.d0(objJ);
                    } else {
                        j9 = jC;
                        j10 = jD;
                    }
                    c0691n.q(false);
                    AbstractC0446i.b(pVarM, (Function1) objJ, c0691n, 0);
                    j11 = j10;
                    i15 = i14;
                    j12 = j9;
                } else {
                    c0691n.N();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    pVar3 = pVar2;
                }
                i14 = i13;
                c0691n.r();
                androidx.compose.animation.core.D dV2 = AbstractC0374b.v(c0691n);
                cH = AbstractC0374b.h(dV2, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1800;
                        g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10342f;
                        g3.a(750, Float.valueOf(1.0f));
                    }
                }), 0L, 6), c0691n);
                cH2 = AbstractC0374b.h(dV2, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1800;
                        g3.a(333, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10343g;
                        g3.a(1183, Float.valueOf(1.0f));
                    }
                }), 0L, 6), c0691n);
                cH3 = AbstractC0374b.h(dV2, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1800;
                        g3.a(1000, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10344h;
                        g3.a(1567, Float.valueOf(1.0f));
                    }
                }), 0L, 6), c0691n);
                cH4 = AbstractC0374b.h(dV2, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.G) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.animation.core.G g3) {
                        g3.f8149a = 1800;
                        g3.a(1267, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10345i;
                        g3.a(1800, Float.valueOf(1.0f));
                    }
                }), 0L, 6), c0691n);
                androidx.compose.ui.p pVarM2 = androidx.compose.foundation.layout.j0.m(AbstractC0446i.k(pVar3.f0(f10339b)), c, f10340d);
                c0691n.U(-1348537245);
                boolean z13 = true;
                if (((i12 & 896) ^ 384) <= 256) {
                }
                if ((i12 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zF3 = z12 | z10 | c0691n.f(cH) | c0691n.f(cH2);
                z13 = ((i12 & 112) ^ 48) > 32 ? false : false;
                zF = zF3 | z13 | c0691n.f(cH3) | c0691n.f(cH4);
                objJ = c0691n.J();
                if (zF) {
                    j9 = jC;
                    j10 = jD;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i14);
                            if (((Number) cH.getValue()).floatValue() - ((Number) cH2.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                AbstractC0599m2.h(eVar, ((Number) cH.getValue()).floatValue(), ((Number) cH2.getValue()).floatValue(), j9, fB, i14);
                            }
                            if (((Number) cH3.getValue()).floatValue() - ((Number) cH4.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                AbstractC0599m2.h(eVar, ((Number) cH3.getValue()).floatValue(), ((Number) cH4.getValue()).floatValue(), j9, fB, i14);
                            }
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    j9 = jC;
                    j10 = jD;
                    objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i14);
                            if (((Number) cH.getValue()).floatValue() - ((Number) cH2.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                AbstractC0599m2.h(eVar, ((Number) cH.getValue()).floatValue(), ((Number) cH2.getValue()).floatValue(), j9, fB, i14);
                            }
                            if (((Number) cH3.getValue()).floatValue() - ((Number) cH4.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                AbstractC0599m2.h(eVar, ((Number) cH3.getValue()).floatValue(), ((Number) cH4.getValue()).floatValue(), j9, fB, i14);
                            }
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarM2, (Function1) objJ, c0691n, 0);
                j11 = j10;
                i15 = i14;
                j12 = j9;
            } else {
                c0691n.N();
                pVar3 = pVar2;
                j12 = jC;
                j11 = jD;
                i15 = i13;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i18) {
                        AbstractC0599m2.d(pVar3, j12, j11, i15, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 3072;
        i13 = i3;
        if ((i12 & 1171) == 1170) {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -897;
                }
                if (i17 != 0) {
                    float f11 = AbstractC0594l2.f10323a;
                    i14 = 0;
                } else {
                    i14 = i13;
                }
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -897;
                }
                if (i17 != 0) {
                    float f12 = AbstractC0594l2.f10323a;
                    i14 = 0;
                } else {
                    i14 = i13;
                }
            }
            c0691n.r();
            androidx.compose.animation.core.D dV3 = AbstractC0374b.v(c0691n);
            cH = AbstractC0374b.h(dV3, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10342f;
                    g3.a(750, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            cH2 = AbstractC0374b.h(dV3, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(333, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10343g;
                    g3.a(1183, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            cH3 = AbstractC0374b.h(dV3, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(1000, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10344h;
                    g3.a(1567, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            cH4 = AbstractC0374b.h(dV3, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(1267, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10345i;
                    g3.a(1800, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            androidx.compose.ui.p pVarM3 = androidx.compose.foundation.layout.j0.m(AbstractC0446i.k(pVar3.f0(f10339b)), c, f10340d);
            c0691n.U(-1348537245);
            boolean z14 = true;
            if (((i12 & 896) ^ 384) <= 256) {
            }
            if ((i12 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zF4 = z12 | z10 | c0691n.f(cH) | c0691n.f(cH2);
            if (((i12 & 112) ^ 48) > 32) {
            }
            zF = zF4 | z14 | c0691n.f(cH3) | c0691n.f(cH4);
            objJ = c0691n.J();
            if (zF) {
                j9 = jC;
                j10 = jD;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i14);
                        if (((Number) cH.getValue()).floatValue() - ((Number) cH2.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH.getValue()).floatValue(), ((Number) cH2.getValue()).floatValue(), j9, fB, i14);
                        }
                        if (((Number) cH3.getValue()).floatValue() - ((Number) cH4.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH3.getValue()).floatValue(), ((Number) cH4.getValue()).floatValue(), j9, fB, i14);
                        }
                    }
                };
                c0691n.d0(objJ);
            } else {
                j9 = jC;
                j10 = jD;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i14);
                        if (((Number) cH.getValue()).floatValue() - ((Number) cH2.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH.getValue()).floatValue(), ((Number) cH2.getValue()).floatValue(), j9, fB, i14);
                        }
                        if (((Number) cH3.getValue()).floatValue() - ((Number) cH4.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH3.getValue()).floatValue(), ((Number) cH4.getValue()).floatValue(), j9, fB, i14);
                        }
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarM3, (Function1) objJ, c0691n, 0);
            j11 = j10;
            i15 = i14;
            j12 = j9;
        } else {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -897;
                }
                if (i17 != 0) {
                    float f13 = AbstractC0594l2.f10323a;
                    i14 = 0;
                } else {
                    i14 = i13;
                }
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 2) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -897;
                }
                if (i17 != 0) {
                    float f14 = AbstractC0594l2.f10323a;
                    i14 = 0;
                } else {
                    i14 = i13;
                }
            }
            c0691n.r();
            androidx.compose.animation.core.D dV4 = AbstractC0374b.v(c0691n);
            cH = AbstractC0374b.h(dV4, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10342f;
                    g3.a(750, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            cH2 = AbstractC0374b.h(dV4, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(333, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10343g;
                    g3.a(1183, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            cH3 = AbstractC0374b.h(dV4, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(1000, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10344h;
                    g3.a(1567, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            cH4 = AbstractC0374b.h(dV4, 1.0f, AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.animation.core.G) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.animation.core.G g3) {
                    g3.f8149a = 1800;
                    g3.a(1267, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)).f8148b = AbstractC0599m2.f10345i;
                    g3.a(1800, Float.valueOf(1.0f));
                }
            }), 0L, 6), c0691n);
            androidx.compose.ui.p pVarM4 = androidx.compose.foundation.layout.j0.m(AbstractC0446i.k(pVar3.f0(f10339b)), c, f10340d);
            c0691n.U(-1348537245);
            boolean z15 = true;
            if (((i12 & 896) ^ 384) <= 256) {
            }
            if ((i12 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zF5 = z12 | z10 | c0691n.f(cH) | c0691n.f(cH2);
            if (((i12 & 112) ^ 48) > 32) {
            }
            zF = zF5 | z15 | c0691n.f(cH3) | c0691n.f(cH4);
            objJ = c0691n.J();
            if (zF) {
                j9 = jC;
                j10 = jD;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i14);
                        if (((Number) cH.getValue()).floatValue() - ((Number) cH2.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH.getValue()).floatValue(), ((Number) cH2.getValue()).floatValue(), j9, fB, i14);
                        }
                        if (((Number) cH3.getValue()).floatValue() - ((Number) cH4.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH3.getValue()).floatValue(), ((Number) cH4.getValue()).floatValue(), j9, fB, i14);
                        }
                    }
                };
                c0691n.d0(objJ);
            } else {
                j9 = jC;
                j10 = jD;
                objJ = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i14);
                        if (((Number) cH.getValue()).floatValue() - ((Number) cH2.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH.getValue()).floatValue(), ((Number) cH2.getValue()).floatValue(), j9, fB, i14);
                        }
                        if (((Number) cH3.getValue()).floatValue() - ((Number) cH4.getValue()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                            AbstractC0599m2.h(eVar, ((Number) cH3.getValue()).floatValue(), ((Number) cH4.getValue()).floatValue(), j9, fB, i14);
                        }
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarM4, (Function1) objJ, c0691n, 0);
            j11 = j10;
            i15 = i14;
            j12 = j9;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i18) {
                    AbstractC0599m2.d(pVar3, j12, j11, i15, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9 A[PHI: r2 r4 r6 r9
  0x00c9: PHI (r2v22 int) = (r2v17 int), (r2v24 int) binds: [B:85:0x00e7, B:74:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r4v5 androidx.compose.ui.p) = (r4v2 androidx.compose.ui.p), (r4v8 androidx.compose.ui.p) binds: [B:85:0x00e7, B:74:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r6v9 long) = (r6v7 long), (r6v6 long) binds: [B:85:0x00e7, B:74:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r9v7 long) = (r9v3 long), (r9v2 long) binds: [B:85:0x00e7, B:74:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0103  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Code duplicated, block: B:99:0x012d  */
    public static final void e(final float f10, int i3, final int i10, final int i11, long j2, long j3, InterfaceC0683j interfaceC0683j, androidx.compose.ui.p pVar) {
        int i12;
        androidx.compose.ui.p pVar2;
        long jC;
        long jD;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.p pVar3;
        long j9;
        int i16;
        boolean z10;
        Object objJ;
        C0691n c0691n;
        final androidx.compose.ui.p pVar4;
        final long j10;
        final long j11;
        final int i17;
        C0699r0 c0699r0S;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(905419617);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c0691n2.c(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                pVar2 = pVar;
                i12 |= c0691n2.f(pVar2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i11 & 4) == 0) {
                    jC = j2;
                    int i19 = c0691n2.e(jC) ? 256 : 128;
                    i12 |= i19;
                } else {
                    jC = j2;
                }
                i12 |= i19;
            } else {
                jC = j2;
            }
            if ((i10 & 3072) == 0) {
                if ((i11 & 8) == 0) {
                    jD = j3;
                    int i20 = c0691n2.e(jD) ? 2048 : 1024;
                    i12 |= i20;
                } else {
                    jD = j3;
                }
                i12 |= i20;
            } else {
                jD = j3;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    i14 = i3;
                    if (c0691n2.d(i14)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i12 & 9363) == 9362 || !c0691n2.z()) {
                    c0691n2.P();
                    if ((i10 & 1) != 0 || c0691n2.y()) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jC = AbstractC0594l2.c(c0691n2);
                        }
                        if ((i11 & 8) != 0) {
                            jD = AbstractC0594l2.d(c0691n2);
                            i12 &= -7169;
                        }
                        if (i13 != 0) {
                            float f11 = AbstractC0594l2.f10323a;
                            j9 = jC;
                            i16 = 0;
                        }
                        c0691n2.r();
                        c0691n2.U(-1348535908);
                        if ((i12 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objJ = c0691n2.J();
                        if (z10 || objJ == C0681i.f10754a) {
                            objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(f10);
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n = c0691n2;
                        long j12 = jD;
                        androidx.compose.ui.p pVar5 = pVar3;
                        f((p051dc.a) objJ, pVar5, j9, j12, i16, c0691n, i12 & 65520, 0);
                        pVar4 = pVar5;
                        j10 = j9;
                        j11 = j12;
                        i17 = i16;
                    } else {
                        c0691n2.N();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        pVar3 = pVar2;
                    }
                    i16 = i14;
                    j9 = jC;
                    c0691n2.r();
                    c0691n2.U(-1348535908);
                    if ((i12 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(f10);
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n = c0691n2;
                    long j13 = jD;
                    androidx.compose.ui.p pVar6 = pVar3;
                    f((p051dc.a) objJ, pVar6, j9, j13, i16, c0691n, i12 & 65520, 0);
                    pVar4 = pVar6;
                    j10 = j9;
                    j11 = j13;
                    i17 = i16;
                } else {
                    c0691n2.N();
                    c0691n = c0691n2;
                    pVar4 = pVar2;
                    j10 = jC;
                    j11 = jD;
                    i17 = i14;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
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
                            float f12 = f10;
                            androidx.compose.ui.p pVar7 = pVar4;
                            AbstractC0599m2.e(f12, i17, C0663c.V(i10 | 1), i11, j10, j11, interfaceC0683j2, pVar7);
                        }
                    };
                }
            }
            i12 |= 24576;
            i14 = i3;
            if ((i12 & 9363) == 9362) {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f12 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f13 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                }
                c0691n2.r();
                c0691n2.U(-1348535908);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j14 = jD;
                androidx.compose.ui.p pVar7 = pVar3;
                f((p051dc.a) objJ, pVar7, j9, j14, i16, c0691n, i12 & 65520, 0);
                pVar4 = pVar7;
                j10 = j9;
                j11 = j14;
                i17 = i16;
            } else {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f14 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f15 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                }
                c0691n2.r();
                c0691n2.U(-1348535908);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j15 = jD;
                androidx.compose.ui.p pVar8 = pVar3;
                f((p051dc.a) objJ, pVar8, j9, j15, i16, c0691n, i12 & 65520, 0);
                pVar4 = pVar8;
                j10 = j9;
                j11 = j15;
                i17 = i16;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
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
                        float f16 = f10;
                        androidx.compose.ui.p pVar9 = pVar4;
                        AbstractC0599m2.e(f16, i17, C0663c.V(i10 | 1), i11, j10, j11, interfaceC0683j2, pVar9);
                    }
                };
            }
        }
        i12 |= 48;
        pVar2 = pVar;
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                jC = j2;
                if (c0691n2.e(jC)) {
                }
                i12 |= i19;
            } else {
                jC = j2;
            }
            i12 |= i19;
        } else {
            jC = j2;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                jD = j3;
                if (c0691n2.e(jD)) {
                }
                i12 |= i20;
            } else {
                jD = j3;
            }
            i12 |= i20;
        } else {
            jD = j3;
        }
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                i14 = i3;
                if (c0691n2.d(i14)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            if ((i12 & 9363) == 9362) {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f16 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f17 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                }
                c0691n2.r();
                c0691n2.U(-1348535908);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j16 = jD;
                androidx.compose.ui.p pVar9 = pVar3;
                f((p051dc.a) objJ, pVar9, j9, j16, i16, c0691n, i12 & 65520, 0);
                pVar4 = pVar9;
                j10 = j9;
                j11 = j16;
                i17 = i16;
            } else {
                c0691n2.P();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f18 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        jC = AbstractC0594l2.c(c0691n2);
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n2);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f19 = AbstractC0594l2.f10323a;
                        j9 = jC;
                        i16 = 0;
                    } else {
                        i16 = i14;
                        j9 = jC;
                    }
                }
                c0691n2.r();
                c0691n2.U(-1348535908);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(f10);
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                c0691n = c0691n2;
                long j17 = jD;
                androidx.compose.ui.p pVar10 = pVar3;
                f((p051dc.a) objJ, pVar10, j9, j17, i16, c0691n, i12 & 65520, 0);
                pVar4 = pVar10;
                j10 = j9;
                j11 = j17;
                i17 = i16;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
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
                        float f110 = f10;
                        androidx.compose.ui.p pVar11 = pVar4;
                        AbstractC0599m2.e(f110, i17, C0663c.V(i10 | 1), i11, j10, j11, interfaceC0683j2, pVar11);
                    }
                };
            }
        }
        i12 |= 24576;
        i14 = i3;
        if ((i12 & 9363) == 9362) {
            c0691n2.P();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jC = AbstractC0594l2.c(c0691n2);
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n2);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f110 = AbstractC0594l2.f10323a;
                    j9 = jC;
                    i16 = 0;
                } else {
                    i16 = i14;
                    j9 = jC;
                }
            } else {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jC = AbstractC0594l2.c(c0691n2);
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n2);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f111 = AbstractC0594l2.f10323a;
                    j9 = jC;
                    i16 = 0;
                } else {
                    i16 = i14;
                    j9 = jC;
                }
            }
            c0691n2.r();
            c0691n2.U(-1348535908);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n2.J();
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            c0691n = c0691n2;
            long j18 = jD;
            androidx.compose.ui.p pVar11 = pVar3;
            f((p051dc.a) objJ, pVar11, j9, j18, i16, c0691n, i12 & 65520, 0);
            pVar4 = pVar11;
            j10 = j9;
            j11 = j18;
            i17 = i16;
        } else {
            c0691n2.P();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jC = AbstractC0594l2.c(c0691n2);
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n2);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f112 = AbstractC0594l2.f10323a;
                    j9 = jC;
                    i16 = 0;
                } else {
                    i16 = i14;
                    j9 = jC;
                }
            } else {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    jC = AbstractC0594l2.c(c0691n2);
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n2);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f113 = AbstractC0594l2.f10323a;
                    j9 = jC;
                    i16 = 0;
                } else {
                    i16 = i14;
                    j9 = jC;
                }
            }
            c0691n2.r();
            c0691n2.U(-1348535908);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n2.J();
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(f10);
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            c0691n = c0691n2;
            long j19 = jD;
            androidx.compose.ui.p pVar12 = pVar3;
            f((p051dc.a) objJ, pVar12, j9, j19, i16, c0691n, i12 & 65520, 0);
            pVar4 = pVar12;
            j10 = j9;
            j11 = j19;
            i17 = i16;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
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
                    float f114 = f10;
                    androidx.compose.ui.p pVar13 = pVar4;
                    AbstractC0599m2.e(f114, i17, C0663c.V(i10 | 1), i11, j10, j11, interfaceC0683j2, pVar13);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0154  */
    /* JADX WARN: Code duplicated, block: B:107:0x0163  */
    /* JADX WARN: Code duplicated, block: B:108:0x0165  */
    /* JADX WARN: Code duplicated, block: B:111:0x0174  */
    /* JADX WARN: Code duplicated, block: B:113:0x017a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0188 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x0190  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4 A[PHI: r2 r4 r9 r12
  0x00c4: PHI (r2v27 int) = (r2v17 int), (r2v29 int) binds: [B:83:0x00e1, B:72:0x00c3] A[DONT_GENERATE, DONT_INLINE]
  0x00c4: PHI (r4v5 androidx.compose.ui.p) = (r4v2 androidx.compose.ui.p), (r4v8 androidx.compose.ui.p) binds: [B:83:0x00e1, B:72:0x00c3] A[DONT_GENERATE, DONT_INLINE]
  0x00c4: PHI (r9v5 long) = (r9v2 long), (r9v1 long) binds: [B:83:0x00e1, B:72:0x00c3] A[DONT_GENERATE, DONT_INLINE]
  0x00c4: PHI (r12v5 long) = (r12v2 long), (r12v1 long) binds: [B:83:0x00e1, B:72:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0127  */
    /* JADX WARN: Code duplicated, block: B:99:0x014e  */
    public static final void f(final p051dc.a aVar, androidx.compose.ui.p pVar, long j2, long j3, int i3, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.p pVar2;
        long jC;
        long jD;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.p pVar3;
        final int i16;
        boolean z10;
        Object objJ;
        final p051dc.a aVar2;
        boolean zF;
        Object objJ2;
        boolean z11;
        boolean zF2;
        Object objJ3;
        final long j9;
        final long j10;
        final androidx.compose.ui.p pVar4;
        final long j11;
        final int i17;
        final long j12;
        C0699r0 c0699r0S;
        int i18;
        int i19;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1796992155);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c0691n.h(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                pVar2 = pVar;
                i12 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                jC = j2;
                if ((i11 & 4) == 0 || !c0691n.e(jC)) {
                    i19 = 128;
                } else {
                    i19 = 256;
                }
                i12 |= i19;
            } else {
                jC = j2;
            }
            if ((i10 & 3072) == 0) {
                jD = j3;
                if ((i11 & 8) == 0 || !c0691n.e(jD)) {
                    i18 = 1024;
                } else {
                    i18 = 2048;
                }
                i12 |= i18;
            } else {
                jD = j3;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    i14 = i3;
                    if (c0691n.d(i14)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i12 & 9363) == 9362 || !c0691n.z()) {
                    c0691n.P();
                    if ((i10 & 1) != 0 || c0691n.y()) {
                        if (i20 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i11 & 4) != 0) {
                            jC = AbstractC0594l2.c(c0691n);
                            i12 &= -897;
                        }
                        if ((i11 & 8) != 0) {
                            jD = AbstractC0594l2.d(c0691n);
                            i12 &= -7169;
                        }
                        if (i13 != 0) {
                            float f10 = AbstractC0594l2.f10323a;
                            i16 = 0;
                        }
                        c0691n.r();
                        c0691n.U(-1348540816);
                        if ((i12 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objJ = c0691n.J();
                        androidx.compose.runtime.T t3 = C0681i.f10754a;
                        if (z10 || objJ == t3) {
                            objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                }
                            };
                            c0691n.d0(objJ);
                        }
                        aVar2 = (p051dc.a) objJ;
                        c0691n.q(false);
                        androidx.compose.ui.p pVarF0 = pVar3.f0(f10339b);
                        c0691n.U(-1348540664);
                        zF = c0691n.f(aVar2);
                        objJ2 = c0691n.J();
                        if (zF || objJ2 == t3) {
                            objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.semantics.v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                                }
                            };
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVarM = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF0, true, (Function1) objJ2), c, f10340d);
                        c0691n.U(-1348540492);
                        boolean z12 = (((i12 & 7168) ^ 3072) <= 2048 && c0691n.e(jD)) || (i12 & 3072) == 2048;
                        if ((57344 & i12) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
                        objJ3 = c0691n.J();
                        if (!zF2 || objJ3 == t3) {
                            j9 = jC;
                            j10 = jD;
                            objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                                    float fB = F.f.b(eVar.c());
                                    AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                                    AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                                }
                            };
                            c0691n.d0(objJ3);
                        } else {
                            j9 = jC;
                            j10 = jD;
                        }
                        c0691n.q(false);
                        AbstractC0446i.b(pVarM, (Function1) objJ3, c0691n, 0);
                        pVar4 = pVar3;
                        j11 = j10;
                        i17 = i16;
                        j12 = j9;
                    } else {
                        c0691n.N();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        pVar3 = pVar2;
                    }
                    i16 = i14;
                    c0691n.r();
                    c0691n.U(-1348540816);
                    if ((i12 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n.J();
                    androidx.compose.runtime.T t8 = C0681i.f10754a;
                    if (z10) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n.d0(objJ);
                    } else {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n.d0(objJ);
                    }
                    aVar2 = (p051dc.a) objJ;
                    c0691n.q(false);
                    androidx.compose.ui.p pVarF1 = pVar3.f0(f10339b);
                    c0691n.U(-1348540664);
                    zF = c0691n.f(aVar2);
                    objJ2 = c0691n.J();
                    if (zF) {
                        objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                            }
                        };
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                            }
                        };
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarM2 = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF1, true, (Function1) objJ2), c, f10340d);
                    c0691n.U(-1348540492);
                    if (((i12 & 7168) ^ 3072) <= 2048) {
                    }
                    if ((57344 & i12) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
                    objJ3 = c0691n.J();
                    if (zF2) {
                        j9 = jC;
                        j10 = jD;
                        objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                                float fB = F.f.b(eVar.c());
                                AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                                AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        j9 = jC;
                        j10 = jD;
                        objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                                float fB = F.f.b(eVar.c());
                                AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                                AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    AbstractC0446i.b(pVarM2, (Function1) objJ3, c0691n, 0);
                    pVar4 = pVar3;
                    j11 = j10;
                    i17 = i16;
                    j12 = j9;
                } else {
                    c0691n.N();
                    pVar4 = pVar2;
                    j12 = jC;
                    j11 = jD;
                    i17 = i14;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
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
                            AbstractC0599m2.f(aVar, pVar4, j12, j11, i17, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 24576;
            i14 = i3;
            if ((i12 & 9363) == 9362) {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f11 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f12 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                }
                c0691n.r();
                c0691n.U(-1348540816);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t10 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                androidx.compose.ui.p pVarF2 = pVar3.f0(f10339b);
                c0691n.U(-1348540664);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarM3 = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF2, true, (Function1) objJ2), c, f10340d);
                c0691n.U(-1348540492);
                if (((i12 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i12) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
                objJ3 = c0691n.J();
                if (zF2) {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarM3, (Function1) objJ3, c0691n, 0);
                pVar4 = pVar3;
                j11 = j10;
                i17 = i16;
                j12 = j9;
            } else {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f13 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f14 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                }
                c0691n.r();
                c0691n.U(-1348540816);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t11 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                androidx.compose.ui.p pVarF3 = pVar3.f0(f10339b);
                c0691n.U(-1348540664);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarM4 = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF3, true, (Function1) objJ2), c, f10340d);
                c0691n.U(-1348540492);
                if (((i12 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i12) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
                objJ3 = c0691n.J();
                if (zF2) {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarM4, (Function1) objJ3, c0691n, 0);
                pVar4 = pVar3;
                j11 = j10;
                i17 = i16;
                j12 = j9;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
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
                        AbstractC0599m2.f(aVar, pVar4, j12, j11, i17, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 48;
        pVar2 = pVar;
        if ((i10 & 384) == 0) {
            jC = j2;
            if ((i11 & 4) == 0) {
                i19 = 128;
            } else {
                i19 = 128;
            }
            i12 |= i19;
        } else {
            jC = j2;
        }
        if ((i10 & 3072) == 0) {
            jD = j3;
            if ((i11 & 8) == 0) {
                i18 = 1024;
            } else {
                i18 = 1024;
            }
            i12 |= i18;
        } else {
            jD = j3;
        }
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                i14 = i3;
                if (c0691n.d(i14)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            if ((i12 & 9363) == 9362) {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f15 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f16 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                }
                c0691n.r();
                c0691n.U(-1348540816);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t12 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                androidx.compose.ui.p pVarF4 = pVar3.f0(f10339b);
                c0691n.U(-1348540664);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarM5 = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF4, true, (Function1) objJ2), c, f10340d);
                c0691n.U(-1348540492);
                if (((i12 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i12) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
                objJ3 = c0691n.J();
                if (zF2) {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarM5, (Function1) objJ3, c0691n, 0);
                pVar4 = pVar3;
                j11 = j10;
                i17 = i16;
                j12 = j9;
            } else {
                c0691n.P();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f17 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                } else {
                    if (i20 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i11 & 4) != 0) {
                        jC = AbstractC0594l2.c(c0691n);
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        jD = AbstractC0594l2.d(c0691n);
                        i12 &= -7169;
                    }
                    if (i13 != 0) {
                        float f18 = AbstractC0594l2.f10323a;
                        i16 = 0;
                    } else {
                        i16 = i14;
                    }
                }
                c0691n.r();
                c0691n.U(-1348540816);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n.J();
                androidx.compose.runtime.T t13 = C0681i.f10754a;
                if (z10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n.d0(objJ);
                }
                aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                androidx.compose.ui.p pVarF5 = pVar3.f0(f10339b);
                c0691n.U(-1348540664);
                zF = c0691n.f(aVar2);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarM6 = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF5, true, (Function1) objJ2), c, f10340d);
                c0691n.U(-1348540492);
                if (((i12 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i12) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
                objJ3 = c0691n.J();
                if (zF2) {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    j9 = jC;
                    j10 = jD;
                    objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                            float fB = F.f.b(eVar.c());
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                            AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                AbstractC0446i.b(pVarM6, (Function1) objJ3, c0691n, 0);
                pVar4 = pVar3;
                j11 = j10;
                i17 = i16;
                j12 = j9;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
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
                        AbstractC0599m2.f(aVar, pVar4, j12, j11, i17, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 24576;
        i14 = i3;
        if ((i12 & 9363) == 9362) {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f19 = AbstractC0594l2.f10323a;
                    i16 = 0;
                } else {
                    i16 = i14;
                }
            } else {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f110 = AbstractC0594l2.f10323a;
                    i16 = 0;
                } else {
                    i16 = i14;
                }
            }
            c0691n.r();
            c0691n.U(-1348540816);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n.J();
            androidx.compose.runtime.T t14 = C0681i.f10754a;
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            }
            aVar2 = (p051dc.a) objJ;
            c0691n.q(false);
            androidx.compose.ui.p pVarF6 = pVar3.f0(f10339b);
            c0691n.U(-1348540664);
            zF = c0691n.f(aVar2);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            } else {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarM7 = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF6, true, (Function1) objJ2), c, f10340d);
            c0691n.U(-1348540492);
            if (((i12 & 7168) ^ 3072) <= 2048) {
            }
            if ((57344 & i12) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
            objJ3 = c0691n.J();
            if (zF2) {
                j9 = jC;
                j10 = jD;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                j9 = jC;
                j10 = jD;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarM7, (Function1) objJ3, c0691n, 0);
            pVar4 = pVar3;
            j11 = j10;
            i17 = i16;
            j12 = j9;
        } else {
            c0691n.P();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f111 = AbstractC0594l2.f10323a;
                    i16 = 0;
                } else {
                    i16 = i14;
                }
            } else {
                if (i20 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i11 & 4) != 0) {
                    jC = AbstractC0594l2.c(c0691n);
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    jD = AbstractC0594l2.d(c0691n);
                    i12 &= -7169;
                }
                if (i13 != 0) {
                    float f112 = AbstractC0594l2.f10323a;
                    i16 = 0;
                } else {
                    i16 = i14;
                }
            }
            c0691n.r();
            c0691n.U(-1348540816);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n.J();
            androidx.compose.runtime.T t15 = C0681i.f10754a;
            if (z10) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(p000a.a.o(((Number) aVar.invoke()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n.d0(objJ);
            }
            aVar2 = (p051dc.a) objJ;
            c0691n.q(false);
            androidx.compose.ui.p pVarF7 = pVar3.f0(f10339b);
            c0691n.U(-1348540664);
            zF = c0691n.f(aVar2);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            } else {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) aVar2.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarM8 = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.b(pVarF7, true, (Function1) objJ2), c, f10340d);
            c0691n.U(-1348540492);
            if (((i12 & 7168) ^ 3072) <= 2048) {
            }
            if ((57344 & i12) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            zF2 = ((((i12 & 896) ^ 384) <= 256 && c0691n.e(jC)) || (i12 & 384) == 256) | z11 | z12 | c0691n.f(aVar2);
            objJ3 = c0691n.J();
            if (zF2) {
                j9 = jC;
                j10 = jD;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                j9 = jC;
                j10 = jD;
                objJ3 = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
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
                        float fB = F.f.b(eVar.c());
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, j10, fB, i16);
                        AbstractC0599m2.h(eVar, CropImageView.DEFAULT_ASPECT_RATIO, ((Number) aVar2.invoke()).floatValue(), j9, fB, i16);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarM8, (Function1) objJ3, c0691n, 0);
            pVar4 = pVar3;
            j11 = j10;
            i17 = i16;
            j12 = j9;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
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
                    AbstractC0599m2.f(aVar, pVar4, j12, j11, i17, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }

    public static final void g(G.e eVar, float f10, float f11, long j2, G.i iVar) {
        float f12 = 2;
        float f13 = iVar.f2097a / f12;
        float fD = F.f.d(eVar.c()) - (f12 * f13);
        G.e.M(eVar, j2, f10, f11, p000a.a.b(f13, f13), com.bumptech.glide.d.a(fD, fD), CropImageView.DEFAULT_ASPECT_RATIO, iVar, 832);
    }

    public static final void h(G.e eVar, float f10, float f11, long j2, float f12, int i3) {
        float fD = F.f.d(eVar.c());
        float fB = F.f.b(eVar.c());
        float f13 = 2;
        float f14 = fB / f13;
        boolean z10 = eVar.getLayoutDirection() == LayoutDirection.Ltr;
        float f15 = (z10 ? f10 : 1.0f - f11) * fD;
        float f16 = (z10 ? f11 : 1.0f - f10) * fD;
        if (i3 == 0 || fB > fD) {
            eVar.z0(j2, p000a.a.b(f15, f14), p000a.a.b(f16, f14), f12, (480 & 16) != 0 ? 0 : 0, 3);
            return;
        }
        float f17 = f12 / f13;
        p119ic.e eVar2 = new p119ic.e(f17, fD - f17);
        float fFloatValue = ((Number) p000a.a.s(Float.valueOf(f15), eVar2)).floatValue();
        float fFloatValue2 = ((Number) p000a.a.s(Float.valueOf(f16), eVar2)).floatValue();
        if (Math.abs(f11 - f10) > CropImageView.DEFAULT_ASPECT_RATIO) {
            eVar.z0(j2, p000a.a.b(fFloatValue, f14), p000a.a.b(fFloatValue2, f14), f12, (480 & 16) != 0 ? 0 : i3, 3);
        }
    }
}
