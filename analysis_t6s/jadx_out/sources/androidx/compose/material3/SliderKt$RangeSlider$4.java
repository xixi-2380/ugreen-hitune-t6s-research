package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SliderKt$RangeSlider$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ P2 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onValueChange;
    final /* synthetic */ p051dc.a $onValueChangeFinished;
    final /* synthetic */ int $steps;
    final /* synthetic */ p119ic.f $value;
    final /* synthetic */ p119ic.f $valueRange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSlider$4(p119ic.f fVar, Function1 function1, androidx.compose.ui.p pVar, boolean z10, p119ic.f fVar2, int i3, p051dc.a aVar, P2 p3, int i10, int i11) {
        super(2);
        this.$value = fVar;
        this.$onValueChange = function1;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$valueRange = fVar2;
        this.$steps = i3;
        this.$onValueChangeFinished = aVar;
        this.$colors = p3;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r15v7, types: [androidx.compose.material3.SliderKt$RangeSlider$3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.material3.SliderKt$RangeSlider$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.material3.SliderKt$RangeSlider$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        p119ic.f fVar;
        int i11;
        p051dc.a aVar;
        int i12;
        P2 p3;
        p119ic.f fVar2 = this.$value;
        Function1 function1 = this.$onValueChange;
        androidx.compose.ui.p pVar = this.$modifier;
        final boolean z10 = this.$enabled;
        p119ic.f eVar = this.$valueRange;
        int i13 = this.$steps;
        p051dc.a aVar2 = this.$onValueChangeFinished;
        P2 p2E = this.$colors;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        float f10 = R2.f10000b;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-743091416);
        if ((i14 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(fVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i14 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function1) ? 32 : 16;
        }
        int i15 = i14 & 4;
        if (i15 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar) ? 256 : 128;
        }
        int i16 = i14 & 8;
        if (i16 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.g(z10) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i14 & 16) == 0 && c0691n.f(eVar)) ? 16384 : 8192;
        }
        int i17 = i14 & 32;
        int i18 = 196608;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 196608) == 0) {
            i18 = c0691n.d(i13) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i18;
        }
        int i19 = i14 & 64;
        int i20 = 1572864;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 1572864) == 0) {
            i20 = c0691n.h(aVar2) ? 1048576 : 524288;
            i10 |= i20;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i14 & 128) == 0 && c0691n.f(p2E)) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n.z()) {
            c0691n.N();
            i11 = i14;
            fVar = fVar2;
            p3 = p2E;
            aVar = aVar2;
            i12 = i13;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i15 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i16 != 0) {
                    z10 = true;
                }
                if ((i14 & 16) != 0) {
                    eVar = new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                    i10 &= -57345;
                }
                if (i17 != 0) {
                    i13 = 0;
                }
                if (i19 != 0) {
                    aVar2 = null;
                }
                if ((i14 & 128) != 0) {
                    p2E = Q2.e(c0691n);
                    i10 &= -29360129;
                }
            } else {
                c0691n.N();
                if ((i14 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i14 & 128) != 0) {
                    i10 &= -29360129;
                }
            }
            int i21 = i13;
            p051dc.a aVar3 = aVar2;
            final P2 p10 = p2E;
            c0691n.r();
            c0691n.U(-223513570);
            Object objJ = c0691n.J();
            Object obj = C0681i.f10754a;
            if (objJ == obj) {
                objJ = androidx.appcompat.widget.d1.g(c0691n);
            }
            final androidx.compose.foundation.interaction.m mVar = (androidx.compose.foundation.interaction.m) objJ;
            Object objI = androidx.appcompat.widget.d1.i(-223513473, c0691n, false);
            if (objI == obj) {
                objI = androidx.appcompat.widget.d1.g(c0691n);
            }
            final androidx.compose.foundation.interaction.m mVar2 = (androidx.compose.foundation.interaction.m) objI;
            c0691n.q(false);
            fVar = fVar2;
            i11 = i14;
            R2.b(fVar, function1, pVar, z10, eVar, aVar3, null, mVar, mVar2, androidx.compose.runtime.internal.b.b(c0691n, -811582901, new p051dc.o() { // from class: androidx.compose.material3.SliderKt$RangeSlider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((C0619q2) obj2, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(C0619q2 c0619q2, InterfaceC0683j interfaceC0683j2, int i22) {
                    if ((i22 & 17) == 16) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    Q2.f9995a.a(mVar, null, p10, z10, 0L, interfaceC0683j2, 196614, 18);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n, -1832060001, new p051dc.o() { // from class: androidx.compose.material3.SliderKt$RangeSlider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((C0619q2) obj2, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(C0619q2 c0619q2, InterfaceC0683j interfaceC0683j2, int i22) {
                    if ((i22 & 17) == 16) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    Q2.f9995a.a(mVar2, null, p10, z10, 0L, interfaceC0683j2, 196614, 18);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n, 377064480, new p051dc.o() { // from class: androidx.compose.material3.SliderKt$RangeSlider$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((C0619q2) obj2, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(C0619q2 c0619q2, InterfaceC0683j interfaceC0683j2, int i22) {
                    if ((i22 & 6) == 0) {
                        i22 |= ((C0691n) interfaceC0683j2).f(c0619q2) ? 4 : 2;
                    }
                    if ((i22 & 19) == 18) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    Q2.f9995a.b(c0619q2, null, p10, z10, interfaceC0683j2, (i22 & 14) | 24576, 2);
                }
            }), i21, c0691n, ((i10 >> 3) & 458752) | (i10 & 896) | (i10 & 14) | 918552576 | (i10 & 112) | (i10 & 7168) | (57344 & i10), ((i10 >> 9) & 896) | 54, 64);
            aVar = aVar3;
            i12 = i21;
            p3 = p10;
        }
        p119ic.f fVar3 = eVar;
        boolean z11 = z10;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SliderKt$RangeSlider$4(fVar, function1, pVar2, z11, fVar3, i12, aVar, p3, iV, i11);
        }
    }
}
