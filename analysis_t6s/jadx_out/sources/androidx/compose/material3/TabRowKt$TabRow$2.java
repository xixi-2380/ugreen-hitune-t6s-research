package androidx.compose.material3;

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
final class TabRowKt$TabRow$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2 $divider;
    final /* synthetic */ p051dc.o $indicator;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ Function2 $tabs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$TabRow$2(int i3, androidx.compose.ui.p pVar, long j, long j2, p051dc.o oVar, Function2 function2, Function2 function3, int i10, int i11) {
        super(2);
        this.$selectedTabIndex = i3;
        this.$modifier = pVar;
        this.$containerColor = j;
        this.$contentColor = j2;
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

    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.material3.TabRowKt$TabRow$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        p051dc.o oVar;
        Function2 function2;
        Function2 function3;
        C0691n c0691n;
        androidx.compose.ui.p pVar2;
        long j;
        long j2;
        p051dc.o oVar2;
        Function2 function4;
        final int i11 = this.$selectedTabIndex;
        androidx.compose.ui.p pVar3 = this.$modifier;
        long jC = this.$containerColor;
        long jD = this.$contentColor;
        p051dc.o oVarB = this.$indicator;
        Function2 function5 = this.$divider;
        Function2 function6 = this.$tabs;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f10 = AbstractC0620q3.f10428a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1199178586);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.d(i11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i12 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar3) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i12 & 4) == 0 && c0691n2.e(jC)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i12 & 8) == 0 && c0691n2.e(jD)) ? 2048 : 1024;
        }
        int i14 = i12 & 16;
        if (i14 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.h(oVarB) ? 16384 : 8192;
        }
        int i15 = i12 & 32;
        int i16 = 196608;
        if (i15 != 0) {
            i10 |= i16;
        } else if ((iV & 196608) == 0) {
            i16 = c0691n2.h(function5) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i16;
        }
        if ((i12 & 64) != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.h(function6) ? 1048576 : 524288;
        }
        if ((i10 & 599187) == 599186 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            function4 = function5;
            oVar2 = oVarB;
            j2 = jD;
            j = jC;
            pVar2 = pVar3;
            function3 = function6;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                pVar = i13 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if ((i12 & 4) != 0) {
                    C0610o3 c0610o3 = C0610o3.f10385a;
                    jC = C0610o3.c(c0691n2);
                    i10 &= -897;
                }
                if ((i12 & 8) != 0) {
                    C0610o3 c0610o4 = C0610o3.f10385a;
                    jD = C0610o3.d(c0691n2);
                    i10 &= -7169;
                }
                if (i14 != 0) {
                    oVarB = androidx.compose.runtime.internal.b.b(c0691n2, -2052073983, new p051dc.o() { // from class: androidx.compose.material3.TabRowKt$TabRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((List<C0605n3>) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(List<C0605n3> list, InterfaceC0683j interfaceC0683j2, int i17) {
                            if (i11 < list.size()) {
                                C0610o3 c0610o5 = C0610o3.f10385a;
                                C0605n3 c0605n3 = list.get(i11);
                                c0610o5.b(androidx.compose.ui.a.b(androidx.compose.ui.m.f11532a, AbstractC0825p0.f11982a, new TabRowDefaults$tabIndicatorOffset$2(c0605n3)), CropImageView.DEFAULT_ASPECT_RATIO, 0L, interfaceC0683j2, 3072, 6);
                            }
                        }
                    });
                }
                if (i15 != 0) {
                    function5 = AbstractC0631t0.c;
                }
                oVar = oVarB;
                function2 = function5;
            } else {
                c0691n2.N();
                if ((i12 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i12 & 8) != 0) {
                    i10 &= -7169;
                }
                oVar = oVarB;
                function2 = function5;
                pVar = pVar3;
            }
            c0691n2.r();
            function3 = function6;
            c0691n = c0691n2;
            androidx.compose.ui.p pVar4 = pVar;
            long j3 = jD;
            long j9 = jC;
            AbstractC0620q3.c(pVar4, j9, j3, oVar, function2, function3, c0691n, (i10 >> 3) & 524286);
            pVar2 = pVar4;
            j = j9;
            j2 = j3;
            oVar2 = oVar;
            function4 = function2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TabRowKt$TabRow$2(i11, pVar2, j, j2, oVar2, function4, function3, iV, i12);
        }
    }
}
