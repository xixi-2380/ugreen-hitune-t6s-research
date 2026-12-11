package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0375c;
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
final class TabRowKt$PrimaryScrollableTabRow$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2 $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ p051dc.o $indicator;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.foundation.k0 $scrollState;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ Function2 $tabs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$PrimaryScrollableTabRow$2(int i3, androidx.compose.ui.p pVar, androidx.compose.foundation.k0 k0Var, long j, long j2, float f10, p051dc.o oVar, Function2 function2, Function2 function3, int i10, int i11) {
        super(2);
        this.$selectedTabIndex = i3;
        this.$modifier = pVar;
        this.$scrollState = k0Var;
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

    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.material3.TabRowKt$PrimaryScrollableTabRow$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        androidx.compose.foundation.k0 k0Var;
        p051dc.o oVar;
        Function2 function2;
        int i11;
        p051dc.o oVar2;
        C0691n c0691n;
        float f10;
        long j;
        long j2;
        androidx.compose.foundation.k0 k0Var2;
        Function2 function3;
        final int i12 = this.$selectedTabIndex;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.foundation.k0 k0VarM = this.$scrollState;
        long jC = this.$containerColor;
        long jD = this.$contentColor;
        float f11 = this.$edgePadding;
        p051dc.o oVarB = this.$indicator;
        Function2 function4 = this.$divider;
        Function2 function5 = this.$tabs;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f12 = AbstractC0620q3.f10428a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1763241113);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.d(i12) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i14 = i13 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar2) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i13 & 4) == 0 && c0691n2.f(k0VarM)) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i13 & 8) == 0 && c0691n2.e(jC)) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i13 & 16) == 0 && c0691n2.e(jD)) ? 16384 : 8192;
        }
        int i15 = i13 & 32;
        int i16 = 196608;
        if (i15 != 0) {
            i10 |= i16;
        } else if ((iV & 196608) == 0) {
            i16 = c0691n2.c(f11) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i16;
        }
        int i17 = i13 & 64;
        int i18 = 1572864;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 1572864) == 0) {
            i18 = c0691n2.h(oVarB) ? 1048576 : 524288;
            i10 |= i18;
        }
        int i19 = i13 & 128;
        int i20 = 12582912;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 12582912) == 0) {
            i20 = c0691n2.h(function4) ? 8388608 : 4194304;
            i10 |= i20;
        }
        if ((i13 & 256) != 0) {
            i10 |= 100663296;
        } else if ((iV & 100663296) == 0) {
            i10 |= c0691n2.h(function5) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            i11 = i13;
            c0691n = c0691n2;
            function3 = function4;
            oVar2 = oVarB;
            f10 = f11;
            j = jD;
            j2 = jC;
            k0Var2 = k0VarM;
            pVar = pVar2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar3 = i14 != 0 ? androidx.compose.ui.m.f11532a : pVar2;
                if ((i13 & 4) != 0) {
                    k0VarM = AbstractC0446i.m(c0691n2);
                    i10 &= -897;
                }
                if ((i13 & 8) != 0) {
                    C0610o3 c0610o3 = C0610o3.f10385a;
                    jC = C0610o3.c(c0691n2);
                    i10 &= -7169;
                }
                if ((i13 & 16) != 0) {
                    C0610o3 c0610o4 = C0610o3.f10385a;
                    jD = C0610o3.d(c0691n2);
                    i10 = (-57345) & i10;
                }
                if (i15 != 0) {
                    f11 = C0610o3.f10386b;
                }
                if (i17 != 0) {
                    oVarB = androidx.compose.runtime.internal.b.b(c0691n2, 438091970, new p051dc.o() { // from class: androidx.compose.material3.TabRowKt$PrimaryScrollableTabRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        private static final float invoke$lambda$0(androidx.compose.runtime.Q0 q3) {
                            return ((T.e) q3.getValue()).f4783a;
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((List<C0605n3>) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(List<C0605n3> list, InterfaceC0683j interfaceC0683j2, int i21) {
                            if (i12 < list.size()) {
                                androidx.compose.runtime.Q0 q0A = AbstractC0375c.a(list.get(i12).c, null, interfaceC0683j2, 0, 14);
                                C0610o3 c0610o5 = C0610o3.f10385a;
                                C0605n3 c0605n3 = list.get(i12);
                                c0610o5.a(invoke$lambda$0(q0A), CropImageView.DEFAULT_ASPECT_RATIO, 196608, 28, 0L, interfaceC0683j2, androidx.compose.ui.a.b(androidx.compose.ui.m.f11532a, AbstractC0825p0.f11982a, new TabRowDefaults$tabIndicatorOffset$2(c0605n3)), null);
                            }
                        }
                    });
                }
                if (i19 != 0) {
                    function4 = AbstractC0631t0.f10496d;
                }
                androidx.compose.foundation.k0 k0Var3 = k0VarM;
                pVar = pVar3;
                k0Var = k0Var3;
                oVar = oVarB;
                function2 = function4;
            } else {
                c0691n2.N();
                if ((i13 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i13 & 8) != 0) {
                    i10 &= -7169;
                }
                if ((i13 & 16) != 0) {
                    i10 &= -57345;
                }
                oVar = oVarB;
                function2 = function4;
                k0Var = k0VarM;
                pVar = pVar2;
            }
            c0691n2.r();
            int i21 = i10 >> 3;
            i11 = i13;
            AbstractC0620q3.a(i12, oVar, pVar, jC, jD, f11, function2, function5, k0Var, c0691n2, ((i10 << 3) & 896) | (i10 & 14) | ((i10 >> 15) & 112) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (i21 & 3670016) | (i21 & 29360128) | ((i10 << 18) & 234881024), 0);
            oVar2 = oVar;
            c0691n = c0691n2;
            function5 = function5;
            Function2 function6 = function2;
            f10 = f11;
            j = jD;
            j2 = jC;
            k0Var2 = k0Var;
            function3 = function6;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TabRowKt$PrimaryScrollableTabRow$2(i12, pVar, k0Var2, j2, j, f10, oVar2, function3, function5, iV, i11);
        }
    }
}
