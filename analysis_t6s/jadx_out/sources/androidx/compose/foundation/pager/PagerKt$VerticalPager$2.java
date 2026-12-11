package androidx.compose.foundation.pager;

import androidx.compose.animation.core.Y;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.U;
import androidx.compose.foundation.layout.W;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class PagerKt$VerticalPager$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $beyondBoundsPageCount;
    final /* synthetic */ U $contentPadding;
    final /* synthetic */ androidx.compose.foundation.gestures.snapping.c $flingBehavior;
    final /* synthetic */ androidx.compose.ui.c $horizontalAlignment;
    final /* synthetic */ Function1 $key;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.p $pageContent;
    final /* synthetic */ androidx.compose.ui.input.nestedscroll.a $pageNestedScrollConnection;
    final /* synthetic */ f $pageSize;
    final /* synthetic */ float $pageSpacing;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ o $state;
    final /* synthetic */ boolean $userScrollEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$VerticalPager$2(o oVar, androidx.compose.ui.p pVar, U u3, f fVar, int i3, float f10, androidx.compose.ui.c cVar, androidx.compose.foundation.gestures.snapping.c cVar2, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, p051dc.p pVar2, int i10, int i11, int i12) {
        super(2);
        this.$state = oVar;
        this.$modifier = pVar;
        this.$contentPadding = u3;
        this.$pageSize = fVar;
        this.$beyondBoundsPageCount = i3;
        this.$pageSpacing = f10;
        this.$horizontalAlignment = cVar;
        this.$flingBehavior = cVar2;
        this.$userScrollEnabled = z10;
        this.$reverseLayout = z11;
        this.$key = function1;
        this.$pageNestedScrollConnection = aVar;
        this.$pageContent = pVar2;
        this.$$changed = i10;
        this.$$changed1 = i11;
        this.$$default = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0145  */
    /* JADX WARN: Code duplicated, block: B:102:0x0148  */
    /* JADX WARN: Code duplicated, block: B:105:0x0151  */
    /* JADX WARN: Code duplicated, block: B:106:0x0154  */
    /* JADX WARN: Code duplicated, block: B:108:0x0158  */
    /* JADX WARN: Code duplicated, block: B:110:0x015e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0163  */
    /* JADX WARN: Code duplicated, block: B:115:0x016b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0177  */
    /* JADX WARN: Code duplicated, block: B:120:0x017c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0180  */
    /* JADX WARN: Code duplicated, block: B:125:0x0189  */
    /* JADX WARN: Code duplicated, block: B:128:0x0192  */
    /* JADX WARN: Code duplicated, block: B:130:0x019d  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:151:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:154:0x0204  */
    /* JADX WARN: Code duplicated, block: B:155:0x020d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0213  */
    /* JADX WARN: Code duplicated, block: B:158:0x0216  */
    /* JADX WARN: Code duplicated, block: B:160:0x021a  */
    /* JADX WARN: Code duplicated, block: B:163:0x021f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0223  */
    /* JADX WARN: Code duplicated, block: B:168:0x0229  */
    /* JADX WARN: Code duplicated, block: B:170:0x0231  */
    /* JADX WARN: Code duplicated, block: B:172:0x0234  */
    /* JADX WARN: Code duplicated, block: B:174:0x0237  */
    /* JADX WARN: Code duplicated, block: B:176:0x023a  */
    /* JADX WARN: Code duplicated, block: B:178:0x024e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0255  */
    /* JADX WARN: Code duplicated, block: B:185:0x027c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0307  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x0104  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0111  */
    /* JADX WARN: Code duplicated, block: B:85:0x0119  */
    /* JADX WARN: Code duplicated, block: B:87:0x011e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:91:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0136  */
    /* JADX WARN: Code duplicated, block: B:97:0x013b  */
    /* JADX WARN: Code duplicated, block: B:99:0x013f  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.ui.p pVar2;
        U w;
        f fVar;
        androidx.compose.foundation.gestures.snapping.c cVar;
        Function1 function1;
        boolean z10;
        f fVar2;
        boolean zF;
        Object objJ;
        int i23;
        int i24;
        C0691n c0691n;
        f fVar3;
        boolean z11;
        float f10;
        androidx.compose.foundation.gestures.snapping.c cVar2;
        int i25;
        androidx.compose.ui.c cVar3;
        androidx.compose.ui.input.nestedscroll.a aVar;
        boolean z12;
        U u3;
        androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        int i26;
        o oVar = this.$state;
        androidx.compose.ui.p pVar4 = this.$modifier;
        U u5 = this.$contentPadding;
        f fVar4 = this.$pageSize;
        int i27 = this.$beyondBoundsPageCount;
        float f11 = this.$pageSpacing;
        androidx.compose.ui.c cVar4 = this.$horizontalAlignment;
        androidx.compose.foundation.gestures.snapping.c cVarA = this.$flingBehavior;
        boolean z13 = this.$userScrollEnabled;
        boolean z14 = this.$reverseLayout;
        Function1 function2 = this.$key;
        androidx.compose.ui.input.nestedscroll.a aVar2 = this.$pageNestedScrollConnection;
        p051dc.p pVar5 = this.$pageContent;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        androidx.compose.ui.input.nestedscroll.a aVar3 = aVar2;
        int i28 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        p051dc.p pVar6 = pVar5;
        c0691n2.V(-1457068767);
        if ((i28 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(oVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i29 = i28 & 2;
        if (i29 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.f(pVar4) ? 32 : 16;
        }
        int i30 = i28 & 4;
        if (i30 != 0) {
            i10 |= 384;
            pVar = pVar4;
        } else {
            pVar = pVar4;
            if ((iV & 896) == 0) {
                i10 |= c0691n2.f(u5) ? 256 : 128;
            }
        }
        int i31 = i28 & 8;
        if (i31 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.f(fVar4) ? 2048 : 1024;
        }
        int i32 = i28 & 16;
        if (i32 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.d(i27) ? 16384 : 8192;
        }
        int i33 = i28 & 32;
        if (i33 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.c(f11) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i28 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.f(cVar4)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                if ((iV & 29360128) != 0) {
                    if ((i28 & 128) == 0 || !c0691n2.f(cVarA)) {
                        i26 = 4194304;
                    } else {
                        i26 = 8388608;
                    }
                    i10 |= i26;
                }
                i14 = i28 & 256;
                if (i14 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.g(z13)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                    }
                    i16 = i28 & 512;
                    if (i16 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.g(z14)) {
                                i17 = 536870912;
                            } else {
                                i17 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i18 = i28 & 1024;
                        if (i18 != 0) {
                            i19 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                        } else {
                            i19 = iV2;
                        }
                        i20 = i28 & 2048;
                        if (i20 != 0) {
                            i19 |= 16;
                        }
                        i21 = i19;
                        if ((i28 & 4096) != 0) {
                            i21 |= 384;
                        } else if ((iV2 & 896) == 0) {
                            i21 |= c0691n2.h(pVar6) ? 256 : 128;
                            pVar6 = pVar6;
                        }
                        if (i20 == 2048) {
                            i22 = i20;
                            if ((1533916891 & i10) != 306783378 && (i21 & 731) == 146 && c0691n2.z()) {
                                c0691n2.N();
                                c0691n = c0691n2;
                                i24 = iV;
                                aVar = aVar3;
                                i23 = i28;
                                pVar3 = pVar;
                                u3 = u5;
                                function1 = function2;
                                z12 = z14;
                                z11 = z13;
                                cVar2 = cVarA;
                                cVar3 = cVar4;
                                f10 = f11;
                                i25 = i27;
                                fVar3 = fVar4;
                            }
                            c0699r0S = c0691n.s();
                            if (c0699r0S != null) {
                                c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                            }
                        }
                        i22 = i20;
                        c0691n2.P();
                        if ((iV & 1) != 0 || c0691n2.y()) {
                            if (i29 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i30 != 0) {
                                float f12 = 0;
                                w = new W(f12, f12, f12, f12);
                            } else {
                                w = u5;
                            }
                            if (i31 != 0) {
                                fVar = e.f9097a;
                            } else {
                                fVar = fVar4;
                            }
                            if (i32 != 0) {
                                i27 = 0;
                            }
                            f fVar5 = fVar;
                            if (i33 != 0) {
                                f11 = 0;
                            }
                            if (i12 != 0) {
                                cVar4 = androidx.compose.ui.b.f11026m;
                            }
                            if ((i28 & 128) != 0) {
                                cVarA = i.a(oVar, c0691n2);
                                i10 &= -29360129;
                            }
                            if (i14 != 0) {
                                z13 = true;
                            }
                            if (i16 != 0) {
                                z14 = false;
                            }
                            if (i18 != 0) {
                                function2 = null;
                            }
                            if (i22 != 0) {
                                c0691n2.U(1157296644);
                                zF = c0691n2.f(oVar);
                                objJ = c0691n2.J();
                                int i34 = i21;
                                if (zF || objJ == C0681i.f10754a) {
                                    Y y6 = i.f9103a;
                                    a aVar4 = new a(oVar, Orientation.Vertical);
                                    c0691n2.d0(aVar4);
                                    objJ = aVar4;
                                }
                                c0691n2.q(false);
                                i21 = i34 & (-113);
                                cVar = cVarA;
                                aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                            } else {
                                cVar = cVarA;
                            }
                            function1 = function2;
                            z10 = z14;
                            fVar2 = fVar5;
                        } else {
                            c0691n2.N();
                            if ((i28 & 128) != 0) {
                                i10 &= -29360129;
                            }
                            if (i22 != 0) {
                                i21 &= -113;
                            }
                            i27 = i27;
                            z13 = z13;
                            f11 = f11;
                            cVar = cVarA;
                            z10 = z14;
                            fVar2 = fVar4;
                            i28 = i28;
                            function1 = function2;
                            pVar2 = pVar;
                            w = u5;
                        }
                        c0691n2.r();
                        androidx.compose.ui.c cVar5 = cVar4;
                        boolean z15 = z13;
                        int i35 = i10 >> 6;
                        int i36 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i35 & 458752) | (i35 & 3670016);
                        int i37 = i10 << 9;
                        int i38 = i36 | (i37 & 29360128) | (i37 & 234881024) | ((i10 << 18) & 1879048192);
                        int i39 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                        i23 = i28;
                        i24 = iV;
                        U u9 = w;
                        boolean z16 = z10;
                        androidx.compose.ui.input.nestedscroll.a aVar5 = aVar3;
                        p051dc.p pVar7 = pVar6;
                        c0691n = c0691n2;
                        b.a(pVar2, oVar, u9, z16, Orientation.Vertical, cVar, z15, i27, f11, fVar2, aVar5, function1, cVar5, androidx.compose.ui.b.j, pVar7, c0691n, i38, i39, 0);
                        pVar6 = pVar7;
                        fVar3 = fVar2;
                        z11 = z15;
                        f10 = f11;
                        cVar2 = cVar;
                        i25 = i27;
                        cVar3 = cVar5;
                        aVar = aVar5;
                        z12 = z16;
                        u3 = u9;
                        pVar3 = pVar2;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                        }
                    }
                    i17 = 805306368;
                    i10 |= i17;
                    i18 = i28 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i28 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i28 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar6) ? 256 : 128;
                        pVar6 = pVar6;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f13 = 0;
                            w = new W(f13, f13, f13, f13);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar6 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i310 = i21;
                            if (zF) {
                                Y y10 = i.f9103a;
                                a aVar6 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar6);
                                objJ = aVar6;
                            } else {
                                Y y11 = i.f9103a;
                                a aVar7 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar7);
                                objJ = aVar7;
                            }
                            c0691n2.q(false);
                            i21 = i310 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar6;
                    } else {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f14 = 0;
                            w = new W(f14, f14, f14, f14);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar7 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i311 = i21;
                            if (zF) {
                                Y y12 = i.f9103a;
                                a aVar8 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar8);
                                objJ = aVar8;
                            } else {
                                Y y13 = i.f9103a;
                                a aVar9 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar9);
                                objJ = aVar9;
                            }
                            c0691n2.q(false);
                            i21 = i311 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar7;
                    }
                    c0691n2.r();
                    androidx.compose.ui.c cVar6 = cVar4;
                    boolean z17 = z13;
                    int i312 = i10 >> 6;
                    int i313 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i312 & 458752) | (i312 & 3670016);
                    int i314 = i10 << 9;
                    int i315 = i313 | (i314 & 29360128) | (i314 & 234881024) | ((i10 << 18) & 1879048192);
                    int i316 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                    i23 = i28;
                    i24 = iV;
                    U u10 = w;
                    boolean z18 = z10;
                    androidx.compose.ui.input.nestedscroll.a aVar10 = aVar3;
                    p051dc.p pVar8 = pVar6;
                    c0691n = c0691n2;
                    b.a(pVar2, oVar, u10, z18, Orientation.Vertical, cVar, z17, i27, f11, fVar2, aVar10, function1, cVar6, androidx.compose.ui.b.j, pVar8, c0691n, i315, i316, 0);
                    pVar6 = pVar8;
                    fVar3 = fVar2;
                    z11 = z17;
                    f10 = f11;
                    cVar2 = cVar;
                    i25 = i27;
                    cVar3 = cVar6;
                    aVar = aVar10;
                    z12 = z18;
                    u3 = u10;
                    pVar3 = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i15 = 100663296;
                i10 |= i15;
                i16 = i28 & 512;
                if (i16 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.g(z14)) {
                            i17 = 536870912;
                        } else {
                            i17 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i18 = i28 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i28 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i28 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar6) ? 256 : 128;
                        pVar6 = pVar6;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f15 = 0;
                            w = new W(f15, f15, f15, f15);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar8 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i317 = i21;
                            if (zF) {
                                Y y14 = i.f9103a;
                                a aVar11 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar11);
                                objJ = aVar11;
                            } else {
                                Y y15 = i.f9103a;
                                a aVar12 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar12);
                                objJ = aVar12;
                            }
                            c0691n2.q(false);
                            i21 = i317 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar8;
                    } else {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f16 = 0;
                            w = new W(f16, f16, f16, f16);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar9 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i318 = i21;
                            if (zF) {
                                Y y16 = i.f9103a;
                                a aVar13 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar13);
                                objJ = aVar13;
                            } else {
                                Y y17 = i.f9103a;
                                a aVar14 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar14);
                                objJ = aVar14;
                            }
                            c0691n2.q(false);
                            i21 = i318 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar9;
                    }
                    c0691n2.r();
                    androidx.compose.ui.c cVar7 = cVar4;
                    boolean z19 = z13;
                    int i319 = i10 >> 6;
                    int i3110 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i319 & 458752) | (i319 & 3670016);
                    int i3111 = i10 << 9;
                    int i3112 = i3110 | (i3111 & 29360128) | (i3111 & 234881024) | ((i10 << 18) & 1879048192);
                    int i3113 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                    i23 = i28;
                    i24 = iV;
                    U u11 = w;
                    boolean z110 = z10;
                    androidx.compose.ui.input.nestedscroll.a aVar15 = aVar3;
                    p051dc.p pVar9 = pVar6;
                    c0691n = c0691n2;
                    b.a(pVar2, oVar, u11, z110, Orientation.Vertical, cVar, z19, i27, f11, fVar2, aVar15, function1, cVar7, androidx.compose.ui.b.j, pVar9, c0691n, i3112, i3113, 0);
                    pVar6 = pVar9;
                    fVar3 = fVar2;
                    z11 = z19;
                    f10 = f11;
                    cVar2 = cVar;
                    i25 = i27;
                    cVar3 = cVar7;
                    aVar = aVar15;
                    z12 = z110;
                    u3 = u11;
                    pVar3 = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i17 = 805306368;
                i10 |= i17;
                i18 = i28 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i28 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i28 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar6) ? 256 : 128;
                    pVar6 = pVar6;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f17 = 0;
                        w = new W(f17, f17, f17, f17);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar10 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i3114 = i21;
                        if (zF) {
                            Y y18 = i.f9103a;
                            a aVar16 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar16);
                            objJ = aVar16;
                        } else {
                            Y y19 = i.f9103a;
                            a aVar17 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar17);
                            objJ = aVar17;
                        }
                        c0691n2.q(false);
                        i21 = i3114 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar10;
                } else {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f18 = 0;
                        w = new W(f18, f18, f18, f18);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar11 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i3115 = i21;
                        if (zF) {
                            Y y110 = i.f9103a;
                            a aVar18 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar18);
                            objJ = aVar18;
                        } else {
                            Y y111 = i.f9103a;
                            a aVar19 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar19);
                            objJ = aVar19;
                        }
                        c0691n2.q(false);
                        i21 = i3115 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar11;
                }
                c0691n2.r();
                androidx.compose.ui.c cVar8 = cVar4;
                boolean z111 = z13;
                int i3116 = i10 >> 6;
                int i3117 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i3116 & 458752) | (i3116 & 3670016);
                int i3118 = i10 << 9;
                int i3119 = i3117 | (i3118 & 29360128) | (i3118 & 234881024) | ((i10 << 18) & 1879048192);
                int i31110 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                i23 = i28;
                i24 = iV;
                U u12 = w;
                boolean z112 = z10;
                androidx.compose.ui.input.nestedscroll.a aVar110 = aVar3;
                p051dc.p pVar10 = pVar6;
                c0691n = c0691n2;
                b.a(pVar2, oVar, u12, z112, Orientation.Vertical, cVar, z111, i27, f11, fVar2, aVar110, function1, cVar8, androidx.compose.ui.b.j, pVar10, c0691n, i3119, i31110, 0);
                pVar6 = pVar10;
                fVar3 = fVar2;
                z11 = z111;
                f10 = f11;
                cVar2 = cVar;
                i25 = i27;
                cVar3 = cVar8;
                aVar = aVar110;
                z12 = z112;
                u3 = u12;
                pVar3 = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            if ((iV & 29360128) != 0) {
                if ((i28 & 128) == 0) {
                    i26 = 4194304;
                } else {
                    i26 = 4194304;
                }
                i10 |= i26;
            }
            i14 = i28 & 256;
            if (i14 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z13)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                }
                i16 = i28 & 512;
                if (i16 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.g(z14)) {
                            i17 = 536870912;
                        } else {
                            i17 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i18 = i28 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i28 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i28 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar6) ? 256 : 128;
                        pVar6 = pVar6;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f19 = 0;
                            w = new W(f19, f19, f19, f19);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar12 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i31111 = i21;
                            if (zF) {
                                Y y112 = i.f9103a;
                                a aVar111 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar111);
                                objJ = aVar111;
                            } else {
                                Y y113 = i.f9103a;
                                a aVar112 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar112);
                                objJ = aVar112;
                            }
                            c0691n2.q(false);
                            i21 = i31111 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar12;
                    } else {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f110 = 0;
                            w = new W(f110, f110, f110, f110);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar13 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i31112 = i21;
                            if (zF) {
                                Y y114 = i.f9103a;
                                a aVar113 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar113);
                                objJ = aVar113;
                            } else {
                                Y y115 = i.f9103a;
                                a aVar114 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar114);
                                objJ = aVar114;
                            }
                            c0691n2.q(false);
                            i21 = i31112 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar13;
                    }
                    c0691n2.r();
                    androidx.compose.ui.c cVar9 = cVar4;
                    boolean z113 = z13;
                    int i31113 = i10 >> 6;
                    int i31114 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i31113 & 458752) | (i31113 & 3670016);
                    int i31115 = i10 << 9;
                    int i31116 = i31114 | (i31115 & 29360128) | (i31115 & 234881024) | ((i10 << 18) & 1879048192);
                    int i31117 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                    i23 = i28;
                    i24 = iV;
                    U u13 = w;
                    boolean z114 = z10;
                    androidx.compose.ui.input.nestedscroll.a aVar115 = aVar3;
                    p051dc.p pVar11 = pVar6;
                    c0691n = c0691n2;
                    b.a(pVar2, oVar, u13, z114, Orientation.Vertical, cVar, z113, i27, f11, fVar2, aVar115, function1, cVar9, androidx.compose.ui.b.j, pVar11, c0691n, i31116, i31117, 0);
                    pVar6 = pVar11;
                    fVar3 = fVar2;
                    z11 = z113;
                    f10 = f11;
                    cVar2 = cVar;
                    i25 = i27;
                    cVar3 = cVar9;
                    aVar = aVar115;
                    z12 = z114;
                    u3 = u13;
                    pVar3 = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i17 = 805306368;
                i10 |= i17;
                i18 = i28 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i28 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i28 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar6) ? 256 : 128;
                    pVar6 = pVar6;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f111 = 0;
                        w = new W(f111, f111, f111, f111);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar14 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i31118 = i21;
                        if (zF) {
                            Y y116 = i.f9103a;
                            a aVar116 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar116);
                            objJ = aVar116;
                        } else {
                            Y y117 = i.f9103a;
                            a aVar117 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar117);
                            objJ = aVar117;
                        }
                        c0691n2.q(false);
                        i21 = i31118 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar14;
                } else {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f112 = 0;
                        w = new W(f112, f112, f112, f112);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar15 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i31119 = i21;
                        if (zF) {
                            Y y118 = i.f9103a;
                            a aVar118 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar118);
                            objJ = aVar118;
                        } else {
                            Y y119 = i.f9103a;
                            a aVar119 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar119);
                            objJ = aVar119;
                        }
                        c0691n2.q(false);
                        i21 = i31119 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar15;
                }
                c0691n2.r();
                androidx.compose.ui.c cVar10 = cVar4;
                boolean z115 = z13;
                int i311110 = i10 >> 6;
                int i311111 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i311110 & 458752) | (i311110 & 3670016);
                int i311112 = i10 << 9;
                int i311113 = i311111 | (i311112 & 29360128) | (i311112 & 234881024) | ((i10 << 18) & 1879048192);
                int i311114 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                i23 = i28;
                i24 = iV;
                U u14 = w;
                boolean z116 = z10;
                androidx.compose.ui.input.nestedscroll.a aVar1110 = aVar3;
                p051dc.p pVar12 = pVar6;
                c0691n = c0691n2;
                b.a(pVar2, oVar, u14, z116, Orientation.Vertical, cVar, z115, i27, f11, fVar2, aVar1110, function1, cVar10, androidx.compose.ui.b.j, pVar12, c0691n, i311113, i311114, 0);
                pVar6 = pVar12;
                fVar3 = fVar2;
                z11 = z115;
                f10 = f11;
                cVar2 = cVar;
                i25 = i27;
                cVar3 = cVar10;
                aVar = aVar1110;
                z12 = z116;
                u3 = u14;
                pVar3 = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i15 = 100663296;
            i10 |= i15;
            i16 = i28 & 512;
            if (i16 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.g(z14)) {
                        i17 = 536870912;
                    } else {
                        i17 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i18 = i28 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i28 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i28 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar6) ? 256 : 128;
                    pVar6 = pVar6;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f113 = 0;
                        w = new W(f113, f113, f113, f113);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar16 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i311115 = i21;
                        if (zF) {
                            Y y1110 = i.f9103a;
                            a aVar1111 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1111);
                            objJ = aVar1111;
                        } else {
                            Y y1111 = i.f9103a;
                            a aVar1112 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1112);
                            objJ = aVar1112;
                        }
                        c0691n2.q(false);
                        i21 = i311115 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar16;
                } else {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f114 = 0;
                        w = new W(f114, f114, f114, f114);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar17 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i311116 = i21;
                        if (zF) {
                            Y y1112 = i.f9103a;
                            a aVar1113 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1113);
                            objJ = aVar1113;
                        } else {
                            Y y1113 = i.f9103a;
                            a aVar1114 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1114);
                            objJ = aVar1114;
                        }
                        c0691n2.q(false);
                        i21 = i311116 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar17;
                }
                c0691n2.r();
                androidx.compose.ui.c cVar11 = cVar4;
                boolean z117 = z13;
                int i311117 = i10 >> 6;
                int i311118 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i311117 & 458752) | (i311117 & 3670016);
                int i311119 = i10 << 9;
                int i3111110 = i311118 | (i311119 & 29360128) | (i311119 & 234881024) | ((i10 << 18) & 1879048192);
                int i3111111 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                i23 = i28;
                i24 = iV;
                U u15 = w;
                boolean z118 = z10;
                androidx.compose.ui.input.nestedscroll.a aVar1115 = aVar3;
                p051dc.p pVar13 = pVar6;
                c0691n = c0691n2;
                b.a(pVar2, oVar, u15, z118, Orientation.Vertical, cVar, z117, i27, f11, fVar2, aVar1115, function1, cVar11, androidx.compose.ui.b.j, pVar13, c0691n, i3111110, i3111111, 0);
                pVar6 = pVar13;
                fVar3 = fVar2;
                z11 = z117;
                f10 = f11;
                cVar2 = cVar;
                i25 = i27;
                cVar3 = cVar11;
                aVar = aVar1115;
                z12 = z118;
                u3 = u15;
                pVar3 = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i17 = 805306368;
            i10 |= i17;
            i18 = i28 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i28 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i28 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar6) ? 256 : 128;
                pVar6 = pVar6;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f115 = 0;
                    w = new W(f115, f115, f115, f115);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar18 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i3111112 = i21;
                    if (zF) {
                        Y y1114 = i.f9103a;
                        a aVar1116 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1116);
                        objJ = aVar1116;
                    } else {
                        Y y1115 = i.f9103a;
                        a aVar1117 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1117);
                        objJ = aVar1117;
                    }
                    c0691n2.q(false);
                    i21 = i3111112 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar18;
            } else {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f116 = 0;
                    w = new W(f116, f116, f116, f116);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar19 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i3111113 = i21;
                    if (zF) {
                        Y y1116 = i.f9103a;
                        a aVar1118 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1118);
                        objJ = aVar1118;
                    } else {
                        Y y1117 = i.f9103a;
                        a aVar1119 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1119);
                        objJ = aVar1119;
                    }
                    c0691n2.q(false);
                    i21 = i3111113 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar19;
            }
            c0691n2.r();
            androidx.compose.ui.c cVar12 = cVar4;
            boolean z119 = z13;
            int i3111114 = i10 >> 6;
            int i3111115 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i3111114 & 458752) | (i3111114 & 3670016);
            int i3111116 = i10 << 9;
            int i3111117 = i3111115 | (i3111116 & 29360128) | (i3111116 & 234881024) | ((i10 << 18) & 1879048192);
            int i3111118 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
            i23 = i28;
            i24 = iV;
            U u16 = w;
            boolean z1110 = z10;
            androidx.compose.ui.input.nestedscroll.a aVar11110 = aVar3;
            p051dc.p pVar14 = pVar6;
            c0691n = c0691n2;
            b.a(pVar2, oVar, u16, z1110, Orientation.Vertical, cVar, z119, i27, f11, fVar2, aVar11110, function1, cVar12, androidx.compose.ui.b.j, pVar14, c0691n, i3111117, i3111118, 0);
            pVar6 = pVar14;
            fVar3 = fVar2;
            z11 = z119;
            f10 = f11;
            cVar2 = cVar;
            i25 = i27;
            cVar3 = cVar12;
            aVar = aVar11110;
            z12 = z1110;
            u3 = u16;
            pVar3 = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i28 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.f(cVar4)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            if ((iV & 29360128) != 0) {
                if ((i28 & 128) == 0) {
                    i26 = 4194304;
                } else {
                    i26 = 4194304;
                }
                i10 |= i26;
            }
            i14 = i28 & 256;
            if (i14 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z13)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                }
                i16 = i28 & 512;
                if (i16 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.g(z14)) {
                            i17 = 536870912;
                        } else {
                            i17 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i18 = i28 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i28 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i28 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar6) ? 256 : 128;
                        pVar6 = pVar6;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f117 = 0;
                            w = new W(f117, f117, f117, f117);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar110 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i3111119 = i21;
                            if (zF) {
                                Y y1118 = i.f9103a;
                                a aVar11111 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar11111);
                                objJ = aVar11111;
                            } else {
                                Y y1119 = i.f9103a;
                                a aVar11112 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar11112);
                                objJ = aVar11112;
                            }
                            c0691n2.q(false);
                            i21 = i3111119 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar110;
                    } else {
                        if (i29 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i30 != 0) {
                            float f118 = 0;
                            w = new W(f118, f118, f118, f118);
                        } else {
                            w = u5;
                        }
                        if (i31 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i32 != 0) {
                            i27 = 0;
                        }
                        f fVar111 = fVar;
                        if (i33 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            cVar4 = androidx.compose.ui.b.f11026m;
                        }
                        if ((i28 & 128) != 0) {
                            cVarA = i.a(oVar, c0691n2);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            z13 = true;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        }
                        if (i18 != 0) {
                            function2 = null;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(oVar);
                            objJ = c0691n2.J();
                            int i31111110 = i21;
                            if (zF) {
                                Y y11110 = i.f9103a;
                                a aVar11113 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar11113);
                                objJ = aVar11113;
                            } else {
                                Y y11111 = i.f9103a;
                                a aVar11114 = new a(oVar, Orientation.Vertical);
                                c0691n2.d0(aVar11114);
                                objJ = aVar11114;
                            }
                            c0691n2.q(false);
                            i21 = i31111110 & (-113);
                            cVar = cVarA;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            cVar = cVarA;
                        }
                        function1 = function2;
                        z10 = z14;
                        fVar2 = fVar111;
                    }
                    c0691n2.r();
                    androidx.compose.ui.c cVar13 = cVar4;
                    boolean z1111 = z13;
                    int i31111111 = i10 >> 6;
                    int i31111112 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i31111111 & 458752) | (i31111111 & 3670016);
                    int i31111113 = i10 << 9;
                    int i31111114 = i31111112 | (i31111113 & 29360128) | (i31111113 & 234881024) | ((i10 << 18) & 1879048192);
                    int i31111115 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                    i23 = i28;
                    i24 = iV;
                    U u17 = w;
                    boolean z1112 = z10;
                    androidx.compose.ui.input.nestedscroll.a aVar11115 = aVar3;
                    p051dc.p pVar15 = pVar6;
                    c0691n = c0691n2;
                    b.a(pVar2, oVar, u17, z1112, Orientation.Vertical, cVar, z1111, i27, f11, fVar2, aVar11115, function1, cVar13, androidx.compose.ui.b.j, pVar15, c0691n, i31111114, i31111115, 0);
                    pVar6 = pVar15;
                    fVar3 = fVar2;
                    z11 = z1111;
                    f10 = f11;
                    cVar2 = cVar;
                    i25 = i27;
                    cVar3 = cVar13;
                    aVar = aVar11115;
                    z12 = z1112;
                    u3 = u17;
                    pVar3 = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i17 = 805306368;
                i10 |= i17;
                i18 = i28 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i28 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i28 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar6) ? 256 : 128;
                    pVar6 = pVar6;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f119 = 0;
                        w = new W(f119, f119, f119, f119);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar112 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i31111116 = i21;
                        if (zF) {
                            Y y11112 = i.f9103a;
                            a aVar11116 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar11116);
                            objJ = aVar11116;
                        } else {
                            Y y11113 = i.f9103a;
                            a aVar11117 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar11117);
                            objJ = aVar11117;
                        }
                        c0691n2.q(false);
                        i21 = i31111116 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar112;
                } else {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f1110 = 0;
                        w = new W(f1110, f1110, f1110, f1110);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar113 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i31111117 = i21;
                        if (zF) {
                            Y y11114 = i.f9103a;
                            a aVar11118 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar11118);
                            objJ = aVar11118;
                        } else {
                            Y y11115 = i.f9103a;
                            a aVar11119 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar11119);
                            objJ = aVar11119;
                        }
                        c0691n2.q(false);
                        i21 = i31111117 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar113;
                }
                c0691n2.r();
                androidx.compose.ui.c cVar14 = cVar4;
                boolean z1113 = z13;
                int i31111118 = i10 >> 6;
                int i31111119 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i31111118 & 458752) | (i31111118 & 3670016);
                int i311111110 = i10 << 9;
                int i311111111 = i31111119 | (i311111110 & 29360128) | (i311111110 & 234881024) | ((i10 << 18) & 1879048192);
                int i311111112 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                i23 = i28;
                i24 = iV;
                U u18 = w;
                boolean z1114 = z10;
                androidx.compose.ui.input.nestedscroll.a aVar111110 = aVar3;
                p051dc.p pVar16 = pVar6;
                c0691n = c0691n2;
                b.a(pVar2, oVar, u18, z1114, Orientation.Vertical, cVar, z1113, i27, f11, fVar2, aVar111110, function1, cVar14, androidx.compose.ui.b.j, pVar16, c0691n, i311111111, i311111112, 0);
                pVar6 = pVar16;
                fVar3 = fVar2;
                z11 = z1113;
                f10 = f11;
                cVar2 = cVar;
                i25 = i27;
                cVar3 = cVar14;
                aVar = aVar111110;
                z12 = z1114;
                u3 = u18;
                pVar3 = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i15 = 100663296;
            i10 |= i15;
            i16 = i28 & 512;
            if (i16 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.g(z14)) {
                        i17 = 536870912;
                    } else {
                        i17 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i18 = i28 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i28 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i28 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar6) ? 256 : 128;
                    pVar6 = pVar6;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f1111 = 0;
                        w = new W(f1111, f1111, f1111, f1111);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar114 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i311111113 = i21;
                        if (zF) {
                            Y y11116 = i.f9103a;
                            a aVar111111 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar111111);
                            objJ = aVar111111;
                        } else {
                            Y y11117 = i.f9103a;
                            a aVar111112 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar111112);
                            objJ = aVar111112;
                        }
                        c0691n2.q(false);
                        i21 = i311111113 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar114;
                } else {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f1112 = 0;
                        w = new W(f1112, f1112, f1112, f1112);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar115 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i311111114 = i21;
                        if (zF) {
                            Y y11118 = i.f9103a;
                            a aVar111113 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar111113);
                            objJ = aVar111113;
                        } else {
                            Y y11119 = i.f9103a;
                            a aVar111114 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar111114);
                            objJ = aVar111114;
                        }
                        c0691n2.q(false);
                        i21 = i311111114 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar115;
                }
                c0691n2.r();
                androidx.compose.ui.c cVar15 = cVar4;
                boolean z1115 = z13;
                int i311111115 = i10 >> 6;
                int i311111116 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i311111115 & 458752) | (i311111115 & 3670016);
                int i311111117 = i10 << 9;
                int i311111118 = i311111116 | (i311111117 & 29360128) | (i311111117 & 234881024) | ((i10 << 18) & 1879048192);
                int i311111119 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                i23 = i28;
                i24 = iV;
                U u19 = w;
                boolean z1116 = z10;
                androidx.compose.ui.input.nestedscroll.a aVar111115 = aVar3;
                p051dc.p pVar17 = pVar6;
                c0691n = c0691n2;
                b.a(pVar2, oVar, u19, z1116, Orientation.Vertical, cVar, z1115, i27, f11, fVar2, aVar111115, function1, cVar15, androidx.compose.ui.b.j, pVar17, c0691n, i311111118, i311111119, 0);
                pVar6 = pVar17;
                fVar3 = fVar2;
                z11 = z1115;
                f10 = f11;
                cVar2 = cVar;
                i25 = i27;
                cVar3 = cVar15;
                aVar = aVar111115;
                z12 = z1116;
                u3 = u19;
                pVar3 = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i17 = 805306368;
            i10 |= i17;
            i18 = i28 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i28 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i28 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar6) ? 256 : 128;
                pVar6 = pVar6;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f1113 = 0;
                    w = new W(f1113, f1113, f1113, f1113);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar116 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i3111111110 = i21;
                    if (zF) {
                        Y y111110 = i.f9103a;
                        a aVar111116 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar111116);
                        objJ = aVar111116;
                    } else {
                        Y y111111 = i.f9103a;
                        a aVar111117 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar111117);
                        objJ = aVar111117;
                    }
                    c0691n2.q(false);
                    i21 = i3111111110 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar116;
            } else {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f1114 = 0;
                    w = new W(f1114, f1114, f1114, f1114);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar117 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i3111111111 = i21;
                    if (zF) {
                        Y y111112 = i.f9103a;
                        a aVar111118 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar111118);
                        objJ = aVar111118;
                    } else {
                        Y y111113 = i.f9103a;
                        a aVar111119 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar111119);
                        objJ = aVar111119;
                    }
                    c0691n2.q(false);
                    i21 = i3111111111 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar117;
            }
            c0691n2.r();
            androidx.compose.ui.c cVar16 = cVar4;
            boolean z1117 = z13;
            int i3111111112 = i10 >> 6;
            int i3111111113 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i3111111112 & 458752) | (i3111111112 & 3670016);
            int i3111111114 = i10 << 9;
            int i3111111115 = i3111111113 | (i3111111114 & 29360128) | (i3111111114 & 234881024) | ((i10 << 18) & 1879048192);
            int i3111111116 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
            i23 = i28;
            i24 = iV;
            U u110 = w;
            boolean z1118 = z10;
            androidx.compose.ui.input.nestedscroll.a aVar1111110 = aVar3;
            p051dc.p pVar18 = pVar6;
            c0691n = c0691n2;
            b.a(pVar2, oVar, u110, z1118, Orientation.Vertical, cVar, z1117, i27, f11, fVar2, aVar1111110, function1, cVar16, androidx.compose.ui.b.j, pVar18, c0691n, i3111111115, i3111111116, 0);
            pVar6 = pVar18;
            fVar3 = fVar2;
            z11 = z1117;
            f10 = f11;
            cVar2 = cVar;
            i25 = i27;
            cVar3 = cVar16;
            aVar = aVar1111110;
            z12 = z1118;
            u3 = u110;
            pVar3 = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        if ((iV & 29360128) != 0) {
            if ((i28 & 128) == 0) {
                i26 = 4194304;
            } else {
                i26 = 4194304;
            }
            i10 |= i26;
        }
        i14 = i28 & 256;
        if (i14 != 0) {
            if ((iV & 234881024) == 0) {
                if (c0691n2.g(z13)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
            }
            i16 = i28 & 512;
            if (i16 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.g(z14)) {
                        i17 = 536870912;
                    } else {
                        i17 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i18 = i28 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i28 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i28 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar6) ? 256 : 128;
                    pVar6 = pVar6;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f1115 = 0;
                        w = new W(f1115, f1115, f1115, f1115);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar118 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i3111111117 = i21;
                        if (zF) {
                            Y y111114 = i.f9103a;
                            a aVar1111111 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1111111);
                            objJ = aVar1111111;
                        } else {
                            Y y111115 = i.f9103a;
                            a aVar1111112 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1111112);
                            objJ = aVar1111112;
                        }
                        c0691n2.q(false);
                        i21 = i3111111117 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar118;
                } else {
                    if (i29 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i30 != 0) {
                        float f1116 = 0;
                        w = new W(f1116, f1116, f1116, f1116);
                    } else {
                        w = u5;
                    }
                    if (i31 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i32 != 0) {
                        i27 = 0;
                    }
                    f fVar119 = fVar;
                    if (i33 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        cVar4 = androidx.compose.ui.b.f11026m;
                    }
                    if ((i28 & 128) != 0) {
                        cVarA = i.a(oVar, c0691n2);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        z13 = true;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    }
                    if (i18 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(oVar);
                        objJ = c0691n2.J();
                        int i3111111118 = i21;
                        if (zF) {
                            Y y111116 = i.f9103a;
                            a aVar1111113 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1111113);
                            objJ = aVar1111113;
                        } else {
                            Y y111117 = i.f9103a;
                            a aVar1111114 = new a(oVar, Orientation.Vertical);
                            c0691n2.d0(aVar1111114);
                            objJ = aVar1111114;
                        }
                        c0691n2.q(false);
                        i21 = i3111111118 & (-113);
                        cVar = cVarA;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        cVar = cVarA;
                    }
                    function1 = function2;
                    z10 = z14;
                    fVar2 = fVar119;
                }
                c0691n2.r();
                androidx.compose.ui.c cVar17 = cVar4;
                boolean z1119 = z13;
                int i3111111119 = i10 >> 6;
                int i31111111110 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i3111111119 & 458752) | (i3111111119 & 3670016);
                int i31111111111 = i10 << 9;
                int i31111111112 = i31111111110 | (i31111111111 & 29360128) | (i31111111111 & 234881024) | ((i10 << 18) & 1879048192);
                int i31111111113 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
                i23 = i28;
                i24 = iV;
                U u111 = w;
                boolean z11110 = z10;
                androidx.compose.ui.input.nestedscroll.a aVar1111115 = aVar3;
                p051dc.p pVar19 = pVar6;
                c0691n = c0691n2;
                b.a(pVar2, oVar, u111, z11110, Orientation.Vertical, cVar, z1119, i27, f11, fVar2, aVar1111115, function1, cVar17, androidx.compose.ui.b.j, pVar19, c0691n, i31111111112, i31111111113, 0);
                pVar6 = pVar19;
                fVar3 = fVar2;
                z11 = z1119;
                f10 = f11;
                cVar2 = cVar;
                i25 = i27;
                cVar3 = cVar17;
                aVar = aVar1111115;
                z12 = z11110;
                u3 = u111;
                pVar3 = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i17 = 805306368;
            i10 |= i17;
            i18 = i28 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i28 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i28 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar6) ? 256 : 128;
                pVar6 = pVar6;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f1117 = 0;
                    w = new W(f1117, f1117, f1117, f1117);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar1110 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i31111111114 = i21;
                    if (zF) {
                        Y y111118 = i.f9103a;
                        a aVar1111116 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1111116);
                        objJ = aVar1111116;
                    } else {
                        Y y111119 = i.f9103a;
                        a aVar1111117 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1111117);
                        objJ = aVar1111117;
                    }
                    c0691n2.q(false);
                    i21 = i31111111114 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar1110;
            } else {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f1118 = 0;
                    w = new W(f1118, f1118, f1118, f1118);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar1111 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i31111111115 = i21;
                    if (zF) {
                        Y y1111110 = i.f9103a;
                        a aVar1111118 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1111118);
                        objJ = aVar1111118;
                    } else {
                        Y y1111111 = i.f9103a;
                        a aVar1111119 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar1111119);
                        objJ = aVar1111119;
                    }
                    c0691n2.q(false);
                    i21 = i31111111115 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar1111;
            }
            c0691n2.r();
            androidx.compose.ui.c cVar18 = cVar4;
            boolean z11111 = z13;
            int i31111111116 = i10 >> 6;
            int i31111111117 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i31111111116 & 458752) | (i31111111116 & 3670016);
            int i31111111118 = i10 << 9;
            int i31111111119 = i31111111117 | (i31111111118 & 29360128) | (i31111111118 & 234881024) | ((i10 << 18) & 1879048192);
            int i311111111110 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
            i23 = i28;
            i24 = iV;
            U u112 = w;
            boolean z11112 = z10;
            androidx.compose.ui.input.nestedscroll.a aVar11111110 = aVar3;
            p051dc.p pVar110 = pVar6;
            c0691n = c0691n2;
            b.a(pVar2, oVar, u112, z11112, Orientation.Vertical, cVar, z11111, i27, f11, fVar2, aVar11111110, function1, cVar18, androidx.compose.ui.b.j, pVar110, c0691n, i31111111119, i311111111110, 0);
            pVar6 = pVar110;
            fVar3 = fVar2;
            z11 = z11111;
            f10 = f11;
            cVar2 = cVar;
            i25 = i27;
            cVar3 = cVar18;
            aVar = aVar11111110;
            z12 = z11112;
            u3 = u112;
            pVar3 = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
            }
        }
        i15 = 100663296;
        i10 |= i15;
        i16 = i28 & 512;
        if (i16 != 0) {
            if ((iV & 1879048192) == 0) {
                if (c0691n2.g(z14)) {
                    i17 = 536870912;
                } else {
                    i17 = ClientDefaults.MAX_MSG_SIZE;
                }
            }
            i18 = i28 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i28 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i28 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar6) ? 256 : 128;
                pVar6 = pVar6;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f1119 = 0;
                    w = new W(f1119, f1119, f1119, f1119);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar1112 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i311111111111 = i21;
                    if (zF) {
                        Y y1111112 = i.f9103a;
                        a aVar11111111 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar11111111);
                        objJ = aVar11111111;
                    } else {
                        Y y1111113 = i.f9103a;
                        a aVar11111112 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar11111112);
                        objJ = aVar11111112;
                    }
                    c0691n2.q(false);
                    i21 = i311111111111 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar1112;
            } else {
                if (i29 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i30 != 0) {
                    float f11110 = 0;
                    w = new W(f11110, f11110, f11110, f11110);
                } else {
                    w = u5;
                }
                if (i31 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i32 != 0) {
                    i27 = 0;
                }
                f fVar1113 = fVar;
                if (i33 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    cVar4 = androidx.compose.ui.b.f11026m;
                }
                if ((i28 & 128) != 0) {
                    cVarA = i.a(oVar, c0691n2);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    z13 = true;
                }
                if (i16 != 0) {
                    z14 = false;
                }
                if (i18 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(oVar);
                    objJ = c0691n2.J();
                    int i311111111112 = i21;
                    if (zF) {
                        Y y1111114 = i.f9103a;
                        a aVar11111113 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar11111113);
                        objJ = aVar11111113;
                    } else {
                        Y y1111115 = i.f9103a;
                        a aVar11111114 = new a(oVar, Orientation.Vertical);
                        c0691n2.d0(aVar11111114);
                        objJ = aVar11111114;
                    }
                    c0691n2.q(false);
                    i21 = i311111111112 & (-113);
                    cVar = cVarA;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    cVar = cVarA;
                }
                function1 = function2;
                z10 = z14;
                fVar2 = fVar1113;
            }
            c0691n2.r();
            androidx.compose.ui.c cVar19 = cVar4;
            boolean z11113 = z13;
            int i311111111113 = i10 >> 6;
            int i311111111114 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i311111111113 & 458752) | (i311111111113 & 3670016);
            int i311111111115 = i10 << 9;
            int i311111111116 = i311111111114 | (i311111111115 & 29360128) | (i311111111115 & 234881024) | ((i10 << 18) & 1879048192);
            int i311111111117 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
            i23 = i28;
            i24 = iV;
            U u113 = w;
            boolean z11114 = z10;
            androidx.compose.ui.input.nestedscroll.a aVar11111115 = aVar3;
            p051dc.p pVar111 = pVar6;
            c0691n = c0691n2;
            b.a(pVar2, oVar, u113, z11114, Orientation.Vertical, cVar, z11113, i27, f11, fVar2, aVar11111115, function1, cVar19, androidx.compose.ui.b.j, pVar111, c0691n, i311111111116, i311111111117, 0);
            pVar6 = pVar111;
            fVar3 = fVar2;
            z11 = z11113;
            f10 = f11;
            cVar2 = cVar;
            i25 = i27;
            cVar3 = cVar19;
            aVar = aVar11111115;
            z12 = z11114;
            u3 = u113;
            pVar3 = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
            }
        }
        i17 = 805306368;
        i10 |= i17;
        i18 = i28 & 1024;
        if (i18 != 0) {
            i19 = iV2 | 6;
        } else if ((iV2 & 14) == 0) {
            i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
        } else {
            i19 = iV2;
        }
        i20 = i28 & 2048;
        if (i20 != 0) {
            i19 |= 16;
        }
        i21 = i19;
        if ((i28 & 4096) != 0) {
            i21 |= 384;
        } else if ((iV2 & 896) == 0) {
            i21 |= c0691n2.h(pVar6) ? 256 : 128;
            pVar6 = pVar6;
        }
        if (i20 == 2048) {
            i22 = i20;
            if ((1533916891 & i10) != 306783378) {
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
            }
        }
        i22 = i20;
        c0691n2.P();
        if ((iV & 1) != 0) {
            if (i29 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            } else {
                pVar2 = pVar;
            }
            if (i30 != 0) {
                float f11111 = 0;
                w = new W(f11111, f11111, f11111, f11111);
            } else {
                w = u5;
            }
            if (i31 != 0) {
                fVar = e.f9097a;
            } else {
                fVar = fVar4;
            }
            if (i32 != 0) {
                i27 = 0;
            }
            f fVar1114 = fVar;
            if (i33 != 0) {
                f11 = 0;
            }
            if (i12 != 0) {
                cVar4 = androidx.compose.ui.b.f11026m;
            }
            if ((i28 & 128) != 0) {
                cVarA = i.a(oVar, c0691n2);
                i10 &= -29360129;
            }
            if (i14 != 0) {
                z13 = true;
            }
            if (i16 != 0) {
                z14 = false;
            }
            if (i18 != 0) {
                function2 = null;
            }
            if (i22 != 0) {
                c0691n2.U(1157296644);
                zF = c0691n2.f(oVar);
                objJ = c0691n2.J();
                int i311111111118 = i21;
                if (zF) {
                    Y y1111116 = i.f9103a;
                    a aVar11111116 = new a(oVar, Orientation.Vertical);
                    c0691n2.d0(aVar11111116);
                    objJ = aVar11111116;
                } else {
                    Y y1111117 = i.f9103a;
                    a aVar11111117 = new a(oVar, Orientation.Vertical);
                    c0691n2.d0(aVar11111117);
                    objJ = aVar11111117;
                }
                c0691n2.q(false);
                i21 = i311111111118 & (-113);
                cVar = cVarA;
                aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
            } else {
                cVar = cVarA;
            }
            function1 = function2;
            z10 = z14;
            fVar2 = fVar1114;
        } else {
            if (i29 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            } else {
                pVar2 = pVar;
            }
            if (i30 != 0) {
                float f11112 = 0;
                w = new W(f11112, f11112, f11112, f11112);
            } else {
                w = u5;
            }
            if (i31 != 0) {
                fVar = e.f9097a;
            } else {
                fVar = fVar4;
            }
            if (i32 != 0) {
                i27 = 0;
            }
            f fVar1115 = fVar;
            if (i33 != 0) {
                f11 = 0;
            }
            if (i12 != 0) {
                cVar4 = androidx.compose.ui.b.f11026m;
            }
            if ((i28 & 128) != 0) {
                cVarA = i.a(oVar, c0691n2);
                i10 &= -29360129;
            }
            if (i14 != 0) {
                z13 = true;
            }
            if (i16 != 0) {
                z14 = false;
            }
            if (i18 != 0) {
                function2 = null;
            }
            if (i22 != 0) {
                c0691n2.U(1157296644);
                zF = c0691n2.f(oVar);
                objJ = c0691n2.J();
                int i311111111119 = i21;
                if (zF) {
                    Y y1111118 = i.f9103a;
                    a aVar11111118 = new a(oVar, Orientation.Vertical);
                    c0691n2.d0(aVar11111118);
                    objJ = aVar11111118;
                } else {
                    Y y1111119 = i.f9103a;
                    a aVar11111119 = new a(oVar, Orientation.Vertical);
                    c0691n2.d0(aVar11111119);
                    objJ = aVar11111119;
                }
                c0691n2.q(false);
                i21 = i311111111119 & (-113);
                cVar = cVarA;
                aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
            } else {
                cVar = cVarA;
            }
            function1 = function2;
            z10 = z14;
            fVar2 = fVar1115;
        }
        c0691n2.r();
        androidx.compose.ui.c cVar110 = cVar4;
        boolean z11115 = z13;
        int i3111111111110 = i10 >> 6;
        int i3111111111111 = ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | ((i10 >> 18) & 7168) | (i3111111111110 & 458752) | (i3111111111110 & 3670016);
        int i3111111111112 = i10 << 9;
        int i3111111111113 = i3111111111111 | (i3111111111112 & 29360128) | (i3111111111112 & 234881024) | ((i10 << 18) & 1879048192);
        int i3111111111114 = ((i21 << 3) & 112) | 3080 | ((i10 >> 12) & 896) | ((i21 << 6) & 57344);
        i23 = i28;
        i24 = iV;
        U u114 = w;
        boolean z11116 = z10;
        androidx.compose.ui.input.nestedscroll.a aVar111111110 = aVar3;
        p051dc.p pVar112 = pVar6;
        c0691n = c0691n2;
        b.a(pVar2, oVar, u114, z11116, Orientation.Vertical, cVar, z11115, i27, f11, fVar2, aVar111111110, function1, cVar110, androidx.compose.ui.b.j, pVar112, c0691n, i3111111111113, i3111111111114, 0);
        pVar6 = pVar112;
        fVar3 = fVar2;
        z11 = z11115;
        f10 = f11;
        cVar2 = cVar;
        i25 = i27;
        cVar3 = cVar110;
        aVar = aVar111111110;
        z12 = z11116;
        u3 = u114;
        pVar3 = pVar2;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new PagerKt$VerticalPager$2(oVar, pVar3, u3, fVar3, i25, f10, cVar3, cVar2, z11, z12, function1, aVar, pVar6, i24, iV2, i23);
        }
    }
}
