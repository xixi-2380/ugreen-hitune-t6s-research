package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TabRowKt$ScrollableTabRow$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2 $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ p051dc.o $indicator;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ Function2 $tabs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRow$2(int i3, androidx.compose.ui.p pVar, long j, long j2, float f10, p051dc.o oVar, Function2 function2, Function2 function3, int i10, int i11) {
        super(2);
        this.$selectedTabIndex = i3;
        this.$modifier = pVar;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$edgePadding = f10;
        this.$indicator = oVar;
        this.$divider = function2;
        this.$tabs = function3;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [androidx.compose.material3.TabRowKt$ScrollableTabRow$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        androidx.compose.ui.p pVar;
        p051dc.o oVar;
        float f10;
        long j;
        long j2;
        int i12;
        int i13;
        Function2 function2;
        p051dc.o oVar2;
        final int i14 = this.$selectedTabIndex;
        androidx.compose.ui.p pVar2 = this.$modifier;
        long jC = this.$containerColor;
        long jD = this.$contentColor;
        float f11 = this.$edgePadding;
        p051dc.o oVarB = this.$indicator;
        Function2 function3 = this.$divider;
        Function2 function4 = this.$tabs;
        int iV = C0663c.V(this.$$changed | 1);
        int i15 = this.$$default;
        float f12 = AbstractC0620q3.f10428a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-497821003);
        if ((i15 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.d(i14) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i16 = i15 & 2;
        if (i16 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i15 & 4) == 0 && c0691n.e(jC)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i15 & 8) == 0 && c0691n.e(jD)) ? 2048 : 1024;
        }
        int i17 = i15 & 16;
        if (i17 != 0) {
            i10 |= 24576;
            i11 = i17;
        } else {
            i11 = i17;
            if ((iV & 24576) == 0) {
                i10 |= c0691n.c(f11) ? 16384 : 8192;
            }
        }
        int i18 = i15 & 32;
        int i19 = 196608;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 196608) == 0) {
            i19 = c0691n.h(oVarB) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i19;
        }
        int i20 = i15 & 64;
        int i21 = 1572864;
        if (i20 != 0) {
            i10 |= i21;
        } else if ((iV & 1572864) == 0) {
            i21 = c0691n.h(function3) ? 1048576 : 524288;
            i10 |= i21;
        }
        if ((i15 & 128) != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n.h(function4) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n.z()) {
            c0691n.N();
            i13 = i15;
            function2 = function3;
            oVar2 = oVarB;
            f10 = f11;
            j = jD;
            j2 = jC;
            pVar = pVar2;
            i12 = i14;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                androidx.compose.ui.p pVar3 = i16 != 0 ? androidx.compose.ui.m.f11532a : pVar2;
                if ((i15 & 4) != 0) {
                    C0610o3 c0610o3 = C0610o3.f10385a;
                    jC = C0610o3.c(c0691n);
                    i10 &= -897;
                }
                if ((i15 & 8) != 0) {
                    C0610o3 c0610o4 = C0610o3.f10385a;
                    jD = C0610o3.d(c0691n);
                    i10 &= -7169;
                }
                if (i11 != 0) {
                    f11 = C0610o3.f10386b;
                }
                if (i18 != 0) {
                    oVarB = androidx.compose.runtime.internal.b.b(c0691n, -913748678, new p051dc.o() { // from class: androidx.compose.material3.TabRowKt$ScrollableTabRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((List<C0605n3>) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(List<C0605n3> list, InterfaceC0683j interfaceC0683j2, int i22) {
                            C0610o3 c0610o5 = C0610o3.f10385a;
                            C0605n3 c0605n3 = list.get(i14);
                            c0610o5.b(androidx.compose.ui.a.b(androidx.compose.ui.m.f11532a, AbstractC0825p0.f11982a, new TabRowDefaults$tabIndicatorOffset$2(c0605n3)), CropImageView.DEFAULT_ASPECT_RATIO, 0L, interfaceC0683j2, 3072, 6);
                        }
                    });
                }
                if (i20 != 0) {
                    function3 = AbstractC0631t0.f10498f;
                }
                long j3 = jC;
                pVar = pVar3;
                oVar = oVarB;
                f10 = f11;
                j = jD;
                j2 = j3;
            } else {
                c0691n.N();
                if ((i15 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i15 & 8) != 0) {
                    i10 &= -7169;
                }
                oVar = oVarB;
                f10 = f11;
                j = jD;
                j2 = jC;
                pVar = pVar2;
            }
            c0691n.r();
            int i22 = i10 << 3;
            i12 = i14;
            int i23 = (i22 & 458752) | (i22 & 896) | (i10 & 14) | ((i10 >> 12) & 112) | (i22 & 7168) | (57344 & i22) | (3670016 & i10) | (29360128 & i10);
            i13 = i15;
            AbstractC0620q3.a(i12, oVar, pVar, j2, j, f10, function3, function4, AbstractC0446i.m(c0691n), c0691n, i23, 0);
            function2 = function3;
            oVar2 = oVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TabRowKt$ScrollableTabRow$2(i12, pVar, j2, j, f10, oVar2, function2, function4, iV, i13);
        }
    }
}
