package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BottomSheetScaffoldKt$BottomSheetScaffold$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ G $scaffoldState;
    final /* synthetic */ long $sheetContainerColor;
    final /* synthetic */ p051dc.o $sheetContent;
    final /* synthetic */ long $sheetContentColor;
    final /* synthetic */ Function2 $sheetDragHandle;
    final /* synthetic */ float $sheetMaxWidth;
    final /* synthetic */ float $sheetPeekHeight;
    final /* synthetic */ float $sheetShadowElevation;
    final /* synthetic */ androidx.compose.ui.graphics.W $sheetShape;
    final /* synthetic */ boolean $sheetSwipeEnabled;
    final /* synthetic */ float $sheetTonalElevation;
    final /* synthetic */ p051dc.o $snackbarHost;
    final /* synthetic */ Function2 $topBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$BottomSheetScaffold$4(p051dc.o oVar, androidx.compose.ui.p pVar, G g3, float f10, float f11, androidx.compose.ui.graphics.W w, long j, long j2, float f12, float f13, Function2 function2, boolean z10, Function2 function3, p051dc.o oVar2, long j3, long j9, p051dc.o oVar3, int i3, int i10, int i11) {
        super(2);
        this.$sheetContent = oVar;
        this.$modifier = pVar;
        this.$scaffoldState = g3;
        this.$sheetPeekHeight = f10;
        this.$sheetMaxWidth = f11;
        this.$sheetShape = w;
        this.$sheetContainerColor = j;
        this.$sheetContentColor = j2;
        this.$sheetTonalElevation = f12;
        this.$sheetShadowElevation = f13;
        this.$sheetDragHandle = function2;
        this.$sheetSwipeEnabled = z10;
        this.$topBar = function3;
        this.$snackbarHost = oVar2;
        this.$containerColor = j3;
        this.$contentColor = j9;
        this.$content = oVar3;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:131:0x01de  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:143:0x0205  */
    /* JADX WARN: Code duplicated, block: B:145:0x020d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0210  */
    /* JADX WARN: Code duplicated, block: B:148:0x0215  */
    /* JADX WARN: Code duplicated, block: B:151:0x0220  */
    /* JADX WARN: Code duplicated, block: B:153:0x0228  */
    /* JADX WARN: Code duplicated, block: B:156:0x022f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0234  */
    /* JADX WARN: Code duplicated, block: B:161:0x023c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0243  */
    /* JADX WARN: Code duplicated, block: B:164:0x024b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0251  */
    /* JADX WARN: Code duplicated, block: B:170:0x0260  */
    /* JADX WARN: Code duplicated, block: B:176:0x0295  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:201:0x02fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:205:0x0306  */
    /* JADX WARN: Code duplicated, block: B:207:0x032b  */
    /* JADX WARN: Code duplicated, block: B:210:0x034e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x0350  */
    /* JADX WARN: Code duplicated, block: B:213:0x0365  */
    /* JADX WARN: Code duplicated, block: B:215:0x036f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0372  */
    /* JADX WARN: Code duplicated, block: B:218:0x0376  */
    /* JADX WARN: Code duplicated, block: B:219:0x0379  */
    /* JADX WARN: Code duplicated, block: B:222:0x037f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0396  */
    /* JADX WARN: Code duplicated, block: B:226:0x039e  */
    /* JADX WARN: Code duplicated, block: B:227:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:230:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:232:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:234:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:236:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:237:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:239:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:241:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:243:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:246:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:247:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:250:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:251:0x041c  */
    /* JADX WARN: Code duplicated, block: B:254:0x048a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0490  */
    /* JADX WARN: Code duplicated, block: B:262:0x049d  */
    /* JADX WARN: Code duplicated, block: B:264:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:268:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v67, types: [androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v16, types: [androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        Function2 function2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        p051dc.o oVar;
        p051dc.o oVar2;
        long j;
        long j2;
        int i20;
        long j3;
        p051dc.o oVar3;
        p051dc.o oVar4;
        int i21;
        androidx.compose.runtime.T t3;
        G g3;
        float f10;
        float f11;
        androidx.compose.ui.graphics.W wA;
        Function2 function3;
        Function2 function4;
        long j9;
        long j10;
        int i22;
        final G g10;
        final float f12;
        final float f13;
        final Function2 function5;
        final float f14;
        final long j11;
        final long j12;
        final boolean z10;
        final androidx.compose.ui.graphics.W w;
        final float f15;
        Function2 function6;
        androidx.compose.ui.p pVar;
        int i23;
        long j13;
        M2 m2A;
        Object objI;
        X2 x8;
        boolean zF;
        Object objJ;
        int i24;
        Object objJ2;
        C0691n c0691n;
        G g11;
        boolean z11;
        float f16;
        float f17;
        int i25;
        int i26;
        int i27;
        androidx.compose.ui.p pVar2;
        long j14;
        long j15;
        p051dc.o oVar5;
        C0699r0 c0699r0S;
        final p051dc.o oVar6 = this.$sheetContent;
        androidx.compose.ui.p pVar3 = this.$modifier;
        G g12 = this.$scaffoldState;
        float f18 = this.$sheetPeekHeight;
        float f19 = this.$sheetMaxWidth;
        androidx.compose.ui.graphics.W w3 = this.$sheetShape;
        long jD = this.$sheetContainerColor;
        long jB = this.$sheetContentColor;
        float f20 = this.$sheetTonalElevation;
        float f21 = this.$sheetShadowElevation;
        Function2 function7 = this.$sheetDragHandle;
        boolean z12 = this.$sheetSwipeEnabled;
        Function2 function8 = this.$topBar;
        p051dc.o oVar7 = this.$snackbarHost;
        boolean z13 = z12;
        long j16 = this.$containerColor;
        long j17 = this.$contentColor;
        p051dc.o oVar8 = this.$content;
        boolean z14 = true;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i28 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1523924135);
        if ((i28 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(oVar6) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i29 = i28 & 2;
        if (i29 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar3) ? 32 : 16;
        }
        androidx.compose.ui.p pVar4 = pVar3;
        if ((iV & 384) == 0) {
            i10 |= ((i28 & 4) == 0 && c0691n2.f(g12)) ? 256 : 128;
        }
        int i30 = i28 & 8;
        if (i30 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.c(f18) ? 2048 : 1024;
        }
        int i31 = i28 & 16;
        int i32 = 8192;
        if (i31 != 0) {
            i10 |= 24576;
            i11 = i31;
        } else {
            i11 = i31;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.c(f19) ? 16384 : 8192;
            }
        }
        if ((iV & 196608) == 0) {
            i10 |= ((i28 & 32) == 0 && c0691n2.f(w3)) ? 131072 : 65536;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i28 & 64) == 0 && c0691n2.e(jD)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i28 & 128) == 0 && c0691n2.e(jB)) ? 8388608 : 4194304;
        }
        int i33 = i28 & 256;
        int i34 = 100663296;
        if (i33 != 0) {
            i10 |= i34;
        } else if ((iV & 100663296) == 0) {
            i34 = c0691n2.c(f20) ? 67108864 : 33554432;
            i10 |= i34;
        }
        int i35 = i28 & 512;
        int i36 = 805306368;
        if (i35 != 0) {
            i10 |= i36;
        } else if ((iV & 805306368) == 0) {
            i36 = c0691n2.c(f21) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i36;
        }
        int i37 = i28 & 1024;
        if (i37 != 0) {
            i12 = iV2 | 6;
            function2 = function7;
        } else if ((iV2 & 6) == 0) {
            function2 = function7;
            i12 = iV2 | (c0691n2.h(function2) ? 4 : 2);
        } else {
            function2 = function7;
            i12 = iV2;
        }
        Function2 function9 = function2;
        int i38 = i28 & 2048;
        if (i38 == 0) {
            if ((iV2 & 48) == 0) {
                i12 |= c0691n2.g(z13) ? 32 : 16;
                z13 = z13;
            }
            i13 = i12;
            i14 = i28 & 4096;
            if (i14 != 0) {
                i15 = i14;
                i17 = i13 | 384;
                i16 = iV2;
            } else {
                i15 = i14;
                i16 = iV2;
                if ((i16 & 384) == 0) {
                    int i39 = c0691n2.h(function8) ? 256 : 128;
                    function8 = function8;
                    i17 = i13 | i39;
                } else {
                    i17 = i13;
                }
            }
            i18 = i28 & 8192;
            if (i18 != 0) {
                i19 = i17;
                if ((i16 & 3072) == 0) {
                    oVar = oVar7;
                    i19 |= c0691n2.h(oVar) ? 2048 : 1024;
                }
                oVar2 = oVar;
                if ((i16 & 24576) == 0) {
                    if ((i28 & 16384) == 0) {
                        j = j16;
                        if (c0691n2.e(j)) {
                            i32 = 16384;
                        }
                    } else {
                        j = j16;
                    }
                    i19 |= i32;
                } else {
                    j = j16;
                }
                if ((i16 & 196608) == 0) {
                    j2 = j17;
                    i19 |= ((i28 & 32768) == 0 || !c0691n2.e(j2)) ? 65536 : 131072;
                } else {
                    j2 = j17;
                }
                if ((i28 & DataUtil.SIZE_64K) != 0) {
                    i19 |= 1572864;
                    j3 = j2;
                    oVar3 = oVar8;
                } else {
                    i20 = i16 & 1572864;
                    j3 = j2;
                    oVar3 = oVar8;
                    if (i20 == 0) {
                        i19 |= c0691n2.h(oVar3) ? 1048576 : 524288;
                    }
                }
                oVar4 = oVar3;
                if ((306783379 & i10) != 306783378 && (i19 & 599187) == 599186 && c0691n2.z()) {
                    c0691n2.N();
                    i25 = i16;
                    c0691n = c0691n2;
                    f12 = f20;
                    i27 = iV;
                    z11 = z13;
                    oVar5 = oVar2;
                    j15 = j3;
                    function5 = function9;
                    pVar2 = pVar4;
                    j14 = j;
                    i26 = i28;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    f16 = f19;
                    w = w3;
                    g11 = g12;
                    f17 = f18;
                } else {
                    c0691n2.P();
                    i21 = iV & 1;
                    t3 = C0681i.f10754a;
                    if (i21 != 0 || c0691n2.y()) {
                        if (i29 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if ((i28 & 4) != 0) {
                            c0691n2.U(-1474606134);
                            c0691n2.U(678511581);
                            m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Boolean invoke(SheetValue sheetValue) {
                                    return Boolean.TRUE;
                                }
                            }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                            objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                            if (objI == t3) {
                                objI = new X2();
                                c0691n2.d0(objI);
                            }
                            x8 = (X2) objI;
                            c0691n2.q(false);
                            c0691n2.U(667326610);
                            zF = c0691n2.f(m2A) | c0691n2.f(x8);
                            objJ = c0691n2.J();
                            if (zF || objJ == t3) {
                                objJ = new G(m2A, x8);
                                c0691n2.d0(objJ);
                            }
                            g3 = (G) objJ;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -897;
                        } else {
                            g3 = g12;
                        }
                        if (i30 != 0) {
                            f10 = D.c;
                        }
                        if (i11 != 0) {
                            f10 = f18;
                            f11 = D.f9838d;
                        } else {
                            f10 = f18;
                            f11 = f19;
                        }
                        if ((i28 & 32) != 0) {
                            D d10 = D.f9836a;
                            c0691n2.U(1683783414);
                            wA = J2.a(p285y.W.f38670b, c0691n2);
                            c0691n2.q(false);
                            i10 &= -458753;
                        } else {
                            wA = w3;
                        }
                        if ((i28 & 64) != 0) {
                            D d11 = D.f9836a;
                            c0691n2.U(433375448);
                            jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                            c0691n2.q(false);
                            i10 &= -3670017;
                        }
                        if ((i28 & 128) != 0) {
                            jB = AbstractC0572h0.b(jD, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i33 != 0) {
                            f20 = D.f9837b;
                        }
                        if (i35 != 0) {
                            f21 = D.f9837b;
                        }
                        if (i37 != 0) {
                            function3 = AbstractC0582j0.f10296a;
                        } else {
                            function3 = function9;
                        }
                        if (i38 != 0) {
                            z13 = true;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        }
                        if (i18 != 0) {
                            oVar2 = AbstractC0582j0.f10297b;
                        }
                        function4 = function3;
                        if ((i28 & 16384) != 0) {
                            j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                            i19 &= -57345;
                        } else {
                            j9 = j;
                        }
                        if ((i28 & 32768) != 0) {
                            long jB2 = AbstractC0572h0.b(j9, c0691n2);
                            j10 = j9;
                            i22 = i10;
                            function6 = function8;
                            g10 = g3;
                            pVar = pVar4;
                            i23 = i19 & (-458753);
                            f12 = f20;
                            j13 = jB2;
                            float f22 = f11;
                            f13 = f10;
                            iV = iV;
                            function5 = function4;
                            i28 = i28;
                            f14 = f21;
                            j11 = jB;
                            j12 = jD;
                            z10 = z13;
                            w = wA;
                            f15 = f22;
                        } else {
                            j10 = j9;
                            i22 = i10;
                            g10 = g3;
                            f12 = f20;
                            float f23 = f11;
                            f13 = f10;
                            function5 = function4;
                            f14 = f21;
                            j11 = jB;
                            j12 = jD;
                            z10 = z13;
                            w = wA;
                            f15 = f23;
                        }
                        c0691n2.r();
                        i24 = i22;
                        final int iL = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
                        M2 m2 = g10.f9869a;
                        int i40 = iV;
                        final p051dc.o oVar9 = oVar2;
                        int i41 = i28;
                        androidx.compose.runtime.T t8 = t3;
                        int i42 = i16;
                        float f24 = f13;
                        androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(final int i43, InterfaceC0683j interfaceC0683j2, int i44) {
                                int i45;
                                if ((i44 & 6) == 0) {
                                    i45 = i44 | (((C0691n) interfaceC0683j2).d(i43) ? 4 : 2);
                                } else {
                                    i45 = i44;
                                }
                                if ((i45 & 19) == 18) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                M2 m3 = g10.f9869a;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(1237684821);
                                boolean zF2 = ((i45 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL);
                                final G g13 = g10;
                                final int i46 = iL;
                                Object objJ3 = c0691n4.J();
                                if (zF2 || objJ3 == C0681i.f10754a) {
                                    objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* synthetic */ Object invoke(Object obj) {
                                            return m198invokeozmzZPI(((T.k) obj).f4796a);
                                        }

                                        /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                        public final S0 m198invokeozmzZPI(long j18) {
                                            final int i47 = (int) (j18 & 4294967295L);
                                            final G g14 = g13;
                                            final int i48 = i43;
                                            final int i49 = i46;
                                            return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((T0) obj);
                                                    return kotlin.m.f33901a;
                                                }

                                                public final void invoke(T0 t10) {
                                                    if (!g14.f9869a.f9940a) {
                                                        t10.a(SheetValue.PartiallyExpanded, i48 - i49);
                                                    }
                                                    int i50 = i47;
                                                    if (i50 != i49) {
                                                        t10.a(SheetValue.Expanded, Math.max(i48 - i50, 0));
                                                    }
                                                    if (g14.f9869a.f9941b) {
                                                        return;
                                                    }
                                                    t10.a(SheetValue.Hidden, i48);
                                                }
                                            });
                                        }
                                    };
                                    c0691n4.d0(objJ3);
                                }
                                c0691n4.q(false);
                                AbstractC0581j.u(m3, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                            }
                        });
                        androidx.compose.runtime.internal.a aVarB2 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i43) {
                                if ((i43 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                oVar9.invoke(g10.f9870b, interfaceC0683j2, 0);
                            }
                        });
                        c0691n2.U(-1567544379);
                        if ((((i24 & 896) ^ 384) > 256 || !c0691n2.f(g10)) && (i24 & 384) != 256) {
                        }
                        objJ2 = c0691n2.J();
                        if (z14 || objJ2 == t8) {
                            objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(g10.f9869a.c.f());
                                }
                            };
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        int i43 = i23 << 12;
                        c0691n = c0691n2;
                        AbstractC0581j.b(pVar, function6, oVar4, aVarB, aVarB2, f24, (p051dc.a) objJ2, m2, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i43) | (i43 & 1879048192));
                        oVar4 = oVar4;
                        g11 = g10;
                        z11 = z10;
                        f16 = f15;
                        f17 = f24;
                        i25 = i42;
                        i26 = i41;
                        i27 = i40;
                        pVar2 = pVar;
                        function8 = function6;
                        j14 = j10;
                        j15 = j13;
                        oVar5 = oVar9;
                    } else {
                        c0691n2.N();
                        if ((i28 & 4) != 0) {
                            i10 &= -897;
                        }
                        if ((i28 & 32) != 0) {
                            i10 &= -458753;
                        }
                        if ((i28 & 64) != 0) {
                            i10 &= -3670017;
                        }
                        if ((i28 & 128) != 0) {
                            i10 &= -29360129;
                        }
                        if ((i28 & 16384) != 0) {
                            i19 &= -57345;
                        }
                        if ((i28 & 32768) != 0) {
                            i19 &= -458753;
                        }
                        t3 = t3;
                        i22 = i10;
                        function5 = function9;
                        g10 = g12;
                        f12 = f20;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = w3;
                        f15 = f19;
                        f13 = f18;
                        j10 = j;
                    }
                    long j18 = j3;
                    function6 = function8;
                    pVar = pVar4;
                    i23 = i19;
                    j13 = j18;
                    c0691n2.r();
                    i24 = i22;
                    final int iL2 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
                    M2 m3 = g10.f9869a;
                    int i44 = iV;
                    final p051dc.o oVar10 = oVar2;
                    int i45 = i28;
                    androidx.compose.runtime.T t10 = t3;
                    int i46 = i16;
                    float f25 = f13;
                    androidx.compose.runtime.internal.a aVarB3 = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(final int i47, InterfaceC0683j interfaceC0683j2, int i48) {
                            int i49;
                            if ((i48 & 6) == 0) {
                                i49 = i48 | (((C0691n) interfaceC0683j2).d(i47) ? 4 : 2);
                            } else {
                                i49 = i48;
                            }
                            if ((i49 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            M2 m10 = g10.f9869a;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(1237684821);
                            boolean zF2 = ((i49 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL2);
                            final G g13 = g10;
                            final int i410 = iL2;
                            Object objJ3 = c0691n4.J();
                            if (zF2 || objJ3 == C0681i.f10754a) {
                                objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        return m198invokeozmzZPI(((T.k) obj).f4796a);
                                    }

                                    /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                    public final S0 m198invokeozmzZPI(long j19) {
                                        final int i411 = (int) (j19 & 4294967295L);
                                        final G g14 = g13;
                                        final int i412 = i47;
                                        final int i413 = i410;
                                        return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((T0) obj);
                                                return kotlin.m.f33901a;
                                            }

                                            public final void invoke(T0 t11) {
                                                if (!g14.f9869a.f9940a) {
                                                    t11.a(SheetValue.PartiallyExpanded, i412 - i413);
                                                }
                                                int i50 = i411;
                                                if (i50 != i413) {
                                                    t11.a(SheetValue.Expanded, Math.max(i412 - i50, 0));
                                                }
                                                if (g14.f9869a.f9941b) {
                                                    return;
                                                }
                                                t11.a(SheetValue.Hidden, i412);
                                            }
                                        });
                                    }
                                };
                                c0691n4.d0(objJ3);
                            }
                            c0691n4.q(false);
                            AbstractC0581j.u(m10, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                        }
                    });
                    androidx.compose.runtime.internal.a aVarB4 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i47) {
                            if ((i47 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            oVar10.invoke(g10.f9870b, interfaceC0683j2, 0);
                        }
                    });
                    c0691n2.U(-1567544379);
                    z14 = ((i24 & 896) ^ 384) > 256 ? false : false;
                    objJ2 = c0691n2.J();
                    if (z14) {
                        objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(g10.f9869a.c.f());
                            }
                        };
                        c0691n2.d0(objJ2);
                    } else {
                        objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(g10.f9869a.c.f());
                            }
                        };
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    int i47 = i23 << 12;
                    c0691n = c0691n2;
                    AbstractC0581j.b(pVar, function6, oVar4, aVarB3, aVarB4, f25, (p051dc.a) objJ2, m3, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i47) | (i47 & 1879048192));
                    oVar4 = oVar4;
                    g11 = g10;
                    z11 = z10;
                    f16 = f15;
                    f17 = f25;
                    i25 = i46;
                    i26 = i45;
                    i27 = i44;
                    pVar2 = pVar;
                    function8 = function6;
                    j14 = j10;
                    j15 = j13;
                    oVar5 = oVar10;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BottomSheetScaffoldKt$BottomSheetScaffold$4(oVar6, pVar2, g11, f17, f16, w, j12, j11, f12, f14, function5, z11, function8, oVar5, j14, j15, oVar4, i27, i25, i26);
                }
            }
            i19 = i17 | 3072;
            oVar = oVar7;
            oVar2 = oVar;
            if ((i16 & 24576) == 0) {
                if ((i28 & 16384) == 0) {
                    j = j16;
                    if (c0691n2.e(j)) {
                        i32 = 16384;
                    }
                } else {
                    j = j16;
                }
                i19 |= i32;
            } else {
                j = j16;
            }
            if ((i16 & 196608) == 0) {
                j2 = j17;
                i19 |= ((i28 & 32768) == 0 || !c0691n2.e(j2)) ? 65536 : 131072;
            } else {
                j2 = j17;
            }
            if ((i28 & DataUtil.SIZE_64K) != 0) {
                i19 |= 1572864;
                j3 = j2;
                oVar3 = oVar8;
            } else {
                i20 = i16 & 1572864;
                j3 = j2;
                oVar3 = oVar8;
                if (i20 == 0) {
                    i19 |= c0691n2.h(oVar3) ? 1048576 : 524288;
                }
            }
            oVar4 = oVar3;
            if ((306783379 & i10) != 306783378) {
                c0691n2.P();
                i21 = iV & 1;
                t3 = C0681i.f10754a;
                if (i21 != 0) {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d12 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d13 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB3 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB3;
                        float f26 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f26;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f27 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f27;
                        long j19 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j19;
                    }
                } else {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d14 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d15 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB4 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB4;
                        float f28 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f28;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f29 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f29;
                        long j110 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j110;
                    }
                }
                c0691n2.r();
                i24 = i22;
                final int iL3 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
                M2 m10 = g10.f9869a;
                int i48 = iV;
                final p051dc.o oVar11 = oVar2;
                int i49 = i28;
                androidx.compose.runtime.T t11 = t3;
                int i410 = i16;
                float f210 = f13;
                androidx.compose.runtime.internal.a aVarB5 = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(final int i411, InterfaceC0683j interfaceC0683j2, int i412) {
                        int i413;
                        if ((i412 & 6) == 0) {
                            i413 = i412 | (((C0691n) interfaceC0683j2).d(i411) ? 4 : 2);
                        } else {
                            i413 = i412;
                        }
                        if ((i413 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        M2 m11 = g10.f9869a;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(1237684821);
                        boolean zF2 = ((i413 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL3);
                        final G g13 = g10;
                        final int i414 = iL3;
                        Object objJ3 = c0691n4.J();
                        if (zF2 || objJ3 == C0681i.f10754a) {
                            objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return m198invokeozmzZPI(((T.k) obj).f4796a);
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final S0 m198invokeozmzZPI(long j111) {
                                    final int i415 = (int) (j111 & 4294967295L);
                                    final G g14 = g13;
                                    final int i416 = i411;
                                    final int i417 = i414;
                                    return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((T0) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(T0 t12) {
                                            if (!g14.f9869a.f9940a) {
                                                t12.a(SheetValue.PartiallyExpanded, i416 - i417);
                                            }
                                            int i50 = i415;
                                            if (i50 != i417) {
                                                t12.a(SheetValue.Expanded, Math.max(i416 - i50, 0));
                                            }
                                            if (g14.f9869a.f9941b) {
                                                return;
                                            }
                                            t12.a(SheetValue.Hidden, i416);
                                        }
                                    });
                                }
                            };
                            c0691n4.d0(objJ3);
                        }
                        c0691n4.q(false);
                        AbstractC0581j.u(m11, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                    }
                });
                androidx.compose.runtime.internal.a aVarB6 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i411) {
                        if ((i411 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        oVar11.invoke(g10.f9870b, interfaceC0683j2, 0);
                    }
                });
                c0691n2.U(-1567544379);
                if (((i24 & 896) ^ 384) > 256) {
                }
                objJ2 = c0691n2.J();
                if (z14) {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                int i411 = i23 << 12;
                c0691n = c0691n2;
                AbstractC0581j.b(pVar, function6, oVar4, aVarB5, aVarB6, f210, (p051dc.a) objJ2, m10, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i411) | (i411 & 1879048192));
                oVar4 = oVar4;
                g11 = g10;
                z11 = z10;
                f16 = f15;
                f17 = f210;
                i25 = i410;
                i26 = i49;
                i27 = i48;
                pVar2 = pVar;
                function8 = function6;
                j14 = j10;
                j15 = j13;
                oVar5 = oVar11;
            } else {
                c0691n2.P();
                i21 = iV & 1;
                t3 = C0681i.f10754a;
                if (i21 != 0) {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d16 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d17 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB5 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB5;
                        float f211 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f211;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f212 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f212;
                        long j111 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j111;
                    }
                } else {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d18 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d19 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB6 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB6;
                        float f213 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f213;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f214 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f214;
                        long j112 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j112;
                    }
                }
                c0691n2.r();
                i24 = i22;
                final int iL4 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
                M2 m11 = g10.f9869a;
                int i412 = iV;
                final p051dc.o oVar12 = oVar2;
                int i413 = i28;
                androidx.compose.runtime.T t12 = t3;
                int i414 = i16;
                float f215 = f13;
                androidx.compose.runtime.internal.a aVarB7 = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(final int i415, InterfaceC0683j interfaceC0683j2, int i416) {
                        int i417;
                        if ((i416 & 6) == 0) {
                            i417 = i416 | (((C0691n) interfaceC0683j2).d(i415) ? 4 : 2);
                        } else {
                            i417 = i416;
                        }
                        if ((i417 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        M2 m12 = g10.f9869a;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(1237684821);
                        boolean zF2 = ((i417 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL4);
                        final G g13 = g10;
                        final int i418 = iL4;
                        Object objJ3 = c0691n4.J();
                        if (zF2 || objJ3 == C0681i.f10754a) {
                            objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return m198invokeozmzZPI(((T.k) obj).f4796a);
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final S0 m198invokeozmzZPI(long j113) {
                                    final int i419 = (int) (j113 & 4294967295L);
                                    final G g14 = g13;
                                    final int i4110 = i415;
                                    final int i4111 = i418;
                                    return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((T0) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(T0 t13) {
                                            if (!g14.f9869a.f9940a) {
                                                t13.a(SheetValue.PartiallyExpanded, i4110 - i4111);
                                            }
                                            int i50 = i419;
                                            if (i50 != i4111) {
                                                t13.a(SheetValue.Expanded, Math.max(i4110 - i50, 0));
                                            }
                                            if (g14.f9869a.f9941b) {
                                                return;
                                            }
                                            t13.a(SheetValue.Hidden, i4110);
                                        }
                                    });
                                }
                            };
                            c0691n4.d0(objJ3);
                        }
                        c0691n4.q(false);
                        AbstractC0581j.u(m12, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                    }
                });
                androidx.compose.runtime.internal.a aVarB8 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i415) {
                        if ((i415 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        oVar12.invoke(g10.f9870b, interfaceC0683j2, 0);
                    }
                });
                c0691n2.U(-1567544379);
                if (((i24 & 896) ^ 384) > 256) {
                }
                objJ2 = c0691n2.J();
                if (z14) {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                int i415 = i23 << 12;
                c0691n = c0691n2;
                AbstractC0581j.b(pVar, function6, oVar4, aVarB7, aVarB8, f215, (p051dc.a) objJ2, m11, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i415) | (i415 & 1879048192));
                oVar4 = oVar4;
                g11 = g10;
                z11 = z10;
                f16 = f15;
                f17 = f215;
                i25 = i414;
                i26 = i413;
                i27 = i412;
                pVar2 = pVar;
                function8 = function6;
                j14 = j10;
                j15 = j13;
                oVar5 = oVar12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BottomSheetScaffoldKt$BottomSheetScaffold$4(oVar6, pVar2, g11, f17, f16, w, j12, j11, f12, f14, function5, z11, function8, oVar5, j14, j15, oVar4, i27, i25, i26);
            }
        }
        i12 |= 48;
        i13 = i12;
        i14 = i28 & 4096;
        if (i14 != 0) {
            i15 = i14;
            i17 = i13 | 384;
            i16 = iV2;
        } else {
            i15 = i14;
            i16 = iV2;
            if ((i16 & 384) == 0) {
                if (c0691n2.h(function8)) {
                }
                function8 = function8;
                i17 = i13 | i39;
            } else {
                i17 = i13;
            }
        }
        i18 = i28 & 8192;
        if (i18 != 0) {
            i19 = i17;
            if ((i16 & 3072) == 0) {
                oVar = oVar7;
                i19 |= c0691n2.h(oVar) ? 2048 : 1024;
            }
            oVar2 = oVar;
            if ((i16 & 24576) == 0) {
                if ((i28 & 16384) == 0) {
                    j = j16;
                    if (c0691n2.e(j)) {
                        i32 = 16384;
                    }
                } else {
                    j = j16;
                }
                i19 |= i32;
            } else {
                j = j16;
            }
            if ((i16 & 196608) == 0) {
                j2 = j17;
                i19 |= ((i28 & 32768) == 0 || !c0691n2.e(j2)) ? 65536 : 131072;
            } else {
                j2 = j17;
            }
            if ((i28 & DataUtil.SIZE_64K) != 0) {
                i19 |= 1572864;
                j3 = j2;
                oVar3 = oVar8;
            } else {
                i20 = i16 & 1572864;
                j3 = j2;
                oVar3 = oVar8;
                if (i20 == 0) {
                    i19 |= c0691n2.h(oVar3) ? 1048576 : 524288;
                }
            }
            oVar4 = oVar3;
            if ((306783379 & i10) != 306783378) {
                c0691n2.P();
                i21 = iV & 1;
                t3 = C0681i.f10754a;
                if (i21 != 0) {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d110 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d111 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB7 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB7;
                        float f216 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f216;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f217 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f217;
                        long j113 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j113;
                    }
                } else {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d112 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d113 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB8 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB8;
                        float f218 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f218;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f219 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f219;
                        long j114 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j114;
                    }
                }
                c0691n2.r();
                i24 = i22;
                final int iL5 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
                M2 m12 = g10.f9869a;
                int i416 = iV;
                final p051dc.o oVar13 = oVar2;
                int i417 = i28;
                androidx.compose.runtime.T t13 = t3;
                int i418 = i16;
                float f2110 = f13;
                androidx.compose.runtime.internal.a aVarB9 = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(final int i419, InterfaceC0683j interfaceC0683j2, int i4110) {
                        int i4111;
                        if ((i4110 & 6) == 0) {
                            i4111 = i4110 | (((C0691n) interfaceC0683j2).d(i419) ? 4 : 2);
                        } else {
                            i4111 = i4110;
                        }
                        if ((i4111 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        M2 m13 = g10.f9869a;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(1237684821);
                        boolean zF2 = ((i4111 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL5);
                        final G g13 = g10;
                        final int i4112 = iL5;
                        Object objJ3 = c0691n4.J();
                        if (zF2 || objJ3 == C0681i.f10754a) {
                            objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return m198invokeozmzZPI(((T.k) obj).f4796a);
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final S0 m198invokeozmzZPI(long j115) {
                                    final int i4113 = (int) (j115 & 4294967295L);
                                    final G g14 = g13;
                                    final int i4114 = i419;
                                    final int i4115 = i4112;
                                    return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((T0) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(T0 t14) {
                                            if (!g14.f9869a.f9940a) {
                                                t14.a(SheetValue.PartiallyExpanded, i4114 - i4115);
                                            }
                                            int i50 = i4113;
                                            if (i50 != i4115) {
                                                t14.a(SheetValue.Expanded, Math.max(i4114 - i50, 0));
                                            }
                                            if (g14.f9869a.f9941b) {
                                                return;
                                            }
                                            t14.a(SheetValue.Hidden, i4114);
                                        }
                                    });
                                }
                            };
                            c0691n4.d0(objJ3);
                        }
                        c0691n4.q(false);
                        AbstractC0581j.u(m13, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                    }
                });
                androidx.compose.runtime.internal.a aVarB10 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i419) {
                        if ((i419 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        oVar13.invoke(g10.f9870b, interfaceC0683j2, 0);
                    }
                });
                c0691n2.U(-1567544379);
                if (((i24 & 896) ^ 384) > 256) {
                }
                objJ2 = c0691n2.J();
                if (z14) {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                int i419 = i23 << 12;
                c0691n = c0691n2;
                AbstractC0581j.b(pVar, function6, oVar4, aVarB9, aVarB10, f2110, (p051dc.a) objJ2, m12, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i419) | (i419 & 1879048192));
                oVar4 = oVar4;
                g11 = g10;
                z11 = z10;
                f16 = f15;
                f17 = f2110;
                i25 = i418;
                i26 = i417;
                i27 = i416;
                pVar2 = pVar;
                function8 = function6;
                j14 = j10;
                j15 = j13;
                oVar5 = oVar13;
            } else {
                c0691n2.P();
                i21 = iV & 1;
                t3 = C0681i.f10754a;
                if (i21 != 0) {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d114 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d115 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB9 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB9;
                        float f2111 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f2111;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f2112 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f2112;
                        long j115 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j115;
                    }
                } else {
                    if (i29 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if ((i28 & 4) != 0) {
                        c0691n2.U(-1474606134);
                        c0691n2.U(678511581);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                        objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                        if (objI == t3) {
                            objI = new X2();
                            c0691n2.d0(objI);
                        }
                        x8 = (X2) objI;
                        c0691n2.q(false);
                        c0691n2.U(667326610);
                        zF = c0691n2.f(m2A) | c0691n2.f(x8);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new G(m2A, x8);
                            c0691n2.d0(objJ);
                        }
                        g3 = (G) objJ;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -897;
                    } else {
                        g3 = g12;
                    }
                    if (i30 != 0) {
                        f10 = D.c;
                    }
                    if (i11 != 0) {
                        f10 = f18;
                        f11 = D.f9838d;
                    } else {
                        f10 = f18;
                        f11 = f19;
                    }
                    if ((i28 & 32) != 0) {
                        D d116 = D.f9836a;
                        c0691n2.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n2);
                        c0691n2.q(false);
                        i10 &= -458753;
                    } else {
                        wA = w3;
                    }
                    if ((i28 & 64) != 0) {
                        D d117 = D.f9836a;
                        c0691n2.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                        c0691n2.q(false);
                        i10 &= -3670017;
                    }
                    if ((i28 & 128) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i33 != 0) {
                        f20 = D.f9837b;
                    }
                    if (i35 != 0) {
                        f21 = D.f9837b;
                    }
                    if (i37 != 0) {
                        function3 = AbstractC0582j0.f10296a;
                    } else {
                        function3 = function9;
                    }
                    if (i38 != 0) {
                        z13 = true;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    }
                    if (i18 != 0) {
                        oVar2 = AbstractC0582j0.f10297b;
                    }
                    function4 = function3;
                    if ((i28 & 16384) != 0) {
                        j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                        i19 &= -57345;
                    } else {
                        j9 = j;
                    }
                    if ((i28 & 32768) != 0) {
                        long jB10 = AbstractC0572h0.b(j9, c0691n2);
                        j10 = j9;
                        i22 = i10;
                        function6 = function8;
                        g10 = g3;
                        pVar = pVar4;
                        i23 = i19 & (-458753);
                        f12 = f20;
                        j13 = jB10;
                        float f2113 = f11;
                        f13 = f10;
                        iV = iV;
                        function5 = function4;
                        i28 = i28;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f2113;
                    } else {
                        j10 = j9;
                        i22 = i10;
                        g10 = g3;
                        f12 = f20;
                        float f2114 = f11;
                        f13 = f10;
                        function5 = function4;
                        f14 = f21;
                        j11 = jB;
                        j12 = jD;
                        z10 = z13;
                        w = wA;
                        f15 = f2114;
                        long j116 = j3;
                        function6 = function8;
                        pVar = pVar4;
                        i23 = i19;
                        j13 = j116;
                    }
                }
                c0691n2.r();
                i24 = i22;
                final int iL6 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
                M2 m13 = g10.f9869a;
                int i4110 = iV;
                final p051dc.o oVar14 = oVar2;
                int i4111 = i28;
                androidx.compose.runtime.T t14 = t3;
                int i4112 = i16;
                float f2115 = f13;
                androidx.compose.runtime.internal.a aVarB11 = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(final int i4113, InterfaceC0683j interfaceC0683j2, int i4114) {
                        int i4115;
                        if ((i4114 & 6) == 0) {
                            i4115 = i4114 | (((C0691n) interfaceC0683j2).d(i4113) ? 4 : 2);
                        } else {
                            i4115 = i4114;
                        }
                        if ((i4115 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        M2 m14 = g10.f9869a;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(1237684821);
                        boolean zF2 = ((i4115 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL6);
                        final G g13 = g10;
                        final int i4116 = iL6;
                        Object objJ3 = c0691n4.J();
                        if (zF2 || objJ3 == C0681i.f10754a) {
                            objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return m198invokeozmzZPI(((T.k) obj).f4796a);
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final S0 m198invokeozmzZPI(long j117) {
                                    final int i4117 = (int) (j117 & 4294967295L);
                                    final G g14 = g13;
                                    final int i4118 = i4113;
                                    final int i4119 = i4116;
                                    return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((T0) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(T0 t15) {
                                            if (!g14.f9869a.f9940a) {
                                                t15.a(SheetValue.PartiallyExpanded, i4118 - i4119);
                                            }
                                            int i50 = i4117;
                                            if (i50 != i4119) {
                                                t15.a(SheetValue.Expanded, Math.max(i4118 - i50, 0));
                                            }
                                            if (g14.f9869a.f9941b) {
                                                return;
                                            }
                                            t15.a(SheetValue.Hidden, i4118);
                                        }
                                    });
                                }
                            };
                            c0691n4.d0(objJ3);
                        }
                        c0691n4.q(false);
                        AbstractC0581j.u(m14, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                    }
                });
                androidx.compose.runtime.internal.a aVarB12 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i4113) {
                        if ((i4113 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        oVar14.invoke(g10.f9870b, interfaceC0683j2, 0);
                    }
                });
                c0691n2.U(-1567544379);
                if (((i24 & 896) ^ 384) > 256) {
                }
                objJ2 = c0691n2.J();
                if (z14) {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            return Float.valueOf(g10.f9869a.c.f());
                        }
                    };
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                int i4113 = i23 << 12;
                c0691n = c0691n2;
                AbstractC0581j.b(pVar, function6, oVar4, aVarB11, aVarB12, f2115, (p051dc.a) objJ2, m13, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i4113) | (i4113 & 1879048192));
                oVar4 = oVar4;
                g11 = g10;
                z11 = z10;
                f16 = f15;
                f17 = f2115;
                i25 = i4112;
                i26 = i4111;
                i27 = i4110;
                pVar2 = pVar;
                function8 = function6;
                j14 = j10;
                j15 = j13;
                oVar5 = oVar14;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BottomSheetScaffoldKt$BottomSheetScaffold$4(oVar6, pVar2, g11, f17, f16, w, j12, j11, f12, f14, function5, z11, function8, oVar5, j14, j15, oVar4, i27, i25, i26);
            }
        }
        i19 = i17 | 3072;
        oVar = oVar7;
        oVar2 = oVar;
        if ((i16 & 24576) == 0) {
            if ((i28 & 16384) == 0) {
                j = j16;
                if (c0691n2.e(j)) {
                    i32 = 16384;
                }
            } else {
                j = j16;
            }
            i19 |= i32;
        } else {
            j = j16;
        }
        if ((i16 & 196608) == 0) {
            j2 = j17;
            i19 |= ((i28 & 32768) == 0 || !c0691n2.e(j2)) ? 65536 : 131072;
        } else {
            j2 = j17;
        }
        if ((i28 & DataUtil.SIZE_64K) != 0) {
            i19 |= 1572864;
            j3 = j2;
            oVar3 = oVar8;
        } else {
            i20 = i16 & 1572864;
            j3 = j2;
            oVar3 = oVar8;
            if (i20 == 0) {
                i19 |= c0691n2.h(oVar3) ? 1048576 : 524288;
            }
        }
        oVar4 = oVar3;
        if ((306783379 & i10) != 306783378) {
            c0691n2.P();
            i21 = iV & 1;
            t3 = C0681i.f10754a;
            if (i21 != 0) {
                if (i29 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if ((i28 & 4) != 0) {
                    c0691n2.U(-1474606134);
                    c0691n2.U(678511581);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                    objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                    if (objI == t3) {
                        objI = new X2();
                        c0691n2.d0(objI);
                    }
                    x8 = (X2) objI;
                    c0691n2.q(false);
                    c0691n2.U(667326610);
                    zF = c0691n2.f(m2A) | c0691n2.f(x8);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    }
                    g3 = (G) objJ;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -897;
                } else {
                    g3 = g12;
                }
                if (i30 != 0) {
                    f10 = D.c;
                }
                if (i11 != 0) {
                    f10 = f18;
                    f11 = D.f9838d;
                } else {
                    f10 = f18;
                    f11 = f19;
                }
                if ((i28 & 32) != 0) {
                    D d118 = D.f9836a;
                    c0691n2.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                } else {
                    wA = w3;
                }
                if ((i28 & 64) != 0) {
                    D d119 = D.f9836a;
                    c0691n2.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i28 & 128) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n2);
                    i10 &= -29360129;
                }
                if (i33 != 0) {
                    f20 = D.f9837b;
                }
                if (i35 != 0) {
                    f21 = D.f9837b;
                }
                if (i37 != 0) {
                    function3 = AbstractC0582j0.f10296a;
                } else {
                    function3 = function9;
                }
                if (i38 != 0) {
                    z13 = true;
                }
                if (i15 != 0) {
                    function8 = null;
                }
                if (i18 != 0) {
                    oVar2 = AbstractC0582j0.f10297b;
                }
                function4 = function3;
                if ((i28 & 16384) != 0) {
                    j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                    i19 &= -57345;
                } else {
                    j9 = j;
                }
                if ((i28 & 32768) != 0) {
                    long jB11 = AbstractC0572h0.b(j9, c0691n2);
                    j10 = j9;
                    i22 = i10;
                    function6 = function8;
                    g10 = g3;
                    pVar = pVar4;
                    i23 = i19 & (-458753);
                    f12 = f20;
                    j13 = jB11;
                    float f2116 = f11;
                    f13 = f10;
                    iV = iV;
                    function5 = function4;
                    i28 = i28;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f2116;
                } else {
                    j10 = j9;
                    i22 = i10;
                    g10 = g3;
                    f12 = f20;
                    float f2117 = f11;
                    f13 = f10;
                    function5 = function4;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f2117;
                    long j117 = j3;
                    function6 = function8;
                    pVar = pVar4;
                    i23 = i19;
                    j13 = j117;
                }
            } else {
                if (i29 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if ((i28 & 4) != 0) {
                    c0691n2.U(-1474606134);
                    c0691n2.U(678511581);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                    objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                    if (objI == t3) {
                        objI = new X2();
                        c0691n2.d0(objI);
                    }
                    x8 = (X2) objI;
                    c0691n2.q(false);
                    c0691n2.U(667326610);
                    zF = c0691n2.f(m2A) | c0691n2.f(x8);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    }
                    g3 = (G) objJ;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -897;
                } else {
                    g3 = g12;
                }
                if (i30 != 0) {
                    f10 = D.c;
                }
                if (i11 != 0) {
                    f10 = f18;
                    f11 = D.f9838d;
                } else {
                    f10 = f18;
                    f11 = f19;
                }
                if ((i28 & 32) != 0) {
                    D d1110 = D.f9836a;
                    c0691n2.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                } else {
                    wA = w3;
                }
                if ((i28 & 64) != 0) {
                    D d1111 = D.f9836a;
                    c0691n2.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i28 & 128) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n2);
                    i10 &= -29360129;
                }
                if (i33 != 0) {
                    f20 = D.f9837b;
                }
                if (i35 != 0) {
                    f21 = D.f9837b;
                }
                if (i37 != 0) {
                    function3 = AbstractC0582j0.f10296a;
                } else {
                    function3 = function9;
                }
                if (i38 != 0) {
                    z13 = true;
                }
                if (i15 != 0) {
                    function8 = null;
                }
                if (i18 != 0) {
                    oVar2 = AbstractC0582j0.f10297b;
                }
                function4 = function3;
                if ((i28 & 16384) != 0) {
                    j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                    i19 &= -57345;
                } else {
                    j9 = j;
                }
                if ((i28 & 32768) != 0) {
                    long jB12 = AbstractC0572h0.b(j9, c0691n2);
                    j10 = j9;
                    i22 = i10;
                    function6 = function8;
                    g10 = g3;
                    pVar = pVar4;
                    i23 = i19 & (-458753);
                    f12 = f20;
                    j13 = jB12;
                    float f2118 = f11;
                    f13 = f10;
                    iV = iV;
                    function5 = function4;
                    i28 = i28;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f2118;
                } else {
                    j10 = j9;
                    i22 = i10;
                    g10 = g3;
                    f12 = f20;
                    float f2119 = f11;
                    f13 = f10;
                    function5 = function4;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f2119;
                    long j118 = j3;
                    function6 = function8;
                    pVar = pVar4;
                    i23 = i19;
                    j13 = j118;
                }
            }
            c0691n2.r();
            i24 = i22;
            final int iL7 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
            M2 m14 = g10.f9869a;
            int i4114 = iV;
            final p051dc.o oVar15 = oVar2;
            int i4115 = i28;
            androidx.compose.runtime.T t15 = t3;
            int i4116 = i16;
            float f21110 = f13;
            androidx.compose.runtime.internal.a aVarB13 = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(final int i4117, InterfaceC0683j interfaceC0683j2, int i4118) {
                    int i4119;
                    if ((i4118 & 6) == 0) {
                        i4119 = i4118 | (((C0691n) interfaceC0683j2).d(i4117) ? 4 : 2);
                    } else {
                        i4119 = i4118;
                    }
                    if ((i4119 & 19) == 18) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    M2 m15 = g10.f9869a;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(1237684821);
                    boolean zF2 = ((i4119 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL7);
                    final G g13 = g10;
                    final int i41110 = iL7;
                    Object objJ3 = c0691n4.J();
                    if (zF2 || objJ3 == C0681i.f10754a) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return m198invokeozmzZPI(((T.k) obj).f4796a);
                            }

                            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                            public final S0 m198invokeozmzZPI(long j119) {
                                final int i41111 = (int) (j119 & 4294967295L);
                                final G g14 = g13;
                                final int i41112 = i4117;
                                final int i41113 = i41110;
                                return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((T0) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(T0 t16) {
                                        if (!g14.f9869a.f9940a) {
                                            t16.a(SheetValue.PartiallyExpanded, i41112 - i41113);
                                        }
                                        int i50 = i41111;
                                        if (i50 != i41113) {
                                            t16.a(SheetValue.Expanded, Math.max(i41112 - i50, 0));
                                        }
                                        if (g14.f9869a.f9941b) {
                                            return;
                                        }
                                        t16.a(SheetValue.Hidden, i41112);
                                    }
                                });
                            }
                        };
                        c0691n4.d0(objJ3);
                    }
                    c0691n4.q(false);
                    AbstractC0581j.u(m15, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                }
            });
            androidx.compose.runtime.internal.a aVarB14 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i4117) {
                    if ((i4117 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    oVar15.invoke(g10.f9870b, interfaceC0683j2, 0);
                }
            });
            c0691n2.U(-1567544379);
            if (((i24 & 896) ^ 384) > 256) {
            }
            objJ2 = c0691n2.J();
            if (z14) {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(g10.f9869a.c.f());
                    }
                };
                c0691n2.d0(objJ2);
            } else {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(g10.f9869a.c.f());
                    }
                };
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            int i4117 = i23 << 12;
            c0691n = c0691n2;
            AbstractC0581j.b(pVar, function6, oVar4, aVarB13, aVarB14, f21110, (p051dc.a) objJ2, m14, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i4117) | (i4117 & 1879048192));
            oVar4 = oVar4;
            g11 = g10;
            z11 = z10;
            f16 = f15;
            f17 = f21110;
            i25 = i4116;
            i26 = i4115;
            i27 = i4114;
            pVar2 = pVar;
            function8 = function6;
            j14 = j10;
            j15 = j13;
            oVar5 = oVar15;
        } else {
            c0691n2.P();
            i21 = iV & 1;
            t3 = C0681i.f10754a;
            if (i21 != 0) {
                if (i29 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if ((i28 & 4) != 0) {
                    c0691n2.U(-1474606134);
                    c0691n2.U(678511581);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                    objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                    if (objI == t3) {
                        objI = new X2();
                        c0691n2.d0(objI);
                    }
                    x8 = (X2) objI;
                    c0691n2.q(false);
                    c0691n2.U(667326610);
                    zF = c0691n2.f(m2A) | c0691n2.f(x8);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    }
                    g3 = (G) objJ;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -897;
                } else {
                    g3 = g12;
                }
                if (i30 != 0) {
                    f10 = D.c;
                }
                if (i11 != 0) {
                    f10 = f18;
                    f11 = D.f9838d;
                } else {
                    f10 = f18;
                    f11 = f19;
                }
                if ((i28 & 32) != 0) {
                    D d1112 = D.f9836a;
                    c0691n2.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                } else {
                    wA = w3;
                }
                if ((i28 & 64) != 0) {
                    D d1113 = D.f9836a;
                    c0691n2.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i28 & 128) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n2);
                    i10 &= -29360129;
                }
                if (i33 != 0) {
                    f20 = D.f9837b;
                }
                if (i35 != 0) {
                    f21 = D.f9837b;
                }
                if (i37 != 0) {
                    function3 = AbstractC0582j0.f10296a;
                } else {
                    function3 = function9;
                }
                if (i38 != 0) {
                    z13 = true;
                }
                if (i15 != 0) {
                    function8 = null;
                }
                if (i18 != 0) {
                    oVar2 = AbstractC0582j0.f10297b;
                }
                function4 = function3;
                if ((i28 & 16384) != 0) {
                    j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                    i19 &= -57345;
                } else {
                    j9 = j;
                }
                if ((i28 & 32768) != 0) {
                    long jB13 = AbstractC0572h0.b(j9, c0691n2);
                    j10 = j9;
                    i22 = i10;
                    function6 = function8;
                    g10 = g3;
                    pVar = pVar4;
                    i23 = i19 & (-458753);
                    f12 = f20;
                    j13 = jB13;
                    float f21111 = f11;
                    f13 = f10;
                    iV = iV;
                    function5 = function4;
                    i28 = i28;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f21111;
                } else {
                    j10 = j9;
                    i22 = i10;
                    g10 = g3;
                    f12 = f20;
                    float f21112 = f11;
                    f13 = f10;
                    function5 = function4;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f21112;
                    long j119 = j3;
                    function6 = function8;
                    pVar = pVar4;
                    i23 = i19;
                    j13 = j119;
                }
            } else {
                if (i29 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if ((i28 & 4) != 0) {
                    c0691n2.U(-1474606134);
                    c0691n2.U(678511581);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.PartiallyExpanded, c0691n2, 6, 0);
                    objI = androidx.appcompat.widget.d1.i(667326536, c0691n2, false);
                    if (objI == t3) {
                        objI = new X2();
                        c0691n2.d0(objI);
                    }
                    x8 = (X2) objI;
                    c0691n2.q(false);
                    c0691n2.U(667326610);
                    zF = c0691n2.f(m2A) | c0691n2.f(x8);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new G(m2A, x8);
                        c0691n2.d0(objJ);
                    }
                    g3 = (G) objJ;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -897;
                } else {
                    g3 = g12;
                }
                if (i30 != 0) {
                    f10 = D.c;
                }
                if (i11 != 0) {
                    f10 = f18;
                    f11 = D.f9838d;
                } else {
                    f10 = f18;
                    f11 = f19;
                }
                if ((i28 & 32) != 0) {
                    D d1114 = D.f9836a;
                    c0691n2.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n2);
                    c0691n2.q(false);
                    i10 &= -458753;
                } else {
                    wA = w3;
                }
                if ((i28 & 64) != 0) {
                    D d1115 = D.f9836a;
                    c0691n2.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n2);
                    c0691n2.q(false);
                    i10 &= -3670017;
                }
                if ((i28 & 128) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n2);
                    i10 &= -29360129;
                }
                if (i33 != 0) {
                    f20 = D.f9837b;
                }
                if (i35 != 0) {
                    f21 = D.f9837b;
                }
                if (i37 != 0) {
                    function3 = AbstractC0582j0.f10296a;
                } else {
                    function3 = function9;
                }
                if (i38 != 0) {
                    z13 = true;
                }
                if (i15 != 0) {
                    function8 = null;
                }
                if (i18 != 0) {
                    oVar2 = AbstractC0582j0.f10297b;
                }
                function4 = function3;
                if ((i28 & 16384) != 0) {
                    j9 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10206p;
                    i19 &= -57345;
                } else {
                    j9 = j;
                }
                if ((i28 & 32768) != 0) {
                    long jB14 = AbstractC0572h0.b(j9, c0691n2);
                    j10 = j9;
                    i22 = i10;
                    function6 = function8;
                    g10 = g3;
                    pVar = pVar4;
                    i23 = i19 & (-458753);
                    f12 = f20;
                    j13 = jB14;
                    float f21113 = f11;
                    f13 = f10;
                    iV = iV;
                    function5 = function4;
                    i28 = i28;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f21113;
                } else {
                    j10 = j9;
                    i22 = i10;
                    g10 = g3;
                    f12 = f20;
                    float f21114 = f11;
                    f13 = f10;
                    function5 = function4;
                    f14 = f21;
                    j11 = jB;
                    j12 = jD;
                    z10 = z13;
                    w = wA;
                    f15 = f21114;
                    long j1110 = j3;
                    function6 = function8;
                    pVar = pVar4;
                    i23 = i19;
                    j13 = j1110;
                }
            }
            c0691n2.r();
            i24 = i22;
            final int iL8 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(f13);
            M2 m15 = g10.f9869a;
            int i4118 = iV;
            final p051dc.o oVar16 = oVar2;
            int i4119 = i28;
            androidx.compose.runtime.T t16 = t3;
            int i41110 = i16;
            float f21115 = f13;
            androidx.compose.runtime.internal.a aVarB15 = androidx.compose.runtime.internal.b.b(c0691n2, -680109608, new p051dc.o() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke(((Number) obj).intValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(final int i41111, InterfaceC0683j interfaceC0683j2, int i41112) {
                    int i41113;
                    if ((i41112 & 6) == 0) {
                        i41113 = i41112 | (((C0691n) interfaceC0683j2).d(i41111) ? 4 : 2);
                    } else {
                        i41113 = i41112;
                    }
                    if ((i41113 & 19) == 18) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    M2 m16 = g10.f9869a;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(1237684821);
                    boolean zF2 = ((i41113 & 14) == 4) | c0691n4.f(g10) | c0691n4.d(iL8);
                    final G g13 = g10;
                    final int i41114 = iL8;
                    Object objJ3 = c0691n4.J();
                    if (zF2 || objJ3 == C0681i.f10754a) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return m198invokeozmzZPI(((T.k) obj).f4796a);
                            }

                            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                            public final S0 m198invokeozmzZPI(long j1111) {
                                final int i41115 = (int) (j1111 & 4294967295L);
                                final G g14 = g13;
                                final int i41116 = i41111;
                                final int i41117 = i41114;
                                return AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((T0) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(T0 t17) {
                                        if (!g14.f9869a.f9940a) {
                                            t17.a(SheetValue.PartiallyExpanded, i41116 - i41117);
                                        }
                                        int i50 = i41115;
                                        if (i50 != i41117) {
                                            t17.a(SheetValue.Expanded, Math.max(i41116 - i50, 0));
                                        }
                                        if (g14.f9869a.f9941b) {
                                            return;
                                        }
                                        t17.a(SheetValue.Hidden, i41116);
                                    }
                                });
                            }
                        };
                        c0691n4.d0(objJ3);
                    }
                    c0691n4.q(false);
                    AbstractC0581j.u(m16, (Function1) objJ3, f13, f15, z10, w, j12, j11, f12, f14, function5, oVar6, c0691n4, 0, 0);
                }
            });
            androidx.compose.runtime.internal.a aVarB16 = androidx.compose.runtime.internal.b.b(c0691n2, 88659390, new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i41111) {
                    if ((i41111 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    oVar16.invoke(g10.f9870b, interfaceC0683j2, 0);
                }
            });
            c0691n2.U(-1567544379);
            if (((i24 & 896) ^ 384) > 256) {
            }
            objJ2 = c0691n2.J();
            if (z14) {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(g10.f9869a.c.f());
                    }
                };
                c0691n2.d0(objJ2);
            } else {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(g10.f9869a.c.f());
                    }
                };
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            int i41111 = i23 << 12;
            c0691n = c0691n2;
            AbstractC0581j.b(pVar, function6, oVar4, aVarB15, aVarB16, f21115, (p051dc.a) objJ2, m15, j10, j13, c0691n, ((i24 << 6) & 458752) | ((i24 >> 3) & 14) | 27648 | ((i23 >> 3) & 112) | ((i23 >> 12) & 896) | (234881024 & i41111) | (i41111 & 1879048192));
            oVar4 = oVar4;
            g11 = g10;
            z11 = z10;
            f16 = f15;
            f17 = f21115;
            i25 = i41110;
            i26 = i4119;
            i27 = i4118;
            pVar2 = pVar;
            function8 = function6;
            j14 = j10;
            j15 = j13;
            oVar5 = oVar16;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BottomSheetScaffoldKt$BottomSheetScaffold$4(oVar6, pVar2, g11, f17, f16, w, j12, j11, f12, f14, function5, z11, function8, oVar5, j14, j15, oVar4, i27, i25, i26);
        }
    }
}
