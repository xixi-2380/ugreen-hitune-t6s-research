package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SnackbarKt$Snackbar$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $action;
    final /* synthetic */ long $actionContentColor;
    final /* synthetic */ boolean $actionOnNewLine;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2 $dismissAction;
    final /* synthetic */ long $dismissActionContentColor;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarKt$Snackbar$2(androidx.compose.ui.p pVar, Function2 function2, Function2 function3, boolean z10, androidx.compose.ui.graphics.W w, long j, long j2, long j3, long j9, Function2 function4, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$action = function2;
        this.$dismissAction = function3;
        this.$actionOnNewLine = z10;
        this.$shape = w;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$actionContentColor = j3;
        this.$dismissActionContentColor = j9;
        this.$content = function4;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0156  */
    /* JADX WARN: Code duplicated, block: B:110:0x016c  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:137:0x01af  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:155:0x020f  */
    /* JADX WARN: Code duplicated, block: B:160:0x027c  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.material3.SnackbarKt$Snackbar$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        int i11;
        long j;
        Function2 function2;
        final Function2 function3;
        androidx.compose.ui.p pVar2;
        final long j2;
        Function2 function4;
        final Function2 function5;
        final boolean z10;
        int i12;
        int i13;
        C0691n c0691n;
        androidx.compose.ui.graphics.W w;
        long j3;
        long j9;
        long j10;
        Function2 function6;
        androidx.compose.ui.p pVar3;
        long j11;
        boolean z11;
        C0699r0 c0699r0S;
        androidx.compose.ui.p pVar4 = this.$modifier;
        Function2 function7 = this.$action;
        Function2 function8 = this.$dismissAction;
        boolean z12 = this.$actionOnNewLine;
        androidx.compose.ui.graphics.W wA = this.$shape;
        long jD = this.$containerColor;
        long jD2 = this.$contentColor;
        long jD3 = this.$actionContentColor;
        long j12 = this.$dismissActionContentColor;
        Function2 function9 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        float f10 = Y2.f10071a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1235788955);
        int i15 = i14 & 1;
        if (i15 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(pVar4) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i16 = i14 & 2;
        if (i16 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function7) ? 32 : 16;
        }
        int i17 = i14 & 4;
        if (i17 != 0) {
            i10 |= 384;
            pVar = pVar4;
        } else {
            pVar = pVar4;
            if ((iV & 384) == 0) {
                i10 |= c0691n2.h(function8) ? 256 : 128;
            }
        }
        int i18 = i14 & 8;
        if (i18 != 0) {
            i10 |= 3072;
            i11 = i18;
        } else {
            i11 = i18;
            if ((iV & 3072) == 0) {
                i10 |= c0691n2.g(z12) ? 2048 : 1024;
            }
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i14 & 16) == 0 && c0691n2.f(wA)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i14 & 32) == 0 && c0691n2.e(jD)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & iV) == 0) {
            i10 |= ((i14 & 64) == 0 && c0691n2.e(jD2)) ? 1048576 : 524288;
        }
        if ((12582912 & iV) == 0) {
            i10 |= ((i14 & 128) == 0 && c0691n2.e(jD3)) ? 8388608 : 4194304;
        }
        if ((100663296 & iV) == 0) {
            if ((i14 & 256) == 0) {
                j = j12;
                int i19 = c0691n2.e(j) ? 67108864 : 33554432;
                i10 |= i19;
            } else {
                j = j12;
            }
            i10 |= i19;
        } else {
            j = j12;
        }
        long jD4 = j;
        if ((i14 & 512) == 0) {
            if ((iV & 805306368) == 0) {
                function2 = function9;
                i10 |= c0691n2.h(function2) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            }
            function3 = function2;
            if ((306783379 & i10) == 306783378 || !c0691n2.z()) {
                c0691n2.P();
                if ((iV & 1) != 0 || c0691n2.y()) {
                    if (i15 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i17 != 0) {
                        function8 = null;
                    }
                    if (i11 != 0) {
                        z12 = false;
                    }
                    if ((i14 & 16) != 0) {
                        c0691n2.U(-551629101);
                        wA = J2.a(p285y.Y.f38689e, c0691n2);
                        c0691n2.q(false);
                        i10 &= -57345;
                    }
                    if ((i14 & 32) != 0) {
                        c0691n2.U(987938253);
                        jD = AbstractC0572h0.d(p285y.Y.c, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    }
                    if ((i14 & 64) != 0) {
                        c0691n2.U(1021310823);
                        jD2 = AbstractC0572h0.d(p285y.Y.f38691g, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i14 & 128) != 0) {
                        c0691n2.U(-1313141593);
                        jD3 = AbstractC0572h0.d(p285y.Y.f38686a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if ((i14 & 256) != 0) {
                        c0691n2.U(-528602817);
                        jD4 = AbstractC0572h0.d(p285y.Y.f38690f, c0691n2);
                        c0691n2.q(false);
                        i10 &= -234881025;
                    }
                    j2 = jD4;
                    function4 = function7;
                    function5 = function8;
                    z10 = z12;
                } else {
                    c0691n2.N();
                    if ((i14 & 16) != 0) {
                        i10 &= -57345;
                    }
                    if ((i14 & 32) != 0) {
                        i10 &= -458753;
                    }
                    if ((i14 & 64) != 0) {
                        i10 &= -3670017;
                    }
                    if ((i14 & 128) != 0) {
                        i10 &= -29360129;
                    }
                    if ((i14 & 256) != 0) {
                        i10 &= -234881025;
                    }
                    pVar2 = pVar;
                    function4 = function7;
                    z10 = z12;
                    j2 = jD4;
                    function5 = function8;
                }
                final long j13 = jD3;
                c0691n2.r();
                final Function2 function10 = function4;
                i12 = iV;
                i13 = i14;
                jD3 = j13;
                long j14 = j2;
                z12 = z10;
                int i20 = (i10 & 14) | 12779520;
                int i21 = i10 >> 9;
                c0691n = c0691n2;
                androidx.compose.ui.p pVar5 = pVar2;
                w = wA;
                j3 = jD;
                j9 = jD2;
                AbstractC0550c3.a(pVar5, w, j3, j9, CropImageView.DEFAULT_ASPECT_RATIO, p285y.Y.f38688d, null, androidx.compose.runtime.internal.b.b(c0691n2, -1829663446, new Function2() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.material3.SnackbarKt$Snackbar$1$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                        if ((i22 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.runtime.R0 r3 = Q3.f9996a;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        androidx.compose.ui.text.B bA = Q3.a((O3) c0691n4.k(r3), p285y.Y.f38692h);
                        final androidx.compose.ui.text.B bA2 = Q3.a((O3) c0691n4.k(r3), p285y.Y.f38687b);
                        C0698q0 c0698q0B = z3.f10598a.b(bA);
                        final Function2 function11 = function10;
                        final Function2 function12 = function3;
                        final Function2 function13 = function5;
                        final long j15 = j13;
                        final long j16 = j2;
                        final boolean z13 = z10;
                        C0663c.a(c0698q0B, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 835891690, new Function2() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i23) {
                                if ((i23 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                if (function11 == null) {
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(-2104362406);
                                    Y2.c(function12, null, function13, bA2, j15, j16, c0691n6, 48);
                                    c0691n6.q(false);
                                    return;
                                }
                                if (z13) {
                                    C0691n c0691n7 = (C0691n) interfaceC0683j3;
                                    c0691n7.U(-2104362092);
                                    Y2.b(function12, function11, function13, bA2, j15, j16, c0691n7, 0);
                                    c0691n7.q(false);
                                    return;
                                }
                                C0691n c0691n8 = (C0691n) interfaceC0683j3;
                                c0691n8.U(-2104361812);
                                Y2.c(function12, function11, function13, bA2, j15, j16, c0691n8, 0);
                                c0691n8.q(false);
                            }
                        }), interfaceC0683j2, 56);
                    }
                }), c0691n, i20 | (i21 & 112) | (i21 & 896) | (i21 & 7168), 80);
                j10 = j14;
                function6 = function10;
                pVar3 = pVar5;
            } else {
                c0691n2.N();
                c0691n = c0691n2;
                w = wA;
                i12 = iV;
                j10 = jD4;
                pVar3 = pVar;
                function6 = function7;
                function5 = function8;
                j3 = jD;
                j9 = jD2;
                i13 = i14;
            }
            j11 = jD3;
            z11 = z12;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new SnackbarKt$Snackbar$2(pVar3, function6, function5, z11, w, j3, j9, j11, j10, function3, i12, i13);
            }
        }
        i10 |= 805306368;
        function2 = function9;
        function3 = function2;
        if ((306783379 & i10) == 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i17 != 0) {
                    function8 = null;
                }
                if (i11 != 0) {
                    z12 = false;
                }
                if ((i14 & 16) != 0) {
                    c0691n2.U(-551629101);
                    wA = J2.a(p285y.Y.f38689e, c0691n2);
                    c0691n2.q(false);
                    i10 &= -57345;
                }
                if ((i14 & 32) != 0) {
                    c0691n2.U(987938253);
                    jD = AbstractC0572h0.d(p285y.Y.c, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1021310823);
                    jD2 = AbstractC0572h0.d(p285y.Y.f38691g, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i14 & 128) != 0) {
                    c0691n2.U(-1313141593);
                    jD3 = AbstractC0572h0.d(p285y.Y.f38686a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if ((i14 & 256) != 0) {
                    c0691n2.U(-528602817);
                    jD4 = AbstractC0572h0.d(p285y.Y.f38690f, c0691n2);
                    c0691n2.q(false);
                    i10 &= -234881025;
                }
                j2 = jD4;
                function4 = function7;
                function5 = function8;
                z10 = z12;
            } else {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i17 != 0) {
                    function8 = null;
                }
                if (i11 != 0) {
                    z12 = false;
                }
                if ((i14 & 16) != 0) {
                    c0691n2.U(-551629101);
                    wA = J2.a(p285y.Y.f38689e, c0691n2);
                    c0691n2.q(false);
                    i10 &= -57345;
                }
                if ((i14 & 32) != 0) {
                    c0691n2.U(987938253);
                    jD = AbstractC0572h0.d(p285y.Y.c, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1021310823);
                    jD2 = AbstractC0572h0.d(p285y.Y.f38691g, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i14 & 128) != 0) {
                    c0691n2.U(-1313141593);
                    jD3 = AbstractC0572h0.d(p285y.Y.f38686a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if ((i14 & 256) != 0) {
                    c0691n2.U(-528602817);
                    jD4 = AbstractC0572h0.d(p285y.Y.f38690f, c0691n2);
                    c0691n2.q(false);
                    i10 &= -234881025;
                }
                j2 = jD4;
                function4 = function7;
                function5 = function8;
                z10 = z12;
            }
            final long j15 = jD3;
            c0691n2.r();
            final Function2 function11 = function4;
            i12 = iV;
            i13 = i14;
            jD3 = j15;
            long j16 = j2;
            z12 = z10;
            int i22 = (i10 & 14) | 12779520;
            int i23 = i10 >> 9;
            c0691n = c0691n2;
            androidx.compose.ui.p pVar6 = pVar2;
            w = wA;
            j3 = jD;
            j9 = jD2;
            AbstractC0550c3.a(pVar6, w, j3, j9, CropImageView.DEFAULT_ASPECT_RATIO, p285y.Y.f38688d, null, androidx.compose.runtime.internal.b.b(c0691n2, -1829663446, new Function2() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.material3.SnackbarKt$Snackbar$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i24) {
                    if ((i24 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.runtime.R0 r3 = Q3.f9996a;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    androidx.compose.ui.text.B bA = Q3.a((O3) c0691n4.k(r3), p285y.Y.f38692h);
                    final androidx.compose.ui.text.B bA2 = Q3.a((O3) c0691n4.k(r3), p285y.Y.f38687b);
                    C0698q0 c0698q0B = z3.f10598a.b(bA);
                    final Function2 function12 = function11;
                    final Function2 function13 = function3;
                    final Function2 function14 = function5;
                    final long j17 = j15;
                    final long j18 = j2;
                    final boolean z13 = z10;
                    C0663c.a(c0698q0B, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 835891690, new Function2() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i25) {
                            if ((i25 & 3) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            if (function12 == null) {
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(-2104362406);
                                Y2.c(function13, null, function14, bA2, j17, j18, c0691n6, 48);
                                c0691n6.q(false);
                                return;
                            }
                            if (z13) {
                                C0691n c0691n7 = (C0691n) interfaceC0683j3;
                                c0691n7.U(-2104362092);
                                Y2.b(function13, function12, function14, bA2, j17, j18, c0691n7, 0);
                                c0691n7.q(false);
                                return;
                            }
                            C0691n c0691n8 = (C0691n) interfaceC0683j3;
                            c0691n8.U(-2104361812);
                            Y2.c(function13, function12, function14, bA2, j17, j18, c0691n8, 0);
                            c0691n8.q(false);
                        }
                    }), interfaceC0683j2, 56);
                }
            }), c0691n, i22 | (i23 & 112) | (i23 & 896) | (i23 & 7168), 80);
            j10 = j16;
            function6 = function11;
            pVar3 = pVar6;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i17 != 0) {
                    function8 = null;
                }
                if (i11 != 0) {
                    z12 = false;
                }
                if ((i14 & 16) != 0) {
                    c0691n2.U(-551629101);
                    wA = J2.a(p285y.Y.f38689e, c0691n2);
                    c0691n2.q(false);
                    i10 &= -57345;
                }
                if ((i14 & 32) != 0) {
                    c0691n2.U(987938253);
                    jD = AbstractC0572h0.d(p285y.Y.c, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1021310823);
                    jD2 = AbstractC0572h0.d(p285y.Y.f38691g, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i14 & 128) != 0) {
                    c0691n2.U(-1313141593);
                    jD3 = AbstractC0572h0.d(p285y.Y.f38686a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if ((i14 & 256) != 0) {
                    c0691n2.U(-528602817);
                    jD4 = AbstractC0572h0.d(p285y.Y.f38690f, c0691n2);
                    c0691n2.q(false);
                    i10 &= -234881025;
                }
                j2 = jD4;
                function4 = function7;
                function5 = function8;
                z10 = z12;
            } else {
                if (i15 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i17 != 0) {
                    function8 = null;
                }
                if (i11 != 0) {
                    z12 = false;
                }
                if ((i14 & 16) != 0) {
                    c0691n2.U(-551629101);
                    wA = J2.a(p285y.Y.f38689e, c0691n2);
                    c0691n2.q(false);
                    i10 &= -57345;
                }
                if ((i14 & 32) != 0) {
                    c0691n2.U(987938253);
                    jD = AbstractC0572h0.d(p285y.Y.c, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                }
                if ((i14 & 64) != 0) {
                    c0691n2.U(1021310823);
                    jD2 = AbstractC0572h0.d(p285y.Y.f38691g, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i14 & 128) != 0) {
                    c0691n2.U(-1313141593);
                    jD3 = AbstractC0572h0.d(p285y.Y.f38686a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if ((i14 & 256) != 0) {
                    c0691n2.U(-528602817);
                    jD4 = AbstractC0572h0.d(p285y.Y.f38690f, c0691n2);
                    c0691n2.q(false);
                    i10 &= -234881025;
                }
                j2 = jD4;
                function4 = function7;
                function5 = function8;
                z10 = z12;
            }
            final long j17 = jD3;
            c0691n2.r();
            final Function2 function12 = function4;
            i12 = iV;
            i13 = i14;
            jD3 = j17;
            long j18 = j2;
            z12 = z10;
            int i24 = (i10 & 14) | 12779520;
            int i25 = i10 >> 9;
            c0691n = c0691n2;
            androidx.compose.ui.p pVar7 = pVar2;
            w = wA;
            j3 = jD;
            j9 = jD2;
            AbstractC0550c3.a(pVar7, w, j3, j9, CropImageView.DEFAULT_ASPECT_RATIO, p285y.Y.f38688d, null, androidx.compose.runtime.internal.b.b(c0691n2, -1829663446, new Function2() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.material3.SnackbarKt$Snackbar$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                    if ((i26 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.runtime.R0 r3 = Q3.f9996a;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    androidx.compose.ui.text.B bA = Q3.a((O3) c0691n4.k(r3), p285y.Y.f38692h);
                    final androidx.compose.ui.text.B bA2 = Q3.a((O3) c0691n4.k(r3), p285y.Y.f38687b);
                    C0698q0 c0698q0B = z3.f10598a.b(bA);
                    final Function2 function13 = function12;
                    final Function2 function14 = function3;
                    final Function2 function15 = function5;
                    final long j19 = j17;
                    final long j110 = j2;
                    final boolean z13 = z10;
                    C0663c.a(c0698q0B, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 835891690, new Function2() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            if (function13 == null) {
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(-2104362406);
                                Y2.c(function14, null, function15, bA2, j19, j110, c0691n6, 48);
                                c0691n6.q(false);
                                return;
                            }
                            if (z13) {
                                C0691n c0691n7 = (C0691n) interfaceC0683j3;
                                c0691n7.U(-2104362092);
                                Y2.b(function14, function13, function15, bA2, j19, j110, c0691n7, 0);
                                c0691n7.q(false);
                                return;
                            }
                            C0691n c0691n8 = (C0691n) interfaceC0683j3;
                            c0691n8.U(-2104361812);
                            Y2.c(function14, function13, function15, bA2, j19, j110, c0691n8, 0);
                            c0691n8.q(false);
                        }
                    }), interfaceC0683j2, 56);
                }
            }), c0691n, i24 | (i25 & 112) | (i25 & 896) | (i25 & 7168), 80);
            j10 = j18;
            function6 = function12;
            pVar3 = pVar7;
        }
        j11 = jD3;
        z11 = z12;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SnackbarKt$Snackbar$2(pVar3, function6, function5, z11, w, j3, j9, j11, j10, function3, i12, i13);
        }
    }
}
