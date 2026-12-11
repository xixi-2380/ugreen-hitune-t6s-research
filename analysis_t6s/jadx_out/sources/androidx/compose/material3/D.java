package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f9836a = new D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9837b;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f9838d;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.W.f38669a;
        f9837b = p285y.W.f38673f;
        c = 56;
        f9838d = 640;
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf A[PHI: r1 r2 r3 r7 r9
  0x00cf: PHI (r1v6 androidx.compose.ui.p) = (r1v3 androidx.compose.ui.p), (r1v9 androidx.compose.ui.p) binds: [B:89:0x00f6, B:74:0x00cd] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r2v9 float) = (r2v5 float), (r2v10 float) binds: [B:89:0x00f6, B:74:0x00cd] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r3v20 int) = (r3v13 int), (r3v22 int) binds: [B:89:0x00f6, B:74:0x00cd] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r7v6 float) = (r7v3 float), (r7v2 float) binds: [B:89:0x00f6, B:74:0x00cd] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r9v16 androidx.compose.ui.graphics.W) = (r9v7 androidx.compose.ui.graphics.W), (r9v6 androidx.compose.ui.graphics.W) binds: [B:89:0x00f6, B:74:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x012e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0170  */
    /* JADX WARN: Type inference failed for: r4v14, types: [androidx.compose.material3.BottomSheetDefaults$DragHandle$2, kotlin.jvm.internal.Lambda] */
    public final void a(float f10, float f11, final int i3, final int i10, long j, InterfaceC0683j interfaceC0683j, androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w) {
        final androidx.compose.ui.p pVar2;
        int i11;
        float f12;
        int i12;
        final float f13;
        int i13;
        androidx.compose.ui.graphics.W w3;
        long j2;
        androidx.compose.ui.p pVar3;
        final float f14;
        long jB;
        final String strL;
        boolean zF;
        Object objJ;
        C0691n c0691n;
        final float f15;
        final float f16;
        final androidx.compose.ui.graphics.W w10;
        final long j3;
        C0699r0 c0699r0S;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1364277227);
        int i14 = i10 & 1;
        if (i14 != 0) {
            i11 = i3 | 6;
            pVar2 = pVar;
        } else if ((i3 & 6) == 0) {
            pVar2 = pVar;
            i11 = (c0691n2.f(pVar2) ? 4 : 2) | i3;
        } else {
            pVar2 = pVar;
            i11 = i3;
        }
        int i15 = i10 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                f12 = f10;
                i11 |= c0691n2.c(f12) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i3 & 384) == 0) {
                    f13 = f11;
                    if (c0691n2.c(f13)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i3 & 3072) == 0) {
                    if ((i10 & 8) == 0) {
                        w3 = w;
                        int i16 = c0691n2.f(w3) ? 2048 : 1024;
                        i11 |= i16;
                    } else {
                        w3 = w;
                    }
                    i11 |= i16;
                } else {
                    w3 = w;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        j2 = j;
                        int i17 = c0691n2.e(j2) ? 16384 : 8192;
                        i11 |= i17;
                    } else {
                        j2 = j;
                    }
                    i11 |= i17;
                } else {
                    j2 = j;
                }
                if ((i11 & 9363) == 9362 || !c0691n2.z()) {
                    c0691n2.P();
                    if ((i3 & 1) != 0 || c0691n2.y()) {
                        if (i14 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i15 != 0) {
                            f14 = p285y.W.f38672e;
                        } else {
                            f14 = f12;
                        }
                        if (i12 != 0) {
                            f13 = p285y.W.f38671d;
                        }
                        if ((i10 & 8) != 0) {
                            i11 &= -7169;
                            w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                        }
                        androidx.compose.ui.graphics.W w11 = w3;
                        c0691n2.r();
                        strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
                        androidx.compose.ui.p pVarP = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
                        c0691n2.U(-363350248);
                        zF = c0691n2.f(strL);
                        objJ = c0691n2.J();
                        if (zF || objJ == C0681i.f10754a) {
                            objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        int i18 = i11 >> 6;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP, false, (Function1) objJ), w11, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                                if ((i19 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                            }
                        }), c0691n, (i18 & 112) | 12582912 | (i18 & 896), 120);
                        f15 = f14;
                        f16 = f13;
                        w10 = w11;
                        j3 = jB;
                        pVar2 = pVar3;
                    } else {
                        c0691n2.N();
                        if ((i10 & 8) != 0) {
                            i11 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                        }
                        pVar3 = pVar2;
                        f14 = f12;
                    }
                    jB = j2;
                    androidx.compose.ui.graphics.W w12 = w3;
                    c0691n2.r();
                    strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
                    androidx.compose.ui.p pVarP2 = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
                    c0691n2.U(-363350248);
                    zF = c0691n2.f(strL);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    int i19 = i11 >> 6;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP2, false, (Function1) objJ), w12, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i110) {
                            if ((i110 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                        }
                    }), c0691n, (i19 & 112) | 12582912 | (i19 & 896), 120);
                    f15 = f14;
                    f16 = f13;
                    w10 = w12;
                    j3 = jB;
                    pVar2 = pVar3;
                } else {
                    c0691n2.N();
                    c0691n = c0691n2;
                    f15 = f12;
                    f16 = f13;
                    w10 = w3;
                    j3 = j2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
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
                            D d10 = this.$tmp1_rcvr;
                            androidx.compose.ui.p pVar4 = pVar2;
                            float f17 = f15;
                            float f18 = f16;
                            androidx.compose.ui.graphics.W w13 = w10;
                            d10.a(f17, f18, C0663c.V(i3 | 1), i10, j3, interfaceC0683j2, pVar4, w13);
                        }
                    };
                }
            }
            i11 |= 384;
            f13 = f11;
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    w3 = w;
                    if (c0691n2.f(w3)) {
                    }
                    i11 |= i16;
                } else {
                    w3 = w;
                }
                i11 |= i16;
            } else {
                w3 = w;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    j2 = j;
                    if (c0691n2.e(j2)) {
                    }
                    i11 |= i17;
                } else {
                    j2 = j;
                }
                i11 |= i17;
            } else {
                j2 = j;
            }
            if ((i11 & 9363) == 9362) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                } else {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                }
                androidx.compose.ui.graphics.W w13 = w3;
                c0691n2.r();
                strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
                androidx.compose.ui.p pVarP3 = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
                c0691n2.U(-363350248);
                zF = c0691n2.f(strL);
                objJ = c0691n2.J();
                if (zF) {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i110 = i11 >> 6;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP3, false, (Function1) objJ), w13, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i111) {
                        if ((i111 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                    }
                }), c0691n, (i110 & 112) | 12582912 | (i110 & 896), 120);
                f15 = f14;
                f16 = f13;
                w10 = w13;
                j3 = jB;
                pVar2 = pVar3;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                } else {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                }
                androidx.compose.ui.graphics.W w14 = w3;
                c0691n2.r();
                strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
                androidx.compose.ui.p pVarP4 = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
                c0691n2.U(-363350248);
                zF = c0691n2.f(strL);
                objJ = c0691n2.J();
                if (zF) {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i111 = i11 >> 6;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP4, false, (Function1) objJ), w14, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i112) {
                        if ((i112 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                    }
                }), c0691n, (i111 & 112) | 12582912 | (i111 & 896), 120);
                f15 = f14;
                f16 = f13;
                w10 = w14;
                j3 = jB;
                pVar2 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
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
                        D d10 = this.$tmp1_rcvr;
                        androidx.compose.ui.p pVar4 = pVar2;
                        float f17 = f15;
                        float f18 = f16;
                        androidx.compose.ui.graphics.W w15 = w10;
                        d10.a(f17, f18, C0663c.V(i3 | 1), i10, j3, interfaceC0683j2, pVar4, w15);
                    }
                };
            }
        }
        i11 |= 48;
        f12 = f10;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i3 & 384) == 0) {
                f13 = f11;
                if (c0691n2.c(f13)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    w3 = w;
                    if (c0691n2.f(w3)) {
                    }
                    i11 |= i16;
                } else {
                    w3 = w;
                }
                i11 |= i16;
            } else {
                w3 = w;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    j2 = j;
                    if (c0691n2.e(j2)) {
                    }
                    i11 |= i17;
                } else {
                    j2 = j;
                }
                i11 |= i17;
            } else {
                j2 = j;
            }
            if ((i11 & 9363) == 9362) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                } else {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                }
                androidx.compose.ui.graphics.W w15 = w3;
                c0691n2.r();
                strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
                androidx.compose.ui.p pVarP5 = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
                c0691n2.U(-363350248);
                zF = c0691n2.f(strL);
                objJ = c0691n2.J();
                if (zF) {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i112 = i11 >> 6;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP5, false, (Function1) objJ), w15, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i113) {
                        if ((i113 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                    }
                }), c0691n, (i112 & 112) | 12582912 | (i112 & 896), 120);
                f15 = f14;
                f16 = f13;
                w10 = w15;
                j3 = jB;
                pVar2 = pVar3;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                } else {
                    if (i14 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i15 != 0) {
                        f14 = p285y.W.f38672e;
                    } else {
                        f14 = f12;
                    }
                    if (i12 != 0) {
                        f13 = p285y.W.f38671d;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                    } else {
                        jB = j2;
                    }
                }
                androidx.compose.ui.graphics.W w16 = w3;
                c0691n2.r();
                strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
                androidx.compose.ui.p pVarP6 = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
                c0691n2.U(-363350248);
                zF = c0691n2.f(strL);
                objJ = c0691n2.J();
                if (zF) {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i113 = i11 >> 6;
                c0691n = c0691n2;
                AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP6, false, (Function1) objJ), w16, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i114) {
                        if ((i114 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                    }
                }), c0691n, (i113 & 112) | 12582912 | (i113 & 896), 120);
                f15 = f14;
                f16 = f13;
                w10 = w16;
                j3 = jB;
                pVar2 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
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
                        D d10 = this.$tmp1_rcvr;
                        androidx.compose.ui.p pVar4 = pVar2;
                        float f17 = f15;
                        float f18 = f16;
                        androidx.compose.ui.graphics.W w17 = w10;
                        d10.a(f17, f18, C0663c.V(i3 | 1), i10, j3, interfaceC0683j2, pVar4, w17);
                    }
                };
            }
        }
        i11 |= 384;
        f13 = f11;
        if ((i3 & 3072) == 0) {
            if ((i10 & 8) == 0) {
                w3 = w;
                if (c0691n2.f(w3)) {
                }
                i11 |= i16;
            } else {
                w3 = w;
            }
            i11 |= i16;
        } else {
            w3 = w;
        }
        if ((i3 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                j2 = j;
                if (c0691n2.e(j2)) {
                }
                i11 |= i17;
            } else {
                j2 = j;
            }
            i11 |= i17;
        } else {
            j2 = j;
        }
        if ((i11 & 9363) == 9362) {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i15 != 0) {
                    f14 = p285y.W.f38672e;
                } else {
                    f14 = f12;
                }
                if (i12 != 0) {
                    f13 = p285y.W.f38671d;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                } else {
                    jB = j2;
                }
            } else {
                if (i14 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i15 != 0) {
                    f14 = p285y.W.f38672e;
                } else {
                    f14 = f12;
                }
                if (i12 != 0) {
                    f13 = p285y.W.f38671d;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                } else {
                    jB = j2;
                }
            }
            androidx.compose.ui.graphics.W w17 = w3;
            c0691n2.r();
            strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
            androidx.compose.ui.p pVarP7 = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
            c0691n2.U(-363350248);
            zF = c0691n2.f(strL);
            objJ = c0691n2.J();
            if (zF) {
                objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            int i114 = i11 >> 6;
            c0691n = c0691n2;
            AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP7, false, (Function1) objJ), w17, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i115) {
                    if ((i115 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                }
            }), c0691n, (i114 & 112) | 12582912 | (i114 & 896), 120);
            f15 = f14;
            f16 = f13;
            w10 = w17;
            j3 = jB;
            pVar2 = pVar3;
        } else {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i15 != 0) {
                    f14 = p285y.W.f38672e;
                } else {
                    f14 = f12;
                }
                if (i12 != 0) {
                    f13 = p285y.W.f38671d;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                } else {
                    jB = j2;
                }
            } else {
                if (i14 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i15 != 0) {
                    f14 = p285y.W.f38672e;
                } else {
                    f14 = f12;
                }
                if (i12 != 0) {
                    f13 = p285y.W.f38671d;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    w3 = ((H2) c0691n2.k(J2.f9912a)).f9896e;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    jB = C0737u.b(0.4f, AbstractC0572h0.d(p285y.W.c, c0691n2));
                } else {
                    jB = j2;
                }
            }
            androidx.compose.ui.graphics.W w18 = w3;
            c0691n2.r();
            strL = AbstractC0581j.L(c0691n2, R.string.m3c_bottom_sheet_drag_handle_description);
            androidx.compose.ui.p pVarP8 = AbstractC0451b.p(pVar3, CropImageView.DEFAULT_ASPECT_RATIO, L2.f9933a, 1);
            c0691n2.U(-363350248);
            zF = c0691n2.f(strL);
            objJ = c0691n2.J();
            if (zF) {
                objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new Function1() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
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
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            int i115 = i11 >> 6;
            c0691n = c0691n2;
            AbstractC0550c3.a(androidx.compose.ui.semantics.n.b(pVarP8, false, (Function1) objJ), w18, jB, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1039573072, new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i116) {
                    if ((i116 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    AbstractC0463n.a(androidx.compose.foundation.layout.j0.m(androidx.compose.ui.m.f11532a, f14, f13), interfaceC0683j2, 0);
                }
            }), c0691n, (i115 & 112) | 12582912 | (i115 & 896), 120);
            f15 = f14;
            f16 = f13;
            w10 = w18;
            j3 = jB;
            pVar2 = pVar3;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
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
                    D d10 = this.$tmp1_rcvr;
                    androidx.compose.ui.p pVar4 = pVar2;
                    float f17 = f15;
                    float f18 = f16;
                    androidx.compose.ui.graphics.W w19 = w10;
                    d10.a(f17, f18, C0663c.V(i3 | 1), i10, j3, interfaceC0683j2, pVar4, w19);
                }
            };
        }
    }
}
