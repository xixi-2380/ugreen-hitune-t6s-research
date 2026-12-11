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
final class PagerKt$HorizontalPager$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $beyondBoundsPageCount;
    final /* synthetic */ U $contentPadding;
    final /* synthetic */ androidx.compose.foundation.gestures.snapping.c $flingBehavior;
    final /* synthetic */ Function1 $key;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.p $pageContent;
    final /* synthetic */ androidx.compose.ui.input.nestedscroll.a $pageNestedScrollConnection;
    final /* synthetic */ f $pageSize;
    final /* synthetic */ float $pageSpacing;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ o $state;
    final /* synthetic */ boolean $userScrollEnabled;
    final /* synthetic */ androidx.compose.ui.d $verticalAlignment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$HorizontalPager$2(o oVar, androidx.compose.ui.p pVar, U u3, f fVar, int i3, float f10, androidx.compose.ui.d dVar, androidx.compose.foundation.gestures.snapping.c cVar, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, p051dc.p pVar2, int i10, int i11, int i12) {
        super(2);
        this.$state = oVar;
        this.$modifier = pVar;
        this.$contentPadding = u3;
        this.$pageSize = fVar;
        this.$beyondBoundsPageCount = i3;
        this.$pageSpacing = f10;
        this.$verticalAlignment = dVar;
        this.$flingBehavior = cVar;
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
    /* JADX WARN: Code duplicated, block: B:148:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:154:0x0203  */
    /* JADX WARN: Code duplicated, block: B:155:0x020c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0212  */
    /* JADX WARN: Code duplicated, block: B:158:0x0215  */
    /* JADX WARN: Code duplicated, block: B:160:0x0219  */
    /* JADX WARN: Code duplicated, block: B:163:0x021e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0222  */
    /* JADX WARN: Code duplicated, block: B:168:0x0228  */
    /* JADX WARN: Code duplicated, block: B:170:0x0230  */
    /* JADX WARN: Code duplicated, block: B:172:0x0233  */
    /* JADX WARN: Code duplicated, block: B:174:0x0236  */
    /* JADX WARN: Code duplicated, block: B:176:0x0239  */
    /* JADX WARN: Code duplicated, block: B:178:0x024d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0254  */
    /* JADX WARN: Code duplicated, block: B:185:0x027c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0305  */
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
        f fVar2;
        boolean z10;
        androidx.compose.ui.p pVar3;
        boolean zF;
        Object objJ;
        int i23;
        Function1 function1;
        C0691n c0691n;
        f fVar3;
        androidx.compose.ui.input.nestedscroll.a aVar;
        boolean z11;
        boolean z12;
        float f10;
        U u3;
        androidx.compose.foundation.gestures.snapping.c cVar;
        int i24;
        androidx.compose.ui.d dVar;
        androidx.compose.ui.p pVar4;
        C0699r0 c0699r0S;
        int i25;
        o oVar = this.$state;
        androidx.compose.ui.p pVar5 = this.$modifier;
        U u5 = this.$contentPadding;
        f fVar4 = this.$pageSize;
        int i26 = this.$beyondBoundsPageCount;
        float f11 = this.$pageSpacing;
        androidx.compose.ui.d dVar2 = this.$verticalAlignment;
        androidx.compose.foundation.gestures.snapping.c cVarA = this.$flingBehavior;
        boolean z13 = this.$userScrollEnabled;
        boolean z14 = this.$reverseLayout;
        Function1 function2 = this.$key;
        androidx.compose.ui.input.nestedscroll.a aVar2 = this.$pageNestedScrollConnection;
        p051dc.p pVar6 = this.$pageContent;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        androidx.compose.ui.input.nestedscroll.a aVar3 = aVar2;
        int i27 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        p051dc.p pVar7 = pVar6;
        c0691n2.V(1491175841);
        if ((i27 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(oVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i28 = i27 & 2;
        if (i28 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.f(pVar5) ? 32 : 16;
        }
        int i29 = i27 & 4;
        if (i29 != 0) {
            i10 |= 384;
            pVar = pVar5;
        } else {
            pVar = pVar5;
            if ((iV & 896) == 0) {
                i10 |= c0691n2.f(u5) ? 256 : 128;
            }
        }
        int i30 = i27 & 8;
        if (i30 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.f(fVar4) ? 2048 : 1024;
        }
        int i31 = i27 & 16;
        if (i31 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.d(i26) ? 16384 : 8192;
        }
        int i32 = i27 & 32;
        if (i32 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.c(f11) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i27 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.f(dVar2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                if ((iV & 29360128) != 0) {
                    if ((i27 & 128) == 0 || !c0691n2.f(cVarA)) {
                        i25 = 4194304;
                    } else {
                        i25 = 8388608;
                    }
                    i10 |= i25;
                }
                i14 = i27 & 256;
                if (i14 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.g(z13)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                    }
                    i16 = i27 & 512;
                    if (i16 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.g(z14)) {
                                i17 = 536870912;
                            } else {
                                i17 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i18 = i27 & 1024;
                        if (i18 != 0) {
                            i19 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                        } else {
                            i19 = iV2;
                        }
                        i20 = i27 & 2048;
                        if (i20 != 0) {
                            i19 |= 16;
                        }
                        i21 = i19;
                        if ((i27 & 4096) != 0) {
                            i21 |= 384;
                        } else if ((iV2 & 896) == 0) {
                            i21 |= c0691n2.h(pVar7) ? 256 : 128;
                            pVar7 = pVar7;
                        }
                        if (i20 == 2048) {
                            i22 = i20;
                            if ((1533916891 & i10) != 306783378 && (i21 & 731) == 146 && c0691n2.z()) {
                                c0691n2.N();
                                c0691n = c0691n2;
                                i23 = iV;
                                aVar = aVar3;
                                pVar4 = pVar;
                                u3 = u5;
                                function1 = function2;
                                z11 = z14;
                                z12 = z13;
                                cVar = cVarA;
                                dVar = dVar2;
                                f10 = f11;
                                i24 = i26;
                                fVar3 = fVar4;
                            }
                            c0699r0S = c0691n.s();
                            if (c0699r0S != null) {
                                c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                            }
                        }
                        i22 = i20;
                        c0691n2.P();
                        if ((iV & 1) != 0 || c0691n2.y()) {
                            if (i28 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i29 != 0) {
                                float f12 = 0;
                                w = new W(f12, f12, f12, f12);
                            } else {
                                w = u5;
                            }
                            if (i30 != 0) {
                                fVar = e.f9097a;
                            } else {
                                fVar = fVar4;
                            }
                            if (i31 != 0) {
                                i26 = 0;
                            }
                            fVar2 = fVar;
                            if (i32 != 0) {
                                f11 = 0;
                            }
                            if (i12 != 0) {
                                dVar2 = androidx.compose.ui.b.j;
                            }
                            if ((i27 & 128) != 0) {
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
                                int i33 = i21;
                                if (zF || objJ == C0681i.f10754a) {
                                    Y y6 = i.f9103a;
                                    a aVar4 = new a(oVar, Orientation.Horizontal);
                                    c0691n2.d0(aVar4);
                                    objJ = aVar4;
                                }
                                c0691n2.q(false);
                                i21 = i33 & (-113);
                                z10 = z14;
                                aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                            } else {
                                z10 = z14;
                            }
                            pVar3 = pVar2;
                        } else {
                            c0691n2.N();
                            if ((i27 & 128) != 0) {
                                i10 &= -29360129;
                            }
                            if (i22 != 0) {
                                i21 &= -113;
                            }
                            c0691n2 = c0691n2;
                            i10 = i10;
                            pVar3 = pVar;
                            w = u5;
                            dVar2 = dVar2;
                            z13 = z13;
                            f11 = f11;
                            cVarA = cVarA;
                            i26 = i26;
                            z10 = z14;
                            fVar2 = fVar4;
                        }
                        c0691n2.r();
                        int i34 = i21;
                        U u9 = w;
                        boolean z15 = z10;
                        androidx.compose.ui.p pVar8 = pVar3;
                        int i35 = i10;
                        int i36 = i35 >> 6;
                        int i37 = ((i35 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i36 & 458752) | (i36 & 3670016);
                        int i38 = i35 << 9;
                        i23 = iV;
                        p051dc.p pVar9 = pVar7;
                        function1 = function2;
                        androidx.compose.ui.input.nestedscroll.a aVar5 = aVar3;
                        c0691n = c0691n2;
                        b.a(pVar8, oVar, u9, z15, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar5, function1, androidx.compose.ui.b.f11026m, dVar2, pVar9, c0691n, i37 | (i38 & 29360128) | (i38 & 234881024) | ((i35 << 18) & 1879048192), ((i35 >> 9) & 7168) | ((i34 << 3) & 112) | 392 | ((i34 << 6) & 57344), 0);
                        pVar7 = pVar9;
                        fVar3 = fVar2;
                        aVar = aVar5;
                        z11 = z15;
                        z12 = z13;
                        f10 = f11;
                        u3 = u9;
                        cVar = cVarA;
                        i24 = i26;
                        dVar = dVar2;
                        pVar4 = pVar8;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                        }
                    }
                    i17 = 805306368;
                    i10 |= i17;
                    i18 = i27 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i27 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i27 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar7) ? 256 : 128;
                        pVar7 = pVar7;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f13 = 0;
                            w = new W(f13, f13, f13, f13);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                            int i39 = i21;
                            if (zF) {
                                Y y10 = i.f9103a;
                                a aVar6 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar6);
                                objJ = aVar6;
                            } else {
                                Y y11 = i.f9103a;
                                a aVar7 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar7);
                                objJ = aVar7;
                            }
                            c0691n2.q(false);
                            i21 = i39 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    } else {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f14 = 0;
                            w = new W(f14, f14, f14, f14);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                                Y y12 = i.f9103a;
                                a aVar8 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar8);
                                objJ = aVar8;
                            } else {
                                Y y13 = i.f9103a;
                                a aVar9 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar9);
                                objJ = aVar9;
                            }
                            c0691n2.q(false);
                            i21 = i310 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    }
                    c0691n2.r();
                    int i311 = i21;
                    U u10 = w;
                    boolean z16 = z10;
                    androidx.compose.ui.p pVar10 = pVar3;
                    int i312 = i10;
                    int i313 = i312 >> 6;
                    int i314 = ((i312 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i313 & 458752) | (i313 & 3670016);
                    int i315 = i312 << 9;
                    i23 = iV;
                    p051dc.p pVar11 = pVar7;
                    function1 = function2;
                    androidx.compose.ui.input.nestedscroll.a aVar10 = aVar3;
                    c0691n = c0691n2;
                    b.a(pVar10, oVar, u10, z16, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar10, function1, androidx.compose.ui.b.f11026m, dVar2, pVar11, c0691n, i314 | (i315 & 29360128) | (i315 & 234881024) | ((i312 << 18) & 1879048192), ((i312 >> 9) & 7168) | ((i311 << 3) & 112) | 392 | ((i311 << 6) & 57344), 0);
                    pVar7 = pVar11;
                    fVar3 = fVar2;
                    aVar = aVar10;
                    z11 = z16;
                    z12 = z13;
                    f10 = f11;
                    u3 = u10;
                    cVar = cVarA;
                    i24 = i26;
                    dVar = dVar2;
                    pVar4 = pVar10;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i15 = 100663296;
                i10 |= i15;
                i16 = i27 & 512;
                if (i16 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.g(z14)) {
                            i17 = 536870912;
                        } else {
                            i17 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i18 = i27 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i27 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i27 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar7) ? 256 : 128;
                        pVar7 = pVar7;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f15 = 0;
                            w = new W(f15, f15, f15, f15);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                            int i316 = i21;
                            if (zF) {
                                Y y14 = i.f9103a;
                                a aVar11 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar11);
                                objJ = aVar11;
                            } else {
                                Y y15 = i.f9103a;
                                a aVar12 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar12);
                                objJ = aVar12;
                            }
                            c0691n2.q(false);
                            i21 = i316 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    } else {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f16 = 0;
                            w = new W(f16, f16, f16, f16);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                                Y y16 = i.f9103a;
                                a aVar13 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar13);
                                objJ = aVar13;
                            } else {
                                Y y17 = i.f9103a;
                                a aVar14 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar14);
                                objJ = aVar14;
                            }
                            c0691n2.q(false);
                            i21 = i317 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    }
                    c0691n2.r();
                    int i318 = i21;
                    U u11 = w;
                    boolean z17 = z10;
                    androidx.compose.ui.p pVar12 = pVar3;
                    int i319 = i10;
                    int i3110 = i319 >> 6;
                    int i3111 = ((i319 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i3110 & 458752) | (i3110 & 3670016);
                    int i3112 = i319 << 9;
                    i23 = iV;
                    p051dc.p pVar13 = pVar7;
                    function1 = function2;
                    androidx.compose.ui.input.nestedscroll.a aVar15 = aVar3;
                    c0691n = c0691n2;
                    b.a(pVar12, oVar, u11, z17, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar15, function1, androidx.compose.ui.b.f11026m, dVar2, pVar13, c0691n, i3111 | (i3112 & 29360128) | (i3112 & 234881024) | ((i319 << 18) & 1879048192), ((i319 >> 9) & 7168) | ((i318 << 3) & 112) | 392 | ((i318 << 6) & 57344), 0);
                    pVar7 = pVar13;
                    fVar3 = fVar2;
                    aVar = aVar15;
                    z11 = z17;
                    z12 = z13;
                    f10 = f11;
                    u3 = u11;
                    cVar = cVarA;
                    i24 = i26;
                    dVar = dVar2;
                    pVar4 = pVar12;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i17 = 805306368;
                i10 |= i17;
                i18 = i27 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i27 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i27 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar7) ? 256 : 128;
                    pVar7 = pVar7;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f17 = 0;
                        w = new W(f17, f17, f17, f17);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                        int i3113 = i21;
                        if (zF) {
                            Y y18 = i.f9103a;
                            a aVar16 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar16);
                            objJ = aVar16;
                        } else {
                            Y y19 = i.f9103a;
                            a aVar17 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar17);
                            objJ = aVar17;
                        }
                        c0691n2.q(false);
                        i21 = i3113 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                } else {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f18 = 0;
                        w = new W(f18, f18, f18, f18);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                            Y y110 = i.f9103a;
                            a aVar18 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar18);
                            objJ = aVar18;
                        } else {
                            Y y111 = i.f9103a;
                            a aVar19 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar19);
                            objJ = aVar19;
                        }
                        c0691n2.q(false);
                        i21 = i3114 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                }
                c0691n2.r();
                int i3115 = i21;
                U u12 = w;
                boolean z18 = z10;
                androidx.compose.ui.p pVar14 = pVar3;
                int i3116 = i10;
                int i3117 = i3116 >> 6;
                int i3118 = ((i3116 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i3117 & 458752) | (i3117 & 3670016);
                int i3119 = i3116 << 9;
                i23 = iV;
                p051dc.p pVar15 = pVar7;
                function1 = function2;
                androidx.compose.ui.input.nestedscroll.a aVar110 = aVar3;
                c0691n = c0691n2;
                b.a(pVar14, oVar, u12, z18, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar110, function1, androidx.compose.ui.b.f11026m, dVar2, pVar15, c0691n, i3118 | (i3119 & 29360128) | (i3119 & 234881024) | ((i3116 << 18) & 1879048192), ((i3116 >> 9) & 7168) | ((i3115 << 3) & 112) | 392 | ((i3115 << 6) & 57344), 0);
                pVar7 = pVar15;
                fVar3 = fVar2;
                aVar = aVar110;
                z11 = z18;
                z12 = z13;
                f10 = f11;
                u3 = u12;
                cVar = cVarA;
                i24 = i26;
                dVar = dVar2;
                pVar4 = pVar14;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            if ((iV & 29360128) != 0) {
                if ((i27 & 128) == 0) {
                    i25 = 4194304;
                } else {
                    i25 = 4194304;
                }
                i10 |= i25;
            }
            i14 = i27 & 256;
            if (i14 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z13)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                }
                i16 = i27 & 512;
                if (i16 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.g(z14)) {
                            i17 = 536870912;
                        } else {
                            i17 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i18 = i27 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i27 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i27 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar7) ? 256 : 128;
                        pVar7 = pVar7;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f19 = 0;
                            w = new W(f19, f19, f19, f19);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                            int i31110 = i21;
                            if (zF) {
                                Y y112 = i.f9103a;
                                a aVar111 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar111);
                                objJ = aVar111;
                            } else {
                                Y y113 = i.f9103a;
                                a aVar112 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar112);
                                objJ = aVar112;
                            }
                            c0691n2.q(false);
                            i21 = i31110 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    } else {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f110 = 0;
                            w = new W(f110, f110, f110, f110);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                                Y y114 = i.f9103a;
                                a aVar113 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar113);
                                objJ = aVar113;
                            } else {
                                Y y115 = i.f9103a;
                                a aVar114 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar114);
                                objJ = aVar114;
                            }
                            c0691n2.q(false);
                            i21 = i31111 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    }
                    c0691n2.r();
                    int i31112 = i21;
                    U u13 = w;
                    boolean z19 = z10;
                    androidx.compose.ui.p pVar16 = pVar3;
                    int i31113 = i10;
                    int i31114 = i31113 >> 6;
                    int i31115 = ((i31113 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i31114 & 458752) | (i31114 & 3670016);
                    int i31116 = i31113 << 9;
                    i23 = iV;
                    p051dc.p pVar17 = pVar7;
                    function1 = function2;
                    androidx.compose.ui.input.nestedscroll.a aVar115 = aVar3;
                    c0691n = c0691n2;
                    b.a(pVar16, oVar, u13, z19, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar115, function1, androidx.compose.ui.b.f11026m, dVar2, pVar17, c0691n, i31115 | (i31116 & 29360128) | (i31116 & 234881024) | ((i31113 << 18) & 1879048192), ((i31113 >> 9) & 7168) | ((i31112 << 3) & 112) | 392 | ((i31112 << 6) & 57344), 0);
                    pVar7 = pVar17;
                    fVar3 = fVar2;
                    aVar = aVar115;
                    z11 = z19;
                    z12 = z13;
                    f10 = f11;
                    u3 = u13;
                    cVar = cVarA;
                    i24 = i26;
                    dVar = dVar2;
                    pVar4 = pVar16;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i17 = 805306368;
                i10 |= i17;
                i18 = i27 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i27 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i27 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar7) ? 256 : 128;
                    pVar7 = pVar7;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f111 = 0;
                        w = new W(f111, f111, f111, f111);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                        int i31117 = i21;
                        if (zF) {
                            Y y116 = i.f9103a;
                            a aVar116 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar116);
                            objJ = aVar116;
                        } else {
                            Y y117 = i.f9103a;
                            a aVar117 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar117);
                            objJ = aVar117;
                        }
                        c0691n2.q(false);
                        i21 = i31117 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                } else {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f112 = 0;
                        w = new W(f112, f112, f112, f112);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                            Y y118 = i.f9103a;
                            a aVar118 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar118);
                            objJ = aVar118;
                        } else {
                            Y y119 = i.f9103a;
                            a aVar119 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar119);
                            objJ = aVar119;
                        }
                        c0691n2.q(false);
                        i21 = i31118 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                }
                c0691n2.r();
                int i31119 = i21;
                U u14 = w;
                boolean z110 = z10;
                androidx.compose.ui.p pVar18 = pVar3;
                int i311110 = i10;
                int i311111 = i311110 >> 6;
                int i311112 = ((i311110 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i311111 & 458752) | (i311111 & 3670016);
                int i311113 = i311110 << 9;
                i23 = iV;
                p051dc.p pVar19 = pVar7;
                function1 = function2;
                androidx.compose.ui.input.nestedscroll.a aVar1110 = aVar3;
                c0691n = c0691n2;
                b.a(pVar18, oVar, u14, z110, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar1110, function1, androidx.compose.ui.b.f11026m, dVar2, pVar19, c0691n, i311112 | (i311113 & 29360128) | (i311113 & 234881024) | ((i311110 << 18) & 1879048192), ((i311110 >> 9) & 7168) | ((i31119 << 3) & 112) | 392 | ((i31119 << 6) & 57344), 0);
                pVar7 = pVar19;
                fVar3 = fVar2;
                aVar = aVar1110;
                z11 = z110;
                z12 = z13;
                f10 = f11;
                u3 = u14;
                cVar = cVarA;
                i24 = i26;
                dVar = dVar2;
                pVar4 = pVar18;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i15 = 100663296;
            i10 |= i15;
            i16 = i27 & 512;
            if (i16 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.g(z14)) {
                        i17 = 536870912;
                    } else {
                        i17 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i18 = i27 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i27 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i27 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar7) ? 256 : 128;
                    pVar7 = pVar7;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f113 = 0;
                        w = new W(f113, f113, f113, f113);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                        int i311114 = i21;
                        if (zF) {
                            Y y1110 = i.f9103a;
                            a aVar1111 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1111);
                            objJ = aVar1111;
                        } else {
                            Y y1111 = i.f9103a;
                            a aVar1112 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1112);
                            objJ = aVar1112;
                        }
                        c0691n2.q(false);
                        i21 = i311114 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                } else {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f114 = 0;
                        w = new W(f114, f114, f114, f114);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                            Y y1112 = i.f9103a;
                            a aVar1113 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1113);
                            objJ = aVar1113;
                        } else {
                            Y y1113 = i.f9103a;
                            a aVar1114 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1114);
                            objJ = aVar1114;
                        }
                        c0691n2.q(false);
                        i21 = i311115 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                }
                c0691n2.r();
                int i311116 = i21;
                U u15 = w;
                boolean z111 = z10;
                androidx.compose.ui.p pVar110 = pVar3;
                int i311117 = i10;
                int i311118 = i311117 >> 6;
                int i311119 = ((i311117 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i311118 & 458752) | (i311118 & 3670016);
                int i3111110 = i311117 << 9;
                i23 = iV;
                p051dc.p pVar111 = pVar7;
                function1 = function2;
                androidx.compose.ui.input.nestedscroll.a aVar1115 = aVar3;
                c0691n = c0691n2;
                b.a(pVar110, oVar, u15, z111, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar1115, function1, androidx.compose.ui.b.f11026m, dVar2, pVar111, c0691n, i311119 | (i3111110 & 29360128) | (i3111110 & 234881024) | ((i311117 << 18) & 1879048192), ((i311117 >> 9) & 7168) | ((i311116 << 3) & 112) | 392 | ((i311116 << 6) & 57344), 0);
                pVar7 = pVar111;
                fVar3 = fVar2;
                aVar = aVar1115;
                z11 = z111;
                z12 = z13;
                f10 = f11;
                u3 = u15;
                cVar = cVarA;
                i24 = i26;
                dVar = dVar2;
                pVar4 = pVar110;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i17 = 805306368;
            i10 |= i17;
            i18 = i27 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i27 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i27 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar7) ? 256 : 128;
                pVar7 = pVar7;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f115 = 0;
                    w = new W(f115, f115, f115, f115);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                    int i3111111 = i21;
                    if (zF) {
                        Y y1114 = i.f9103a;
                        a aVar1116 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1116);
                        objJ = aVar1116;
                    } else {
                        Y y1115 = i.f9103a;
                        a aVar1117 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1117);
                        objJ = aVar1117;
                    }
                    c0691n2.q(false);
                    i21 = i3111111 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            } else {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f116 = 0;
                    w = new W(f116, f116, f116, f116);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                        Y y1116 = i.f9103a;
                        a aVar1118 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1118);
                        objJ = aVar1118;
                    } else {
                        Y y1117 = i.f9103a;
                        a aVar1119 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1119);
                        objJ = aVar1119;
                    }
                    c0691n2.q(false);
                    i21 = i3111112 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            }
            c0691n2.r();
            int i3111113 = i21;
            U u16 = w;
            boolean z112 = z10;
            androidx.compose.ui.p pVar112 = pVar3;
            int i3111114 = i10;
            int i3111115 = i3111114 >> 6;
            int i3111116 = ((i3111114 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i3111115 & 458752) | (i3111115 & 3670016);
            int i3111117 = i3111114 << 9;
            i23 = iV;
            p051dc.p pVar113 = pVar7;
            function1 = function2;
            androidx.compose.ui.input.nestedscroll.a aVar11110 = aVar3;
            c0691n = c0691n2;
            b.a(pVar112, oVar, u16, z112, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar11110, function1, androidx.compose.ui.b.f11026m, dVar2, pVar113, c0691n, i3111116 | (i3111117 & 29360128) | (i3111117 & 234881024) | ((i3111114 << 18) & 1879048192), ((i3111114 >> 9) & 7168) | ((i3111113 << 3) & 112) | 392 | ((i3111113 << 6) & 57344), 0);
            pVar7 = pVar113;
            fVar3 = fVar2;
            aVar = aVar11110;
            z11 = z112;
            z12 = z13;
            f10 = f11;
            u3 = u16;
            cVar = cVarA;
            i24 = i26;
            dVar = dVar2;
            pVar4 = pVar112;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i27 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.f(dVar2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            if ((iV & 29360128) != 0) {
                if ((i27 & 128) == 0) {
                    i25 = 4194304;
                } else {
                    i25 = 4194304;
                }
                i10 |= i25;
            }
            i14 = i27 & 256;
            if (i14 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z13)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                }
                i16 = i27 & 512;
                if (i16 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.g(z14)) {
                            i17 = 536870912;
                        } else {
                            i17 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i18 = i27 & 1024;
                    if (i18 != 0) {
                        i19 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                    } else {
                        i19 = iV2;
                    }
                    i20 = i27 & 2048;
                    if (i20 != 0) {
                        i19 |= 16;
                    }
                    i21 = i19;
                    if ((i27 & 4096) != 0) {
                        i21 |= 384;
                    } else if ((iV2 & 896) == 0) {
                        i21 |= c0691n2.h(pVar7) ? 256 : 128;
                        pVar7 = pVar7;
                    }
                    if (i20 == 2048) {
                        i22 = i20;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                        }
                    }
                    i22 = i20;
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f117 = 0;
                            w = new W(f117, f117, f117, f117);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                            int i3111118 = i21;
                            if (zF) {
                                Y y1118 = i.f9103a;
                                a aVar11111 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar11111);
                                objJ = aVar11111;
                            } else {
                                Y y1119 = i.f9103a;
                                a aVar11112 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar11112);
                                objJ = aVar11112;
                            }
                            c0691n2.q(false);
                            i21 = i3111118 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    } else {
                        if (i28 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i29 != 0) {
                            float f118 = 0;
                            w = new W(f118, f118, f118, f118);
                        } else {
                            w = u5;
                        }
                        if (i30 != 0) {
                            fVar = e.f9097a;
                        } else {
                            fVar = fVar4;
                        }
                        if (i31 != 0) {
                            i26 = 0;
                        }
                        fVar2 = fVar;
                        if (i32 != 0) {
                            f11 = 0;
                        }
                        if (i12 != 0) {
                            dVar2 = androidx.compose.ui.b.j;
                        }
                        if ((i27 & 128) != 0) {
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
                                Y y11110 = i.f9103a;
                                a aVar11113 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar11113);
                                objJ = aVar11113;
                            } else {
                                Y y11111 = i.f9103a;
                                a aVar11114 = new a(oVar, Orientation.Horizontal);
                                c0691n2.d0(aVar11114);
                                objJ = aVar11114;
                            }
                            c0691n2.q(false);
                            i21 = i3111119 & (-113);
                            z10 = z14;
                            aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                        } else {
                            z10 = z14;
                        }
                        pVar3 = pVar2;
                    }
                    c0691n2.r();
                    int i31111110 = i21;
                    U u17 = w;
                    boolean z113 = z10;
                    androidx.compose.ui.p pVar114 = pVar3;
                    int i31111111 = i10;
                    int i31111112 = i31111111 >> 6;
                    int i31111113 = ((i31111111 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i31111112 & 458752) | (i31111112 & 3670016);
                    int i31111114 = i31111111 << 9;
                    i23 = iV;
                    p051dc.p pVar115 = pVar7;
                    function1 = function2;
                    androidx.compose.ui.input.nestedscroll.a aVar11115 = aVar3;
                    c0691n = c0691n2;
                    b.a(pVar114, oVar, u17, z113, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar11115, function1, androidx.compose.ui.b.f11026m, dVar2, pVar115, c0691n, i31111113 | (i31111114 & 29360128) | (i31111114 & 234881024) | ((i31111111 << 18) & 1879048192), ((i31111111 >> 9) & 7168) | ((i31111110 << 3) & 112) | 392 | ((i31111110 << 6) & 57344), 0);
                    pVar7 = pVar115;
                    fVar3 = fVar2;
                    aVar = aVar11115;
                    z11 = z113;
                    z12 = z13;
                    f10 = f11;
                    u3 = u17;
                    cVar = cVarA;
                    i24 = i26;
                    dVar = dVar2;
                    pVar4 = pVar114;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i17 = 805306368;
                i10 |= i17;
                i18 = i27 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i27 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i27 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar7) ? 256 : 128;
                    pVar7 = pVar7;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f119 = 0;
                        w = new W(f119, f119, f119, f119);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                        int i31111115 = i21;
                        if (zF) {
                            Y y11112 = i.f9103a;
                            a aVar11116 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar11116);
                            objJ = aVar11116;
                        } else {
                            Y y11113 = i.f9103a;
                            a aVar11117 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar11117);
                            objJ = aVar11117;
                        }
                        c0691n2.q(false);
                        i21 = i31111115 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                } else {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f1110 = 0;
                        w = new W(f1110, f1110, f1110, f1110);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                            Y y11114 = i.f9103a;
                            a aVar11118 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar11118);
                            objJ = aVar11118;
                        } else {
                            Y y11115 = i.f9103a;
                            a aVar11119 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar11119);
                            objJ = aVar11119;
                        }
                        c0691n2.q(false);
                        i21 = i31111116 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                }
                c0691n2.r();
                int i31111117 = i21;
                U u18 = w;
                boolean z114 = z10;
                androidx.compose.ui.p pVar116 = pVar3;
                int i31111118 = i10;
                int i31111119 = i31111118 >> 6;
                int i311111110 = ((i31111118 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i31111119 & 458752) | (i31111119 & 3670016);
                int i311111111 = i31111118 << 9;
                i23 = iV;
                p051dc.p pVar117 = pVar7;
                function1 = function2;
                androidx.compose.ui.input.nestedscroll.a aVar111110 = aVar3;
                c0691n = c0691n2;
                b.a(pVar116, oVar, u18, z114, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar111110, function1, androidx.compose.ui.b.f11026m, dVar2, pVar117, c0691n, i311111110 | (i311111111 & 29360128) | (i311111111 & 234881024) | ((i31111118 << 18) & 1879048192), ((i31111118 >> 9) & 7168) | ((i31111117 << 3) & 112) | 392 | ((i31111117 << 6) & 57344), 0);
                pVar7 = pVar117;
                fVar3 = fVar2;
                aVar = aVar111110;
                z11 = z114;
                z12 = z13;
                f10 = f11;
                u3 = u18;
                cVar = cVarA;
                i24 = i26;
                dVar = dVar2;
                pVar4 = pVar116;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i15 = 100663296;
            i10 |= i15;
            i16 = i27 & 512;
            if (i16 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.g(z14)) {
                        i17 = 536870912;
                    } else {
                        i17 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i18 = i27 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i27 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i27 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar7) ? 256 : 128;
                    pVar7 = pVar7;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f1111 = 0;
                        w = new W(f1111, f1111, f1111, f1111);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                        int i311111112 = i21;
                        if (zF) {
                            Y y11116 = i.f9103a;
                            a aVar111111 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar111111);
                            objJ = aVar111111;
                        } else {
                            Y y11117 = i.f9103a;
                            a aVar111112 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar111112);
                            objJ = aVar111112;
                        }
                        c0691n2.q(false);
                        i21 = i311111112 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                } else {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f1112 = 0;
                        w = new W(f1112, f1112, f1112, f1112);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                            Y y11118 = i.f9103a;
                            a aVar111113 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar111113);
                            objJ = aVar111113;
                        } else {
                            Y y11119 = i.f9103a;
                            a aVar111114 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar111114);
                            objJ = aVar111114;
                        }
                        c0691n2.q(false);
                        i21 = i311111113 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                }
                c0691n2.r();
                int i311111114 = i21;
                U u19 = w;
                boolean z115 = z10;
                androidx.compose.ui.p pVar118 = pVar3;
                int i311111115 = i10;
                int i311111116 = i311111115 >> 6;
                int i311111117 = ((i311111115 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i311111116 & 458752) | (i311111116 & 3670016);
                int i311111118 = i311111115 << 9;
                i23 = iV;
                p051dc.p pVar119 = pVar7;
                function1 = function2;
                androidx.compose.ui.input.nestedscroll.a aVar111115 = aVar3;
                c0691n = c0691n2;
                b.a(pVar118, oVar, u19, z115, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar111115, function1, androidx.compose.ui.b.f11026m, dVar2, pVar119, c0691n, i311111117 | (i311111118 & 29360128) | (i311111118 & 234881024) | ((i311111115 << 18) & 1879048192), ((i311111115 >> 9) & 7168) | ((i311111114 << 3) & 112) | 392 | ((i311111114 << 6) & 57344), 0);
                pVar7 = pVar119;
                fVar3 = fVar2;
                aVar = aVar111115;
                z11 = z115;
                z12 = z13;
                f10 = f11;
                u3 = u19;
                cVar = cVarA;
                i24 = i26;
                dVar = dVar2;
                pVar4 = pVar118;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i17 = 805306368;
            i10 |= i17;
            i18 = i27 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i27 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i27 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar7) ? 256 : 128;
                pVar7 = pVar7;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f1113 = 0;
                    w = new W(f1113, f1113, f1113, f1113);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                    int i311111119 = i21;
                    if (zF) {
                        Y y111110 = i.f9103a;
                        a aVar111116 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar111116);
                        objJ = aVar111116;
                    } else {
                        Y y111111 = i.f9103a;
                        a aVar111117 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar111117);
                        objJ = aVar111117;
                    }
                    c0691n2.q(false);
                    i21 = i311111119 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            } else {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f1114 = 0;
                    w = new W(f1114, f1114, f1114, f1114);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                        Y y111112 = i.f9103a;
                        a aVar111118 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar111118);
                        objJ = aVar111118;
                    } else {
                        Y y111113 = i.f9103a;
                        a aVar111119 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar111119);
                        objJ = aVar111119;
                    }
                    c0691n2.q(false);
                    i21 = i3111111110 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            }
            c0691n2.r();
            int i3111111111 = i21;
            U u110 = w;
            boolean z116 = z10;
            androidx.compose.ui.p pVar1110 = pVar3;
            int i3111111112 = i10;
            int i3111111113 = i3111111112 >> 6;
            int i3111111114 = ((i3111111112 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i3111111113 & 458752) | (i3111111113 & 3670016);
            int i3111111115 = i3111111112 << 9;
            i23 = iV;
            p051dc.p pVar1111 = pVar7;
            function1 = function2;
            androidx.compose.ui.input.nestedscroll.a aVar1111110 = aVar3;
            c0691n = c0691n2;
            b.a(pVar1110, oVar, u110, z116, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar1111110, function1, androidx.compose.ui.b.f11026m, dVar2, pVar1111, c0691n, i3111111114 | (i3111111115 & 29360128) | (i3111111115 & 234881024) | ((i3111111112 << 18) & 1879048192), ((i3111111112 >> 9) & 7168) | ((i3111111111 << 3) & 112) | 392 | ((i3111111111 << 6) & 57344), 0);
            pVar7 = pVar1111;
            fVar3 = fVar2;
            aVar = aVar1111110;
            z11 = z116;
            z12 = z13;
            f10 = f11;
            u3 = u110;
            cVar = cVarA;
            i24 = i26;
            dVar = dVar2;
            pVar4 = pVar1110;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        if ((iV & 29360128) != 0) {
            if ((i27 & 128) == 0) {
                i25 = 4194304;
            } else {
                i25 = 4194304;
            }
            i10 |= i25;
        }
        i14 = i27 & 256;
        if (i14 != 0) {
            if ((iV & 234881024) == 0) {
                if (c0691n2.g(z13)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
            }
            i16 = i27 & 512;
            if (i16 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.g(z14)) {
                        i17 = 536870912;
                    } else {
                        i17 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i18 = i27 & 1024;
                if (i18 != 0) {
                    i19 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
                } else {
                    i19 = iV2;
                }
                i20 = i27 & 2048;
                if (i20 != 0) {
                    i19 |= 16;
                }
                i21 = i19;
                if ((i27 & 4096) != 0) {
                    i21 |= 384;
                } else if ((iV2 & 896) == 0) {
                    i21 |= c0691n2.h(pVar7) ? 256 : 128;
                    pVar7 = pVar7;
                }
                if (i20 == 2048) {
                    i22 = i20;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                    }
                }
                i22 = i20;
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f1115 = 0;
                        w = new W(f1115, f1115, f1115, f1115);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                        int i3111111116 = i21;
                        if (zF) {
                            Y y111114 = i.f9103a;
                            a aVar1111111 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1111111);
                            objJ = aVar1111111;
                        } else {
                            Y y111115 = i.f9103a;
                            a aVar1111112 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1111112);
                            objJ = aVar1111112;
                        }
                        c0691n2.q(false);
                        i21 = i3111111116 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                } else {
                    if (i28 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i29 != 0) {
                        float f1116 = 0;
                        w = new W(f1116, f1116, f1116, f1116);
                    } else {
                        w = u5;
                    }
                    if (i30 != 0) {
                        fVar = e.f9097a;
                    } else {
                        fVar = fVar4;
                    }
                    if (i31 != 0) {
                        i26 = 0;
                    }
                    fVar2 = fVar;
                    if (i32 != 0) {
                        f11 = 0;
                    }
                    if (i12 != 0) {
                        dVar2 = androidx.compose.ui.b.j;
                    }
                    if ((i27 & 128) != 0) {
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
                            Y y111116 = i.f9103a;
                            a aVar1111113 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1111113);
                            objJ = aVar1111113;
                        } else {
                            Y y111117 = i.f9103a;
                            a aVar1111114 = new a(oVar, Orientation.Horizontal);
                            c0691n2.d0(aVar1111114);
                            objJ = aVar1111114;
                        }
                        c0691n2.q(false);
                        i21 = i3111111117 & (-113);
                        z10 = z14;
                        aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                    } else {
                        z10 = z14;
                    }
                    pVar3 = pVar2;
                }
                c0691n2.r();
                int i3111111118 = i21;
                U u111 = w;
                boolean z117 = z10;
                androidx.compose.ui.p pVar1112 = pVar3;
                int i3111111119 = i10;
                int i31111111110 = i3111111119 >> 6;
                int i31111111111 = ((i3111111119 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i31111111110 & 458752) | (i31111111110 & 3670016);
                int i31111111112 = i3111111119 << 9;
                i23 = iV;
                p051dc.p pVar1113 = pVar7;
                function1 = function2;
                androidx.compose.ui.input.nestedscroll.a aVar1111115 = aVar3;
                c0691n = c0691n2;
                b.a(pVar1112, oVar, u111, z117, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar1111115, function1, androidx.compose.ui.b.f11026m, dVar2, pVar1113, c0691n, i31111111111 | (i31111111112 & 29360128) | (i31111111112 & 234881024) | ((i3111111119 << 18) & 1879048192), ((i3111111119 >> 9) & 7168) | ((i3111111118 << 3) & 112) | 392 | ((i3111111118 << 6) & 57344), 0);
                pVar7 = pVar1113;
                fVar3 = fVar2;
                aVar = aVar1111115;
                z11 = z117;
                z12 = z13;
                f10 = f11;
                u3 = u111;
                cVar = cVarA;
                i24 = i26;
                dVar = dVar2;
                pVar4 = pVar1112;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i17 = 805306368;
            i10 |= i17;
            i18 = i27 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i27 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i27 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar7) ? 256 : 128;
                pVar7 = pVar7;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f1117 = 0;
                    w = new W(f1117, f1117, f1117, f1117);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                    int i31111111113 = i21;
                    if (zF) {
                        Y y111118 = i.f9103a;
                        a aVar1111116 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1111116);
                        objJ = aVar1111116;
                    } else {
                        Y y111119 = i.f9103a;
                        a aVar1111117 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1111117);
                        objJ = aVar1111117;
                    }
                    c0691n2.q(false);
                    i21 = i31111111113 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            } else {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f1118 = 0;
                    w = new W(f1118, f1118, f1118, f1118);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                        Y y1111110 = i.f9103a;
                        a aVar1111118 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1111118);
                        objJ = aVar1111118;
                    } else {
                        Y y1111111 = i.f9103a;
                        a aVar1111119 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar1111119);
                        objJ = aVar1111119;
                    }
                    c0691n2.q(false);
                    i21 = i31111111114 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            }
            c0691n2.r();
            int i31111111115 = i21;
            U u112 = w;
            boolean z118 = z10;
            androidx.compose.ui.p pVar1114 = pVar3;
            int i31111111116 = i10;
            int i31111111117 = i31111111116 >> 6;
            int i31111111118 = ((i31111111116 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i31111111117 & 458752) | (i31111111117 & 3670016);
            int i31111111119 = i31111111116 << 9;
            i23 = iV;
            p051dc.p pVar1115 = pVar7;
            function1 = function2;
            androidx.compose.ui.input.nestedscroll.a aVar11111110 = aVar3;
            c0691n = c0691n2;
            b.a(pVar1114, oVar, u112, z118, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar11111110, function1, androidx.compose.ui.b.f11026m, dVar2, pVar1115, c0691n, i31111111118 | (i31111111119 & 29360128) | (i31111111119 & 234881024) | ((i31111111116 << 18) & 1879048192), ((i31111111116 >> 9) & 7168) | ((i31111111115 << 3) & 112) | 392 | ((i31111111115 << 6) & 57344), 0);
            pVar7 = pVar1115;
            fVar3 = fVar2;
            aVar = aVar11111110;
            z11 = z118;
            z12 = z13;
            f10 = f11;
            u3 = u112;
            cVar = cVarA;
            i24 = i26;
            dVar = dVar2;
            pVar4 = pVar1114;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
            }
        }
        i15 = 100663296;
        i10 |= i15;
        i16 = i27 & 512;
        if (i16 != 0) {
            if ((iV & 1879048192) == 0) {
                if (c0691n2.g(z14)) {
                    i17 = 536870912;
                } else {
                    i17 = ClientDefaults.MAX_MSG_SIZE;
                }
            }
            i18 = i27 & 1024;
            if (i18 != 0) {
                i19 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
            } else {
                i19 = iV2;
            }
            i20 = i27 & 2048;
            if (i20 != 0) {
                i19 |= 16;
            }
            i21 = i19;
            if ((i27 & 4096) != 0) {
                i21 |= 384;
            } else if ((iV2 & 896) == 0) {
                i21 |= c0691n2.h(pVar7) ? 256 : 128;
                pVar7 = pVar7;
            }
            if (i20 == 2048) {
                i22 = i20;
                if ((1533916891 & i10) != 306783378) {
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
                }
            }
            i22 = i20;
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f1119 = 0;
                    w = new W(f1119, f1119, f1119, f1119);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                    int i311111111110 = i21;
                    if (zF) {
                        Y y1111112 = i.f9103a;
                        a aVar11111111 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar11111111);
                        objJ = aVar11111111;
                    } else {
                        Y y1111113 = i.f9103a;
                        a aVar11111112 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar11111112);
                        objJ = aVar11111112;
                    }
                    c0691n2.q(false);
                    i21 = i311111111110 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            } else {
                if (i28 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i29 != 0) {
                    float f11110 = 0;
                    w = new W(f11110, f11110, f11110, f11110);
                } else {
                    w = u5;
                }
                if (i30 != 0) {
                    fVar = e.f9097a;
                } else {
                    fVar = fVar4;
                }
                if (i31 != 0) {
                    i26 = 0;
                }
                fVar2 = fVar;
                if (i32 != 0) {
                    f11 = 0;
                }
                if (i12 != 0) {
                    dVar2 = androidx.compose.ui.b.j;
                }
                if ((i27 & 128) != 0) {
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
                        Y y1111114 = i.f9103a;
                        a aVar11111113 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar11111113);
                        objJ = aVar11111113;
                    } else {
                        Y y1111115 = i.f9103a;
                        a aVar11111114 = new a(oVar, Orientation.Horizontal);
                        c0691n2.d0(aVar11111114);
                        objJ = aVar11111114;
                    }
                    c0691n2.q(false);
                    i21 = i311111111111 & (-113);
                    z10 = z14;
                    aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
                } else {
                    z10 = z14;
                }
                pVar3 = pVar2;
            }
            c0691n2.r();
            int i311111111112 = i21;
            U u113 = w;
            boolean z119 = z10;
            androidx.compose.ui.p pVar1116 = pVar3;
            int i311111111113 = i10;
            int i311111111114 = i311111111113 >> 6;
            int i311111111115 = ((i311111111113 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i311111111114 & 458752) | (i311111111114 & 3670016);
            int i311111111116 = i311111111113 << 9;
            i23 = iV;
            p051dc.p pVar1117 = pVar7;
            function1 = function2;
            androidx.compose.ui.input.nestedscroll.a aVar11111115 = aVar3;
            c0691n = c0691n2;
            b.a(pVar1116, oVar, u113, z119, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar11111115, function1, androidx.compose.ui.b.f11026m, dVar2, pVar1117, c0691n, i311111111115 | (i311111111116 & 29360128) | (i311111111116 & 234881024) | ((i311111111113 << 18) & 1879048192), ((i311111111113 >> 9) & 7168) | ((i311111111112 << 3) & 112) | 392 | ((i311111111112 << 6) & 57344), 0);
            pVar7 = pVar1117;
            fVar3 = fVar2;
            aVar = aVar11111115;
            z11 = z119;
            z12 = z13;
            f10 = f11;
            u3 = u113;
            cVar = cVarA;
            i24 = i26;
            dVar = dVar2;
            pVar4 = pVar1116;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
            }
        }
        i17 = 805306368;
        i10 |= i17;
        i18 = i27 & 1024;
        if (i18 != 0) {
            i19 = iV2 | 6;
        } else if ((iV2 & 14) == 0) {
            i19 = iV2 | (c0691n2.h(function2) ? 4 : 2);
        } else {
            i19 = iV2;
        }
        i20 = i27 & 2048;
        if (i20 != 0) {
            i19 |= 16;
        }
        i21 = i19;
        if ((i27 & 4096) != 0) {
            i21 |= 384;
        } else if ((iV2 & 896) == 0) {
            i21 |= c0691n2.h(pVar7) ? 256 : 128;
            pVar7 = pVar7;
        }
        if (i20 == 2048) {
            i22 = i20;
            if ((1533916891 & i10) != 306783378) {
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
            }
        }
        i22 = i20;
        c0691n2.P();
        if ((iV & 1) != 0) {
            if (i28 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            } else {
                pVar2 = pVar;
            }
            if (i29 != 0) {
                float f11111 = 0;
                w = new W(f11111, f11111, f11111, f11111);
            } else {
                w = u5;
            }
            if (i30 != 0) {
                fVar = e.f9097a;
            } else {
                fVar = fVar4;
            }
            if (i31 != 0) {
                i26 = 0;
            }
            fVar2 = fVar;
            if (i32 != 0) {
                f11 = 0;
            }
            if (i12 != 0) {
                dVar2 = androidx.compose.ui.b.j;
            }
            if ((i27 & 128) != 0) {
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
                int i311111111117 = i21;
                if (zF) {
                    Y y1111116 = i.f9103a;
                    a aVar11111116 = new a(oVar, Orientation.Horizontal);
                    c0691n2.d0(aVar11111116);
                    objJ = aVar11111116;
                } else {
                    Y y1111117 = i.f9103a;
                    a aVar11111117 = new a(oVar, Orientation.Horizontal);
                    c0691n2.d0(aVar11111117);
                    objJ = aVar11111117;
                }
                c0691n2.q(false);
                i21 = i311111111117 & (-113);
                z10 = z14;
                aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
            } else {
                z10 = z14;
            }
            pVar3 = pVar2;
        } else {
            if (i28 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            } else {
                pVar2 = pVar;
            }
            if (i29 != 0) {
                float f11112 = 0;
                w = new W(f11112, f11112, f11112, f11112);
            } else {
                w = u5;
            }
            if (i30 != 0) {
                fVar = e.f9097a;
            } else {
                fVar = fVar4;
            }
            if (i31 != 0) {
                i26 = 0;
            }
            fVar2 = fVar;
            if (i32 != 0) {
                f11 = 0;
            }
            if (i12 != 0) {
                dVar2 = androidx.compose.ui.b.j;
            }
            if ((i27 & 128) != 0) {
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
                    Y y1111118 = i.f9103a;
                    a aVar11111118 = new a(oVar, Orientation.Horizontal);
                    c0691n2.d0(aVar11111118);
                    objJ = aVar11111118;
                } else {
                    Y y1111119 = i.f9103a;
                    a aVar11111119 = new a(oVar, Orientation.Horizontal);
                    c0691n2.d0(aVar11111119);
                    objJ = aVar11111119;
                }
                c0691n2.q(false);
                i21 = i311111111118 & (-113);
                z10 = z14;
                aVar3 = (androidx.compose.ui.input.nestedscroll.a) objJ;
            } else {
                z10 = z14;
            }
            pVar3 = pVar2;
        }
        c0691n2.r();
        int i311111111119 = i21;
        U u114 = w;
        boolean z1110 = z10;
        androidx.compose.ui.p pVar1118 = pVar3;
        int i3111111111110 = i10;
        int i3111111111111 = i3111111111110 >> 6;
        int i3111111111112 = ((i3111111111110 >> 18) & 7168) | ((i10 >> 3) & 14) | 24576 | ((i10 << 3) & 112) | (i10 & 896) | (i3111111111111 & 458752) | (i3111111111111 & 3670016);
        int i3111111111113 = i3111111111110 << 9;
        i23 = iV;
        p051dc.p pVar1119 = pVar7;
        function1 = function2;
        androidx.compose.ui.input.nestedscroll.a aVar111111110 = aVar3;
        c0691n = c0691n2;
        b.a(pVar1118, oVar, u114, z1110, Orientation.Horizontal, cVarA, z13, i26, f11, fVar2, aVar111111110, function1, androidx.compose.ui.b.f11026m, dVar2, pVar1119, c0691n, i3111111111112 | (i3111111111113 & 29360128) | (i3111111111113 & 234881024) | ((i3111111111110 << 18) & 1879048192), ((i3111111111110 >> 9) & 7168) | ((i311111111119 << 3) & 112) | 392 | ((i311111111119 << 6) & 57344), 0);
        pVar7 = pVar1119;
        fVar3 = fVar2;
        aVar = aVar111111110;
        z11 = z1110;
        z12 = z13;
        f10 = f11;
        u3 = u114;
        cVar = cVarA;
        i24 = i26;
        dVar = dVar2;
        pVar4 = pVar1118;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new PagerKt$HorizontalPager$2(oVar, pVar4, u3, fVar3, i24, f10, dVar, cVar, z12, z11, function1, aVar, pVar7, i23, iV2, i27);
        }
    }
}
