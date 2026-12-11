package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.unit.LayoutDirection;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q2 f9995a = new Q2();

    public static final void d(G.e eVar, float[] fArr, float f10, float f11, long j, long j2, long j3, long j9) {
        boolean z10 = eVar.getLayoutDirection() == LayoutDirection.Rtl;
        long jB = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, F.c.e(eVar.t0()));
        long jB2 = p000a.a.b(F.f.d(eVar.c()), F.c.e(eVar.t0()));
        long j10 = jB;
        long j11 = z10 ? jB2 : j10;
        if (!z10) {
            j10 = jB2;
        }
        float fK0 = eVar.k0(R2.f10001d);
        float fK1 = eVar.k0(R2.f10002e);
        eVar.z0(j, j11, j10, fK1, (480 & 16) != 0 ? 0 : 1, 3);
        long j12 = j11;
        long j13 = j10;
        eVar.z0(j2, p000a.a.b(((F.c.d(j13) - F.c.d(j12)) * f10) + F.c.d(j12), F.c.e(eVar.t0())), p000a.a.b(((F.c.d(j13) - F.c.d(j12)) * f11) + F.c.d(j12), F.c.e(eVar.t0())), fK1, (480 & 16) != 0 ? 0 : 1, 3);
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            float f12 = fArr[i3];
            G.e.Q(eVar, (f12 > f11 || f12 < f10) ? j3 : j9, fK0 / 2.0f, p000a.a.b(F.c.d(p000a.a.b(ve.a.K(F.c.d(j12), F.c.d(j13), f12), ve.a.K(F.c.e(j12), F.c.e(j13), f12))), F.c.e(eVar.t0())), null, 0, 120);
        }
    }

    public static P2 e(InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1376295968);
        C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
        P2 p3 = c0562f0.f10199l0;
        if (p3 == null) {
            long jC = AbstractC0572h0.c(c0562f0, p285y.X.f38677e);
            long jC2 = AbstractC0572h0.c(c0562f0, p285y.X.f38674a);
            long jB = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.X.f38682l));
            long jC3 = AbstractC0572h0.c(c0562f0, p285y.X.f38681i);
            long jB2 = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.X.f38685o));
            long j = androidx.compose.ui.graphics.C.j(C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.X.c)), c0562f0.f10206p);
            long jB3 = C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.X.f38675b));
            ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.X.f38684n;
            P2 p10 = new P2(jC, jC2, jB, jC3, jB2, j, jB3, C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens)), C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, p285y.X.f38676d)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens)));
            c0562f0.f10199l0 = p10;
            p3 = p10;
        }
        c0691n.q(false);
        return p3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x0135  */
    /* JADX WARN: Code duplicated, block: B:108:0x014c  */
    /* JADX WARN: Code duplicated, block: B:109:0x014f  */
    /* JADX WARN: Code duplicated, block: B:112:0x018d  */
    /* JADX WARN: Code duplicated, block: B:113:0x018f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0197  */
    /* JADX WARN: Code duplicated, block: B:117:0x019a  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    public final void a(final androidx.compose.foundation.interaction.m mVar, androidx.compose.ui.p pVar, P2 p3, boolean z10, long j, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        androidx.compose.ui.p pVar2;
        P2 p2E;
        int i12;
        boolean z11;
        int i13;
        int i14;
        long j2;
        int i15;
        int i16;
        androidx.compose.ui.p pVar3;
        int i17;
        long j3;
        boolean z12;
        Object objJ;
        androidx.compose.runtime.T t3;
        androidx.compose.runtime.snapshots.p pVar4;
        boolean z13;
        Object objJ2;
        float f10;
        boolean z14;
        boolean z15;
        long j9;
        final P2 p10;
        final long j10;
        final boolean z16;
        final androidx.compose.ui.p pVar5;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-290277409);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(mVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i18 = i10 & 2;
        if (i18 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i10 & 4) == 0) {
                    p2E = p3;
                    int i19 = c0691n.f(p2E) ? 256 : 128;
                    i11 |= i19;
                } else {
                    p2E = p3;
                }
                i11 |= i19;
            } else {
                p2E = p3;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i3 & 3072) == 0) {
                    z11 = z10;
                    if (c0691n.g(z11)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 16;
                if (i14 != 0) {
                    if ((i3 & 24576) == 0) {
                        j2 = j;
                        if (c0691n.e(j2)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 32) != 0) {
                        if ((i3 & 196608) == 0) {
                            if (c0691n.f(this)) {
                                i16 = 131072;
                            } else {
                                i16 = DataUtil.SIZE_64K;
                            }
                            i11 |= i16;
                        }
                        if ((74899 & i11) == 74898 || !c0691n.z()) {
                            c0691n.P();
                            if ((i3 & 1) != 0 || c0691n.y()) {
                                if (i18 != 0) {
                                    pVar3 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar3 = pVar2;
                                }
                                if ((i10 & 4) != 0) {
                                    i11 &= -897;
                                    p2E = e(c0691n);
                                }
                                if (i12 != 0) {
                                    z11 = true;
                                }
                                if (i14 != 0) {
                                    j3 = R2.f9999a;
                                    i17 = i11;
                                    z12 = z11;
                                } else {
                                    i17 = i11;
                                }
                                c0691n.r();
                                c0691n.U(-1142853013);
                                objJ = c0691n.J();
                                t3 = C0681i.f10754a;
                                if (objJ == t3) {
                                    objJ = new androidx.compose.runtime.snapshots.p();
                                    c0691n.d0(objJ);
                                }
                                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                                c0691n.q(false);
                                c0691n.U(-1142852924);
                                if ((i17 & 14) == 4) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                objJ2 = c0691n.J();
                                if (z13 || objJ2 == t3) {
                                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                                    c0691n.d0(objJ2);
                                }
                                c0691n.q(false);
                                C0663c.e(c0691n, mVar, (Function2) objJ2);
                                if (pVar4.isEmpty()) {
                                    f10 = R2.f10000b;
                                } else {
                                    f10 = R2.c;
                                }
                                androidx.compose.ui.graphics.W wA = J2.a(p285y.X.f38679g, c0691n);
                                FillElement fillElement = androidx.compose.foundation.layout.j0.f8717a;
                                z14 = z12;
                                androidx.compose.ui.p pVar6 = pVar3;
                                androidx.compose.ui.p pVarI = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                                if (z14) {
                                    z15 = false;
                                } else {
                                    z15 = false;
                                    f10 = 0;
                                }
                                androidx.compose.ui.p pVarH = androidx.compose.ui.draw.f.h(pVarI, f10, wA, z15);
                                if (z14) {
                                    j9 = p2E.f9980a;
                                } else {
                                    j9 = p2E.f9984f;
                                }
                                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH, j9, wA));
                                long j11 = j3;
                                p10 = p2E;
                                j10 = j11;
                                z16 = z14;
                                pVar5 = pVar6;
                            } else {
                                c0691n.N();
                                if ((i10 & 4) != 0) {
                                    i11 &= -897;
                                }
                                i17 = i11;
                                pVar3 = pVar2;
                            }
                            z12 = z11;
                            j3 = j2;
                            c0691n.r();
                            c0691n.U(-1142853013);
                            objJ = c0691n.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                objJ = new androidx.compose.runtime.snapshots.p();
                                c0691n.d0(objJ);
                            }
                            pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                            c0691n.q(false);
                            c0691n.U(-1142852924);
                            if ((i17 & 14) == 4) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            objJ2 = c0691n.J();
                            if (z13) {
                                objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                                c0691n.d0(objJ2);
                            } else {
                                objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                                c0691n.d0(objJ2);
                            }
                            c0691n.q(false);
                            C0663c.e(c0691n, mVar, (Function2) objJ2);
                            if (pVar4.isEmpty()) {
                                f10 = R2.c;
                            } else {
                                f10 = R2.f10000b;
                            }
                            androidx.compose.ui.graphics.W wA2 = J2.a(p285y.X.f38679g, c0691n);
                            FillElement fillElement2 = androidx.compose.foundation.layout.j0.f8717a;
                            z14 = z12;
                            androidx.compose.ui.p pVar7 = pVar3;
                            androidx.compose.ui.p pVarI2 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                            if (z14) {
                                z15 = false;
                            } else {
                                z15 = false;
                                f10 = 0;
                            }
                            androidx.compose.ui.p pVarH2 = androidx.compose.ui.draw.f.h(pVarI2, f10, wA2, z15);
                            if (z14) {
                                j9 = p2E.f9980a;
                            } else {
                                j9 = p2E.f9984f;
                            }
                            AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH2, j9, wA2));
                            long j12 = j3;
                            p10 = p2E;
                            j10 = j12;
                            z16 = z14;
                            pVar5 = pVar7;
                        } else {
                            c0691n.N();
                            pVar5 = pVar2;
                            p10 = p2E;
                            z16 = z11;
                            j10 = j2;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                    this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                                }
                            };
                        }
                    }
                    i11 |= 196608;
                    if ((74899 & i11) == 74898) {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA3 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement3 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar8 = pVar3;
                        androidx.compose.ui.p pVarI3 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH3 = androidx.compose.ui.draw.f.h(pVarI3, f10, wA3, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH3, j9, wA3));
                        long j13 = j3;
                        p10 = p2E;
                        j10 = j13;
                        z16 = z14;
                        pVar5 = pVar8;
                    } else {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA4 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement4 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar9 = pVar3;
                        androidx.compose.ui.p pVarI4 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH4 = androidx.compose.ui.draw.f.h(pVarI4, f10, wA4, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH4, j9, wA4));
                        long j14 = j3;
                        p10 = p2E;
                        j10 = j14;
                        z16 = z14;
                        pVar5 = pVar9;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 24576;
                j2 = j;
                if ((i10 & 32) != 0) {
                    if ((i3 & 196608) == 0) {
                        if (c0691n.f(this)) {
                            i16 = 131072;
                        } else {
                            i16 = DataUtil.SIZE_64K;
                        }
                        i11 |= i16;
                    }
                    if ((74899 & i11) == 74898) {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA5 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement5 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar10 = pVar3;
                        androidx.compose.ui.p pVarI5 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH5 = androidx.compose.ui.draw.f.h(pVarI5, f10, wA5, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH5, j9, wA5));
                        long j15 = j3;
                        p10 = p2E;
                        j10 = j15;
                        z16 = z14;
                        pVar5 = pVar10;
                    } else {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA6 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement6 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar11 = pVar3;
                        androidx.compose.ui.p pVarI6 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH6 = androidx.compose.ui.draw.f.h(pVarI6, f10, wA6, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH6, j9, wA6));
                        long j16 = j3;
                        p10 = p2E;
                        j10 = j16;
                        z16 = z14;
                        pVar5 = pVar11;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 196608;
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA7 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement7 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar12 = pVar3;
                    androidx.compose.ui.p pVarI7 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH7 = androidx.compose.ui.draw.f.h(pVarI7, f10, wA7, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH7, j9, wA7));
                    long j17 = j3;
                    p10 = p2E;
                    j10 = j17;
                    z16 = z14;
                    pVar5 = pVar12;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA8 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement8 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar13 = pVar3;
                    androidx.compose.ui.p pVarI8 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH8 = androidx.compose.ui.draw.f.h(pVarI8, f10, wA8, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH8, j9, wA8));
                    long j18 = j3;
                    p10 = p2E;
                    j10 = j18;
                    z16 = z14;
                    pVar5 = pVar13;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            z11 = z10;
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i3 & 24576) == 0) {
                    j2 = j;
                    if (c0691n.e(j2)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if ((i10 & 32) != 0) {
                    if ((i3 & 196608) == 0) {
                        if (c0691n.f(this)) {
                            i16 = 131072;
                        } else {
                            i16 = DataUtil.SIZE_64K;
                        }
                        i11 |= i16;
                    }
                    if ((74899 & i11) == 74898) {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA9 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement9 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar14 = pVar3;
                        androidx.compose.ui.p pVarI9 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH9 = androidx.compose.ui.draw.f.h(pVarI9, f10, wA9, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH9, j9, wA9));
                        long j19 = j3;
                        p10 = p2E;
                        j10 = j19;
                        z16 = z14;
                        pVar5 = pVar14;
                    } else {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA10 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement10 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar15 = pVar3;
                        androidx.compose.ui.p pVarI10 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH10 = androidx.compose.ui.draw.f.h(pVarI10, f10, wA10, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH10, j9, wA10));
                        long j110 = j3;
                        p10 = p2E;
                        j10 = j110;
                        z16 = z14;
                        pVar5 = pVar15;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 196608;
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA11 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement11 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar16 = pVar3;
                    androidx.compose.ui.p pVarI11 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH11 = androidx.compose.ui.draw.f.h(pVarI11, f10, wA11, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH11, j9, wA11));
                    long j111 = j3;
                    p10 = p2E;
                    j10 = j111;
                    z16 = z14;
                    pVar5 = pVar16;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA12 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement12 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar17 = pVar3;
                    androidx.compose.ui.p pVarI12 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH12 = androidx.compose.ui.draw.f.h(pVarI12, f10, wA12, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH12, j9, wA12));
                    long j112 = j3;
                    p10 = p2E;
                    j10 = j112;
                    z16 = z14;
                    pVar5 = pVar17;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            j2 = j;
            if ((i10 & 32) != 0) {
                if ((i3 & 196608) == 0) {
                    if (c0691n.f(this)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i11 |= i16;
                }
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA13 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement13 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar18 = pVar3;
                    androidx.compose.ui.p pVarI13 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH13 = androidx.compose.ui.draw.f.h(pVarI13, f10, wA13, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH13, j9, wA13));
                    long j113 = j3;
                    p10 = p2E;
                    j10 = j113;
                    z16 = z14;
                    pVar5 = pVar18;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA14 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement14 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar19 = pVar3;
                    androidx.compose.ui.p pVarI14 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH14 = androidx.compose.ui.draw.f.h(pVarI14, f10, wA14, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH14, j9, wA14));
                    long j114 = j3;
                    p10 = p2E;
                    j10 = j114;
                    z16 = z14;
                    pVar5 = pVar19;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 196608;
            if ((74899 & i11) == 74898) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA15 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement15 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar110 = pVar3;
                androidx.compose.ui.p pVarI15 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH15 = androidx.compose.ui.draw.f.h(pVarI15, f10, wA15, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH15, j9, wA15));
                long j115 = j3;
                p10 = p2E;
                j10 = j115;
                z16 = z14;
                pVar5 = pVar110;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA16 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement16 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar111 = pVar3;
                androidx.compose.ui.p pVarI16 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH16 = androidx.compose.ui.draw.f.h(pVarI16, f10, wA16, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH16, j9, wA16));
                long j116 = j3;
                p10 = p2E;
                j10 = j116;
                z16 = z14;
                pVar5 = pVar111;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                        this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                p2E = p3;
                if (c0691n.f(p2E)) {
                }
                i11 |= i19;
            } else {
                p2E = p3;
            }
            i11 |= i19;
        } else {
            p2E = p3;
        }
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i3 & 3072) == 0) {
                z11 = z10;
                if (c0691n.g(z11)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i3 & 24576) == 0) {
                    j2 = j;
                    if (c0691n.e(j2)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if ((i10 & 32) != 0) {
                    if ((i3 & 196608) == 0) {
                        if (c0691n.f(this)) {
                            i16 = 131072;
                        } else {
                            i16 = DataUtil.SIZE_64K;
                        }
                        i11 |= i16;
                    }
                    if ((74899 & i11) == 74898) {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA17 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement17 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar112 = pVar3;
                        androidx.compose.ui.p pVarI17 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH17 = androidx.compose.ui.draw.f.h(pVarI17, f10, wA17, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH17, j9, wA17));
                        long j117 = j3;
                        p10 = p2E;
                        j10 = j117;
                        z16 = z14;
                        pVar5 = pVar112;
                    } else {
                        c0691n.P();
                        if ((i3 & 1) != 0) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        } else {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                                p2E = e(c0691n);
                            }
                            if (i12 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                j3 = R2.f9999a;
                                i17 = i11;
                                z12 = z11;
                            } else {
                                i17 = i11;
                                z12 = z11;
                                j3 = j2;
                            }
                        }
                        c0691n.r();
                        c0691n.U(-1142853013);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = new androidx.compose.runtime.snapshots.p();
                            c0691n.d0(objJ);
                        }
                        pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                        c0691n.q(false);
                        c0691n.U(-1142852924);
                        if ((i17 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objJ2 = c0691n.J();
                        if (z13) {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        } else {
                            objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, mVar, (Function2) objJ2);
                        if (pVar4.isEmpty()) {
                            f10 = R2.c;
                        } else {
                            f10 = R2.f10000b;
                        }
                        androidx.compose.ui.graphics.W wA18 = J2.a(p285y.X.f38679g, c0691n);
                        FillElement fillElement18 = androidx.compose.foundation.layout.j0.f8717a;
                        z14 = z12;
                        androidx.compose.ui.p pVar113 = pVar3;
                        androidx.compose.ui.p pVarI18 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                            f10 = 0;
                        }
                        androidx.compose.ui.p pVarH18 = androidx.compose.ui.draw.f.h(pVarI18, f10, wA18, z15);
                        if (z14) {
                            j9 = p2E.f9980a;
                        } else {
                            j9 = p2E.f9984f;
                        }
                        AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH18, j9, wA18));
                        long j118 = j3;
                        p10 = p2E;
                        j10 = j118;
                        z16 = z14;
                        pVar5 = pVar113;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 196608;
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA19 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement19 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar114 = pVar3;
                    androidx.compose.ui.p pVarI19 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH19 = androidx.compose.ui.draw.f.h(pVarI19, f10, wA19, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH19, j9, wA19));
                    long j119 = j3;
                    p10 = p2E;
                    j10 = j119;
                    z16 = z14;
                    pVar5 = pVar114;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA110 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement110 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar115 = pVar3;
                    androidx.compose.ui.p pVarI110 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH110 = androidx.compose.ui.draw.f.h(pVarI110, f10, wA110, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH110, j9, wA110));
                    long j1110 = j3;
                    p10 = p2E;
                    j10 = j1110;
                    z16 = z14;
                    pVar5 = pVar115;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            j2 = j;
            if ((i10 & 32) != 0) {
                if ((i3 & 196608) == 0) {
                    if (c0691n.f(this)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i11 |= i16;
                }
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA111 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement111 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar116 = pVar3;
                    androidx.compose.ui.p pVarI111 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH111 = androidx.compose.ui.draw.f.h(pVarI111, f10, wA111, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH111, j9, wA111));
                    long j1111 = j3;
                    p10 = p2E;
                    j10 = j1111;
                    z16 = z14;
                    pVar5 = pVar116;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA112 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement112 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar117 = pVar3;
                    androidx.compose.ui.p pVarI112 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH112 = androidx.compose.ui.draw.f.h(pVarI112, f10, wA112, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH112, j9, wA112));
                    long j1112 = j3;
                    p10 = p2E;
                    j10 = j1112;
                    z16 = z14;
                    pVar5 = pVar117;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 196608;
            if ((74899 & i11) == 74898) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA113 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement113 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar118 = pVar3;
                androidx.compose.ui.p pVarI113 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH113 = androidx.compose.ui.draw.f.h(pVarI113, f10, wA113, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH113, j9, wA113));
                long j1113 = j3;
                p10 = p2E;
                j10 = j1113;
                z16 = z14;
                pVar5 = pVar118;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA114 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement114 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar119 = pVar3;
                androidx.compose.ui.p pVarI114 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH114 = androidx.compose.ui.draw.f.h(pVarI114, f10, wA114, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH114, j9, wA114));
                long j1114 = j3;
                p10 = p2E;
                j10 = j1114;
                z16 = z14;
                pVar5 = pVar119;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                        this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 3072;
        z11 = z10;
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((i3 & 24576) == 0) {
                j2 = j;
                if (c0691n.e(j2)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            if ((i10 & 32) != 0) {
                if ((i3 & 196608) == 0) {
                    if (c0691n.f(this)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i11 |= i16;
                }
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA115 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement115 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar1110 = pVar3;
                    androidx.compose.ui.p pVarI115 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH115 = androidx.compose.ui.draw.f.h(pVarI115, f10, wA115, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH115, j9, wA115));
                    long j1115 = j3;
                    p10 = p2E;
                    j10 = j1115;
                    z16 = z14;
                    pVar5 = pVar1110;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                            p2E = e(c0691n);
                        }
                        if (i12 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            j3 = R2.f9999a;
                            i17 = i11;
                            z12 = z11;
                        } else {
                            i17 = i11;
                            z12 = z11;
                            j3 = j2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(-1142853013);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new androidx.compose.runtime.snapshots.p();
                        c0691n.d0(objJ);
                    }
                    pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                    c0691n.q(false);
                    c0691n.U(-1142852924);
                    if ((i17 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z13) {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, mVar, (Function2) objJ2);
                    if (pVar4.isEmpty()) {
                        f10 = R2.c;
                    } else {
                        f10 = R2.f10000b;
                    }
                    androidx.compose.ui.graphics.W wA116 = J2.a(p285y.X.f38679g, c0691n);
                    FillElement fillElement116 = androidx.compose.foundation.layout.j0.f8717a;
                    z14 = z12;
                    androidx.compose.ui.p pVar1111 = pVar3;
                    androidx.compose.ui.p pVarI116 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                        f10 = 0;
                    }
                    androidx.compose.ui.p pVarH116 = androidx.compose.ui.draw.f.h(pVarI116, f10, wA116, z15);
                    if (z14) {
                        j9 = p2E.f9980a;
                    } else {
                        j9 = p2E.f9984f;
                    }
                    AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH116, j9, wA116));
                    long j1116 = j3;
                    p10 = p2E;
                    j10 = j1116;
                    z16 = z14;
                    pVar5 = pVar1111;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 196608;
            if ((74899 & i11) == 74898) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA117 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement117 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar1112 = pVar3;
                androidx.compose.ui.p pVarI117 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH117 = androidx.compose.ui.draw.f.h(pVarI117, f10, wA117, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH117, j9, wA117));
                long j1117 = j3;
                p10 = p2E;
                j10 = j1117;
                z16 = z14;
                pVar5 = pVar1112;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA118 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement118 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar1113 = pVar3;
                androidx.compose.ui.p pVarI118 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH118 = androidx.compose.ui.draw.f.h(pVarI118, f10, wA118, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH118, j9, wA118));
                long j1118 = j3;
                p10 = p2E;
                j10 = j1118;
                z16 = z14;
                pVar5 = pVar1113;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                        this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 24576;
        j2 = j;
        if ((i10 & 32) != 0) {
            if ((i3 & 196608) == 0) {
                if (c0691n.f(this)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i11 |= i16;
            }
            if ((74899 & i11) == 74898) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA119 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement119 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar1114 = pVar3;
                androidx.compose.ui.p pVarI119 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH119 = androidx.compose.ui.draw.f.h(pVarI119, f10, wA119, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH119, j9, wA119));
                long j1119 = j3;
                p10 = p2E;
                j10 = j1119;
                z16 = z14;
                pVar5 = pVar1114;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        p2E = e(c0691n);
                    }
                    if (i12 != 0) {
                        z11 = true;
                    }
                    if (i14 != 0) {
                        j3 = R2.f9999a;
                        i17 = i11;
                        z12 = z11;
                    } else {
                        i17 = i11;
                        z12 = z11;
                        j3 = j2;
                    }
                }
                c0691n.r();
                c0691n.U(-1142853013);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n.d0(objJ);
                }
                pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
                c0691n.q(false);
                c0691n.U(-1142852924);
                if ((i17 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objJ2 = c0691n.J();
                if (z13) {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.e(c0691n, mVar, (Function2) objJ2);
                if (pVar4.isEmpty()) {
                    f10 = R2.c;
                } else {
                    f10 = R2.f10000b;
                }
                androidx.compose.ui.graphics.W wA1110 = J2.a(p285y.X.f38679g, c0691n);
                FillElement fillElement1110 = androidx.compose.foundation.layout.j0.f8717a;
                z14 = z12;
                androidx.compose.ui.p pVar1115 = pVar3;
                androidx.compose.ui.p pVarI1110 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    f10 = 0;
                }
                androidx.compose.ui.p pVarH1110 = androidx.compose.ui.draw.f.h(pVarI1110, f10, wA1110, z15);
                if (z14) {
                    j9 = p2E.f9980a;
                } else {
                    j9 = p2E.f9984f;
                }
                AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH1110, j9, wA1110));
                long j11110 = j3;
                p10 = p2E;
                j10 = j11110;
                z16 = z14;
                pVar5 = pVar1115;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                        this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 196608;
        if ((74899 & i11) == 74898) {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    p2E = e(c0691n);
                }
                if (i12 != 0) {
                    z11 = true;
                }
                if (i14 != 0) {
                    j3 = R2.f9999a;
                    i17 = i11;
                    z12 = z11;
                } else {
                    i17 = i11;
                    z12 = z11;
                    j3 = j2;
                }
            } else {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    p2E = e(c0691n);
                }
                if (i12 != 0) {
                    z11 = true;
                }
                if (i14 != 0) {
                    j3 = R2.f9999a;
                    i17 = i11;
                    z12 = z11;
                } else {
                    i17 = i11;
                    z12 = z11;
                    j3 = j2;
                }
            }
            c0691n.r();
            c0691n.U(-1142853013);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = new androidx.compose.runtime.snapshots.p();
                c0691n.d0(objJ);
            }
            pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
            c0691n.q(false);
            c0691n.U(-1142852924);
            if ((i17 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            objJ2 = c0691n.J();
            if (z13) {
                objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                c0691n.d0(objJ2);
            } else {
                objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            C0663c.e(c0691n, mVar, (Function2) objJ2);
            if (pVar4.isEmpty()) {
                f10 = R2.c;
            } else {
                f10 = R2.f10000b;
            }
            androidx.compose.ui.graphics.W wA1111 = J2.a(p285y.X.f38679g, c0691n);
            FillElement fillElement1111 = androidx.compose.foundation.layout.j0.f8717a;
            z14 = z12;
            androidx.compose.ui.p pVar1116 = pVar3;
            androidx.compose.ui.p pVarI1111 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
            if (z14) {
                z15 = false;
            } else {
                z15 = false;
                f10 = 0;
            }
            androidx.compose.ui.p pVarH1111 = androidx.compose.ui.draw.f.h(pVarI1111, f10, wA1111, z15);
            if (z14) {
                j9 = p2E.f9980a;
            } else {
                j9 = p2E.f9984f;
            }
            AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH1111, j9, wA1111));
            long j11111 = j3;
            p10 = p2E;
            j10 = j11111;
            z16 = z14;
            pVar5 = pVar1116;
        } else {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    p2E = e(c0691n);
                }
                if (i12 != 0) {
                    z11 = true;
                }
                if (i14 != 0) {
                    j3 = R2.f9999a;
                    i17 = i11;
                    z12 = z11;
                } else {
                    i17 = i11;
                    z12 = z11;
                    j3 = j2;
                }
            } else {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    p2E = e(c0691n);
                }
                if (i12 != 0) {
                    z11 = true;
                }
                if (i14 != 0) {
                    j3 = R2.f9999a;
                    i17 = i11;
                    z12 = z11;
                } else {
                    i17 = i11;
                    z12 = z11;
                    j3 = j2;
                }
            }
            c0691n.r();
            c0691n.U(-1142853013);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = new androidx.compose.runtime.snapshots.p();
                c0691n.d0(objJ);
            }
            pVar4 = (androidx.compose.runtime.snapshots.p) objJ;
            c0691n.q(false);
            c0691n.U(-1142852924);
            if ((i17 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            objJ2 = c0691n.J();
            if (z13) {
                objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                c0691n.d0(objJ2);
            } else {
                objJ2 = new SliderDefaults$Thumb$1$1(mVar, pVar4, null);
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            C0663c.e(c0691n, mVar, (Function2) objJ2);
            if (pVar4.isEmpty()) {
                f10 = R2.c;
            } else {
                f10 = R2.f10000b;
            }
            androidx.compose.ui.graphics.W wA1112 = J2.a(p285y.X.f38679g, c0691n);
            FillElement fillElement1112 = androidx.compose.foundation.layout.j0.f8717a;
            z14 = z12;
            androidx.compose.ui.p pVar1117 = pVar3;
            androidx.compose.ui.p pVarI1112 = AbstractC0446i.i(mVar, androidx.compose.foundation.Q.a(androidx.compose.foundation.layout.j0.m(pVar3, T.g.b(j3), T.g.a(j3)), mVar, androidx.compose.material.ripple.m.a(false, p285y.X.k / 2, 0L, c0691n, 54, 4)), true);
            if (z14) {
                z15 = false;
            } else {
                z15 = false;
                f10 = 0;
            }
            androidx.compose.ui.p pVarH1112 = androidx.compose.ui.draw.f.h(pVarI1112, f10, wA1112, z15);
            if (z14) {
                j9 = p2E.f9980a;
            } else {
                j9 = p2E.f9984f;
            }
            AbstractC0451b.d(c0691n, AbstractC0446i.c(pVarH1112, j9, wA1112));
            long j11112 = j3;
            p10 = p2E;
            j10 = j11112;
            z16 = z14;
            pVar5 = pVar1117;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                    this.$tmp2_rcvr.a(mVar, pVar5, p10, z16, j10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3 A[PHI: r3 r4 r5
  0x00c3: PHI (r3v9 androidx.compose.ui.p) = (r3v2 androidx.compose.ui.p), (r3v11 androidx.compose.ui.p) binds: [B:81:0x00d8, B:71:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r4v8 androidx.compose.material3.P2) = (r4v5 androidx.compose.material3.P2), (r4v9 androidx.compose.material3.P2) binds: [B:81:0x00d8, B:71:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r5v20 int) = (r5v7 int), (r5v21 int) binds: [B:81:0x00d8, B:71:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:86:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0127  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0154  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final void b(final C0619q2 c0619q2, androidx.compose.ui.p pVar, P2 p3, boolean z10, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        androidx.compose.ui.p pVar2;
        P2 p10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        androidx.compose.ui.p pVar3;
        final P2 p2E;
        int i15;
        boolean z12;
        final long jB;
        final long jB2;
        final long jA;
        final long jA2;
        boolean z13;
        boolean zE;
        Object objJ;
        ?? r3;
        final androidx.compose.ui.p pVar4;
        final boolean z14;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1617869097);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(c0619q2) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i16 = i10 & 2;
        if (i16 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i10 & 4) == 0) {
                    p10 = p3;
                    int i17 = c0691n.f(p10) ? 256 : 128;
                    i11 |= i17;
                } else {
                    p10 = p3;
                }
                i11 |= i17;
            } else {
                p10 = p3;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i3 & 3072) == 0) {
                    z11 = z10;
                    if (c0691n.g(z11)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                if ((i10 & 16) != 0) {
                    if ((i3 & 24576) == 0) {
                        if (c0691n.f(this)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i11 |= i14;
                    }
                    if ((i11 & 9363) == 9362 || !c0691n.z()) {
                        c0691n.P();
                        if ((i3 & 1) != 0 || c0691n.y()) {
                            if (i16 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                p2E = e(c0691n);
                                i11 &= -897;
                            } else {
                                p2E = p10;
                            }
                            i15 = i11;
                            if (i12 != 0) {
                                z12 = true;
                            }
                            c0691n.r();
                            jB = p2E.b(z12, false);
                            jB2 = p2E.b(z12, true);
                            androidx.compose.ui.p pVar5 = pVar3;
                            jA = p2E.a(z12, false);
                            jA2 = p2E.a(z12, true);
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.j0.c(pVar5.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                            c0691n.U(-1134215342);
                            if ((i15 & 14) == 4) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                            objJ = c0691n.J();
                            if (!zE || objJ == C0681i.f10754a) {
                                r3 = 0;
                                Function1 function1 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                        C0619q2 c0619q3 = c0619q2;
                                        Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                                    }
                                };
                                c0691n.d0(function1);
                                objJ = function1;
                            } else {
                                r3 = 0;
                            }
                            c0691n.q(r3);
                            AbstractC0446i.b(pVarC, (Function1) objJ, c0691n, r3);
                            pVar4 = pVar5;
                            z14 = z12;
                        } else {
                            c0691n.N();
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                            }
                            pVar3 = pVar2;
                            p2E = p10;
                            i15 = i11;
                        }
                        z12 = z11;
                        c0691n.r();
                        jB = p2E.b(z12, false);
                        jB2 = p2E.b(z12, true);
                        androidx.compose.ui.p pVar6 = pVar3;
                        jA = p2E.a(z12, false);
                        jA2 = p2E.a(z12, true);
                        androidx.compose.ui.p pVarC2 = androidx.compose.foundation.layout.j0.c(pVar6.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                        c0691n.U(-1134215342);
                        if ((i15 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                        objJ = c0691n.J();
                        if (zE) {
                            r3 = 0;
                            Function1 function2 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                    C0619q2 c0619q3 = c0619q2;
                                    Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                                }
                            };
                            c0691n.d0(function2);
                            objJ = function2;
                        } else {
                            r3 = 0;
                            Function1 function3 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                    C0619q2 c0619q3 = c0619q2;
                                    Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                                }
                            };
                            c0691n.d0(function3);
                            objJ = function3;
                        }
                        c0691n.q(r3);
                        AbstractC0446i.b(pVarC2, (Function1) objJ, c0691n, r3);
                        pVar4 = pVar6;
                        z14 = z12;
                    } else {
                        c0691n.N();
                        pVar4 = pVar2;
                        p2E = p10;
                        z14 = z11;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                                this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 24576;
                if ((i11 & 9363) == 9362) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar7 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC3 = androidx.compose.foundation.layout.j0.c(pVar7.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134215342);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function4 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function4);
                        objJ = function4;
                    } else {
                        r3 = 0;
                        Function1 function5 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function5);
                        objJ = function5;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC3, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar7;
                    z14 = z12;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar8 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC4 = androidx.compose.foundation.layout.j0.c(pVar8.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134215342);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function6 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function6);
                        objJ = function6;
                    } else {
                        r3 = 0;
                        Function1 function7 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function7);
                        objJ = function7;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC4, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar8;
                    z14 = z12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                            this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            z11 = z10;
            if ((i10 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (c0691n.f(this)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i11 |= i14;
                }
                if ((i11 & 9363) == 9362) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar9 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC5 = androidx.compose.foundation.layout.j0.c(pVar9.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134215342);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function8 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function8);
                        objJ = function8;
                    } else {
                        r3 = 0;
                        Function1 function9 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function9);
                        objJ = function9;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC5, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar9;
                    z14 = z12;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar10 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC6 = androidx.compose.foundation.layout.j0.c(pVar10.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134215342);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function10 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function10);
                        objJ = function10;
                    } else {
                        r3 = 0;
                        Function1 function11 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function11);
                        objJ = function11;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC6, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar10;
                    z14 = z12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                            this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            if ((i11 & 9363) == 9362) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar11 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC7 = androidx.compose.foundation.layout.j0.c(pVar11.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134215342);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function12 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function12);
                    objJ = function12;
                } else {
                    r3 = 0;
                    Function1 function13 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function13);
                    objJ = function13;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC7, (Function1) objJ, c0691n, r3);
                pVar4 = pVar11;
                z14 = z12;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar12 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC8 = androidx.compose.foundation.layout.j0.c(pVar12.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134215342);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function14 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function14);
                    objJ = function14;
                } else {
                    r3 = 0;
                    Function1 function15 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function15);
                    objJ = function15;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC8, (Function1) objJ, c0691n, r3);
                pVar4 = pVar12;
                z14 = z12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                        this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                p10 = p3;
                if (c0691n.f(p10)) {
                }
                i11 |= i17;
            } else {
                p10 = p3;
            }
            i11 |= i17;
        } else {
            p10 = p3;
        }
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i3 & 3072) == 0) {
                z11 = z10;
                if (c0691n.g(z11)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            if ((i10 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (c0691n.f(this)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i11 |= i14;
                }
                if ((i11 & 9363) == 9362) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar13 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC9 = androidx.compose.foundation.layout.j0.c(pVar13.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134215342);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function16 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function16);
                        objJ = function16;
                    } else {
                        r3 = 0;
                        Function1 function17 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function17);
                        objJ = function17;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC9, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar13;
                    z14 = z12;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar14 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC10 = androidx.compose.foundation.layout.j0.c(pVar14.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134215342);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function18 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function18);
                        objJ = function18;
                    } else {
                        r3 = 0;
                        Function1 function19 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                                C0619q2 c0619q3 = c0619q2;
                                Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function19);
                        objJ = function19;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC10, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar14;
                    z14 = z12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                            this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            if ((i11 & 9363) == 9362) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar15 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC11 = androidx.compose.foundation.layout.j0.c(pVar15.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134215342);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function110 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function110);
                    objJ = function110;
                } else {
                    r3 = 0;
                    Function1 function111 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function111);
                    objJ = function111;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC11, (Function1) objJ, c0691n, r3);
                pVar4 = pVar15;
                z14 = z12;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar16 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC12 = androidx.compose.foundation.layout.j0.c(pVar16.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134215342);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function112 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function112);
                    objJ = function112;
                } else {
                    r3 = 0;
                    Function1 function113 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function113);
                    objJ = function113;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC12, (Function1) objJ, c0691n, r3);
                pVar4 = pVar16;
                z14 = z12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                        this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 3072;
        z11 = z10;
        if ((i10 & 16) != 0) {
            if ((i3 & 24576) == 0) {
                if (c0691n.f(this)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i11 |= i14;
            }
            if ((i11 & 9363) == 9362) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar17 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC13 = androidx.compose.foundation.layout.j0.c(pVar17.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134215342);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function114 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function114);
                    objJ = function114;
                } else {
                    r3 = 0;
                    Function1 function115 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function115);
                    objJ = function115;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC13, (Function1) objJ, c0691n, r3);
                pVar4 = pVar17;
                z14 = z12;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar18 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC14 = androidx.compose.foundation.layout.j0.c(pVar18.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134215342);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function116 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function116);
                    objJ = function116;
                } else {
                    r3 = 0;
                    Function1 function117 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                            C0619q2 c0619q3 = c0619q2;
                            Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function117);
                    objJ = function117;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC14, (Function1) objJ, c0691n, r3);
                pVar4 = pVar18;
                z14 = z12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                        this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 24576;
        if ((i11 & 9363) == 9362) {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            }
            c0691n.r();
            jB = p2E.b(z12, false);
            jB2 = p2E.b(z12, true);
            androidx.compose.ui.p pVar19 = pVar3;
            jA = p2E.a(z12, false);
            jA2 = p2E.a(z12, true);
            androidx.compose.ui.p pVarC15 = androidx.compose.foundation.layout.j0.c(pVar19.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
            c0691n.U(-1134215342);
            if ((i15 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
            objJ = c0691n.J();
            if (zE) {
                r3 = 0;
                Function1 function118 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                        C0619q2 c0619q3 = c0619q2;
                        Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function118);
                objJ = function118;
            } else {
                r3 = 0;
                Function1 function119 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                        C0619q2 c0619q3 = c0619q2;
                        Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function119);
                objJ = function119;
            }
            c0691n.q(r3);
            AbstractC0446i.b(pVarC15, (Function1) objJ, c0691n, r3);
            pVar4 = pVar19;
            z14 = z12;
        } else {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            }
            c0691n.r();
            jB = p2E.b(z12, false);
            jB2 = p2E.b(z12, true);
            androidx.compose.ui.p pVar110 = pVar3;
            jA = p2E.a(z12, false);
            jA2 = p2E.a(z12, true);
            androidx.compose.ui.p pVarC16 = androidx.compose.foundation.layout.j0.c(pVar110.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
            c0691n.U(-1134215342);
            if ((i15 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
            objJ = c0691n.J();
            if (zE) {
                r3 = 0;
                Function1 function1110 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                        C0619q2 c0619q3 = c0619q2;
                        Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function1110);
                objJ = function1110;
            } else {
                r3 = 0;
                Function1 function1111 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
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
                        C0619q2 c0619q3 = c0619q2;
                        Q2.d(eVar, c0619q3.f10420g, c0619q3.b(), c0619q2.a(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function1111);
                objJ = function1111;
            }
            c0691n.q(r3);
            AbstractC0446i.b(pVarC16, (Function1) objJ, c0691n, r3);
            pVar4 = pVar110;
            z14 = z12;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$6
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
                    this.$tmp1_rcvr.b(c0619q2, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3 A[PHI: r3 r4 r5
  0x00c3: PHI (r3v9 androidx.compose.ui.p) = (r3v2 androidx.compose.ui.p), (r3v11 androidx.compose.ui.p) binds: [B:81:0x00d8, B:71:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r4v8 androidx.compose.material3.P2) = (r4v5 androidx.compose.material3.P2), (r4v9 androidx.compose.material3.P2) binds: [B:81:0x00d8, B:71:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r5v20 int) = (r5v7 int), (r5v21 int) binds: [B:81:0x00d8, B:71:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:86:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0127  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0154  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final void c(final U2 u3, androidx.compose.ui.p pVar, P2 p3, boolean z10, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        androidx.compose.ui.p pVar2;
        P2 p10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        androidx.compose.ui.p pVar3;
        final P2 p2E;
        int i15;
        boolean z12;
        final long jB;
        final long jB2;
        final long jA;
        final long jA2;
        boolean z13;
        boolean zE;
        Object objJ;
        ?? r3;
        final androidx.compose.ui.p pVar4;
        final boolean z14;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(593554206);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(u3) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i16 = i10 & 2;
        if (i16 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i10 & 4) == 0) {
                    p10 = p3;
                    int i17 = c0691n.f(p10) ? 256 : 128;
                    i11 |= i17;
                } else {
                    p10 = p3;
                }
                i11 |= i17;
            } else {
                p10 = p3;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i3 & 3072) == 0) {
                    z11 = z10;
                    if (c0691n.g(z11)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                if ((i10 & 16) != 0) {
                    if ((i3 & 24576) == 0) {
                        if (c0691n.f(this)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i11 |= i14;
                    }
                    if ((i11 & 9363) == 9362 || !c0691n.z()) {
                        c0691n.P();
                        if ((i3 & 1) != 0 || c0691n.y()) {
                            if (i16 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if ((i10 & 4) != 0) {
                                p2E = e(c0691n);
                                i11 &= -897;
                            } else {
                                p2E = p10;
                            }
                            i15 = i11;
                            if (i12 != 0) {
                                z12 = true;
                            }
                            c0691n.r();
                            jB = p2E.b(z12, false);
                            jB2 = p2E.b(z12, true);
                            androidx.compose.ui.p pVar5 = pVar3;
                            jA = p2E.a(z12, false);
                            jA2 = p2E.a(z12, true);
                            androidx.compose.ui.p pVarC = androidx.compose.foundation.layout.j0.c(pVar5.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                            c0691n.U(-1134216901);
                            if ((i15 & 14) == 4) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                            objJ = c0691n.J();
                            if (!zE || objJ == C0681i.f10754a) {
                                r3 = 0;
                                Function1 function1 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                        U2 u5 = u3;
                                        Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                                    }
                                };
                                c0691n.d0(function1);
                                objJ = function1;
                            } else {
                                r3 = 0;
                            }
                            c0691n.q(r3);
                            AbstractC0446i.b(pVarC, (Function1) objJ, c0691n, r3);
                            pVar4 = pVar5;
                            z14 = z12;
                        } else {
                            c0691n.N();
                            if ((i10 & 4) != 0) {
                                i11 &= -897;
                            }
                            pVar3 = pVar2;
                            p2E = p10;
                            i15 = i11;
                        }
                        z12 = z11;
                        c0691n.r();
                        jB = p2E.b(z12, false);
                        jB2 = p2E.b(z12, true);
                        androidx.compose.ui.p pVar6 = pVar3;
                        jA = p2E.a(z12, false);
                        jA2 = p2E.a(z12, true);
                        androidx.compose.ui.p pVarC2 = androidx.compose.foundation.layout.j0.c(pVar6.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                        c0691n.U(-1134216901);
                        if ((i15 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                        objJ = c0691n.J();
                        if (zE) {
                            r3 = 0;
                            Function1 function2 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                    U2 u5 = u3;
                                    Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                                }
                            };
                            c0691n.d0(function2);
                            objJ = function2;
                        } else {
                            r3 = 0;
                            Function1 function3 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                    U2 u5 = u3;
                                    Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                                }
                            };
                            c0691n.d0(function3);
                            objJ = function3;
                        }
                        c0691n.q(r3);
                        AbstractC0446i.b(pVarC2, (Function1) objJ, c0691n, r3);
                        pVar4 = pVar6;
                        z14 = z12;
                    } else {
                        c0691n.N();
                        pVar4 = pVar2;
                        p2E = p10;
                        z14 = z11;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                                this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 24576;
                if ((i11 & 9363) == 9362) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar7 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC3 = androidx.compose.foundation.layout.j0.c(pVar7.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134216901);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function4 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function4);
                        objJ = function4;
                    } else {
                        r3 = 0;
                        Function1 function5 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function5);
                        objJ = function5;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC3, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar7;
                    z14 = z12;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar8 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC4 = androidx.compose.foundation.layout.j0.c(pVar8.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134216901);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function6 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function6);
                        objJ = function6;
                    } else {
                        r3 = 0;
                        Function1 function7 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function7);
                        objJ = function7;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC4, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar8;
                    z14 = z12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                            this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            z11 = z10;
            if ((i10 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (c0691n.f(this)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i11 |= i14;
                }
                if ((i11 & 9363) == 9362) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar9 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC5 = androidx.compose.foundation.layout.j0.c(pVar9.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134216901);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function8 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function8);
                        objJ = function8;
                    } else {
                        r3 = 0;
                        Function1 function9 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function9);
                        objJ = function9;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC5, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar9;
                    z14 = z12;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar10 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC6 = androidx.compose.foundation.layout.j0.c(pVar10.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134216901);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function10 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function10);
                        objJ = function10;
                    } else {
                        r3 = 0;
                        Function1 function11 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function11);
                        objJ = function11;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC6, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar10;
                    z14 = z12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                            this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            if ((i11 & 9363) == 9362) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar11 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC7 = androidx.compose.foundation.layout.j0.c(pVar11.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134216901);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function12 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function12);
                    objJ = function12;
                } else {
                    r3 = 0;
                    Function1 function13 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function13);
                    objJ = function13;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC7, (Function1) objJ, c0691n, r3);
                pVar4 = pVar11;
                z14 = z12;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar12 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC8 = androidx.compose.foundation.layout.j0.c(pVar12.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134216901);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function14 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function14);
                    objJ = function14;
                } else {
                    r3 = 0;
                    Function1 function15 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function15);
                    objJ = function15;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC8, (Function1) objJ, c0691n, r3);
                pVar4 = pVar12;
                z14 = z12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                        this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                p10 = p3;
                if (c0691n.f(p10)) {
                }
                i11 |= i17;
            } else {
                p10 = p3;
            }
            i11 |= i17;
        } else {
            p10 = p3;
        }
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i3 & 3072) == 0) {
                z11 = z10;
                if (c0691n.g(z11)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            if ((i10 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (c0691n.f(this)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i11 |= i14;
                }
                if ((i11 & 9363) == 9362) {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar13 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC9 = androidx.compose.foundation.layout.j0.c(pVar13.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134216901);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function16 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function16);
                        objJ = function16;
                    } else {
                        r3 = 0;
                        Function1 function17 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function17);
                        objJ = function17;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC9, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar13;
                    z14 = z12;
                } else {
                    c0691n.P();
                    if ((i3 & 1) != 0) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if ((i10 & 4) != 0) {
                            p2E = e(c0691n);
                            i11 &= -897;
                        } else {
                            p2E = p10;
                        }
                        i15 = i11;
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                    }
                    c0691n.r();
                    jB = p2E.b(z12, false);
                    jB2 = p2E.b(z12, true);
                    androidx.compose.ui.p pVar14 = pVar3;
                    jA = p2E.a(z12, false);
                    jA2 = p2E.a(z12, true);
                    androidx.compose.ui.p pVarC10 = androidx.compose.foundation.layout.j0.c(pVar14.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                    c0691n.U(-1134216901);
                    if ((i15 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                    objJ = c0691n.J();
                    if (zE) {
                        r3 = 0;
                        Function1 function18 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function18);
                        objJ = function18;
                    } else {
                        r3 = 0;
                        Function1 function19 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                                U2 u5 = u3;
                                Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                            }
                        };
                        c0691n.d0(function19);
                        objJ = function19;
                    }
                    c0691n.q(r3);
                    AbstractC0446i.b(pVarC10, (Function1) objJ, c0691n, r3);
                    pVar4 = pVar14;
                    z14 = z12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                            this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            if ((i11 & 9363) == 9362) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar15 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC11 = androidx.compose.foundation.layout.j0.c(pVar15.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134216901);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function110 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function110);
                    objJ = function110;
                } else {
                    r3 = 0;
                    Function1 function111 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function111);
                    objJ = function111;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC11, (Function1) objJ, c0691n, r3);
                pVar4 = pVar15;
                z14 = z12;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar16 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC12 = androidx.compose.foundation.layout.j0.c(pVar16.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134216901);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function112 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function112);
                    objJ = function112;
                } else {
                    r3 = 0;
                    Function1 function113 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function113);
                    objJ = function113;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC12, (Function1) objJ, c0691n, r3);
                pVar4 = pVar16;
                z14 = z12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                        this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 3072;
        z11 = z10;
        if ((i10 & 16) != 0) {
            if ((i3 & 24576) == 0) {
                if (c0691n.f(this)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i11 |= i14;
            }
            if ((i11 & 9363) == 9362) {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar17 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC13 = androidx.compose.foundation.layout.j0.c(pVar17.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134216901);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function114 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function114);
                    objJ = function114;
                } else {
                    r3 = 0;
                    Function1 function115 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function115);
                    objJ = function115;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC13, (Function1) objJ, c0691n, r3);
                pVar4 = pVar17;
                z14 = z12;
            } else {
                c0691n.P();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        p2E = e(c0691n);
                        i11 &= -897;
                    } else {
                        p2E = p10;
                    }
                    i15 = i11;
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                }
                c0691n.r();
                jB = p2E.b(z12, false);
                jB2 = p2E.b(z12, true);
                androidx.compose.ui.p pVar18 = pVar3;
                jA = p2E.a(z12, false);
                jA2 = p2E.a(z12, true);
                androidx.compose.ui.p pVarC14 = androidx.compose.foundation.layout.j0.c(pVar18.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
                c0691n.U(-1134216901);
                if ((i15 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
                objJ = c0691n.J();
                if (zE) {
                    r3 = 0;
                    Function1 function116 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function116);
                    objJ = function116;
                } else {
                    r3 = 0;
                    Function1 function117 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                            U2 u5 = u3;
                            Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                        }
                    };
                    c0691n.d0(function117);
                    objJ = function117;
                }
                c0691n.q(r3);
                AbstractC0446i.b(pVarC14, (Function1) objJ, c0691n, r3);
                pVar4 = pVar18;
                z14 = z12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                        this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 24576;
        if ((i11 & 9363) == 9362) {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            }
            c0691n.r();
            jB = p2E.b(z12, false);
            jB2 = p2E.b(z12, true);
            androidx.compose.ui.p pVar19 = pVar3;
            jA = p2E.a(z12, false);
            jA2 = p2E.a(z12, true);
            androidx.compose.ui.p pVarC15 = androidx.compose.foundation.layout.j0.c(pVar19.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
            c0691n.U(-1134216901);
            if ((i15 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
            objJ = c0691n.J();
            if (zE) {
                r3 = 0;
                Function1 function118 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                        U2 u5 = u3;
                        Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function118);
                objJ = function118;
            } else {
                r3 = 0;
                Function1 function119 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                        U2 u5 = u3;
                        Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function119);
                objJ = function119;
            }
            c0691n.q(r3);
            AbstractC0446i.b(pVarC15, (Function1) objJ, c0691n, r3);
            pVar4 = pVar19;
            z14 = z12;
        } else {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    p2E = e(c0691n);
                    i11 &= -897;
                } else {
                    p2E = p10;
                }
                i15 = i11;
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
            }
            c0691n.r();
            jB = p2E.b(z12, false);
            jB2 = p2E.b(z12, true);
            androidx.compose.ui.p pVar110 = pVar3;
            jA = p2E.a(z12, false);
            jA2 = p2E.a(z12, true);
            androidx.compose.ui.p pVarC16 = androidx.compose.foundation.layout.j0.c(pVar110.f0(androidx.compose.foundation.layout.j0.f8717a), R2.f10002e);
            c0691n.U(-1134216901);
            if ((i15 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zE = c0691n.e(jB) | z13 | c0691n.e(jB2) | c0691n.e(jA) | c0691n.e(jA2);
            objJ = c0691n.J();
            if (zE) {
                r3 = 0;
                Function1 function1110 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                        U2 u5 = u3;
                        Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function1110);
                objJ = function1110;
            } else {
                r3 = 0;
                Function1 function1111 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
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
                        U2 u5 = u3;
                        Q2.d(eVar, u5.f10030f, CropImageView.DEFAULT_ASPECT_RATIO, u5.c(), jB, jB2, jA, jA2);
                    }
                };
                c0691n.d0(function1111);
                objJ = function1111;
            }
            c0691n.q(r3);
            AbstractC0446i.b(pVarC16, (Function1) objJ, c0691n, r3);
            pVar4 = pVar110;
            z14 = z12;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$4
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
                    this.$tmp1_rcvr.c(u3, pVar4, p2E, z14, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
