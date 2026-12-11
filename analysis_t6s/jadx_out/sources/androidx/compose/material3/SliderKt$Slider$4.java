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
final class SliderKt$Slider$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ P2 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onValueChange;
    final /* synthetic */ p051dc.a $onValueChangeFinished;
    final /* synthetic */ int $steps;
    final /* synthetic */ float $value;
    final /* synthetic */ p119ic.f $valueRange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$4(float f10, Function1 function1, androidx.compose.ui.p pVar, boolean z10, p119ic.f fVar, int i3, p051dc.a aVar, P2 p3, androidx.compose.foundation.interaction.m mVar, int i10, int i11) {
        super(2);
        this.$value = f10;
        this.$onValueChange = function1;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$valueRange = fVar;
        this.$steps = i3;
        this.$onValueChangeFinished = aVar;
        this.$colors = p3;
        this.$interactionSource = mVar;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.compose.material3.SliderKt$Slider$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.compose.material3.SliderKt$Slider$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        C0691n c0691n;
        float f10;
        P2 p3;
        androidx.compose.foundation.interaction.m mVar;
        int i12;
        p119ic.f fVar;
        p051dc.a aVar;
        float f11 = this.$value;
        Function1 function1 = this.$onValueChange;
        androidx.compose.ui.p pVar = this.$modifier;
        final boolean z10 = this.$enabled;
        p119ic.f eVar = this.$valueRange;
        int i13 = this.$steps;
        p051dc.a aVar2 = this.$onValueChangeFinished;
        P2 p2E = this.$colors;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        float f12 = R2.f10000b;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-202044027);
        if ((i14 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.c(f11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i14 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function1) ? 32 : 16;
        }
        int i15 = i14 & 4;
        if (i15 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar) ? 256 : 128;
        }
        int i16 = i14 & 8;
        if (i16 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z10) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i14 & 16) == 0 && c0691n2.f(eVar)) ? 16384 : 8192;
        }
        int i17 = i14 & 32;
        int i18 = 196608;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 196608) == 0) {
            i18 = c0691n2.d(i13) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i18;
        }
        int i19 = i14 & 64;
        int i20 = 1572864;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 1572864) == 0) {
            i20 = c0691n2.h(aVar2) ? 1048576 : 524288;
            i10 |= i20;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i14 & 128) == 0 && c0691n2.f(p2E)) ? 8388608 : 4194304;
        }
        int i21 = i14 & 256;
        int i22 = 100663296;
        if (i21 != 0) {
            i10 |= i22;
        } else if ((iV & 100663296) == 0) {
            i22 = c0691n2.f(mVar2) ? 67108864 : 33554432;
            i10 |= i22;
        }
        if ((i10 & 38347923) == 38347922 && c0691n2.z()) {
            c0691n2.N();
            i11 = iV;
            c0691n = c0691n2;
            f10 = f11;
            mVar = mVar2;
            p3 = p2E;
            aVar = aVar2;
            i12 = i13;
            fVar = eVar;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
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
                    p2E = Q2.e(c0691n2);
                    i10 = (-29360129) & i10;
                }
                if (i21 != 0) {
                    c0691n2.U(-1537043190);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
            } else {
                c0691n2.N();
                if ((i14 & 16) != 0) {
                    i10 &= -57345;
                }
                if ((i14 & 128) != 0) {
                    i10 &= -29360129;
                }
            }
            final P2 p10 = p2E;
            int i23 = i13;
            p119ic.f fVar2 = eVar;
            p051dc.a aVar3 = aVar2;
            final androidx.compose.foundation.interaction.m mVar3 = mVar2;
            c0691n2.r();
            int i24 = i10 >> 6;
            i11 = iV;
            c0691n = c0691n2;
            f10 = f11;
            R2.d(f10, function1, pVar, z10, aVar3, p10, mVar3, i23, androidx.compose.runtime.internal.b.b(c0691n2, 308249025, new p051dc.o() { // from class: androidx.compose.material3.SliderKt$Slider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((U2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(U2 u3, InterfaceC0683j interfaceC0683j2, int i25) {
                    if ((i25 & 17) == 16) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    Q2.f9995a.a(mVar3, null, p10, z10, 0L, interfaceC0683j2, 196608, 18);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n2, -1843234110, new p051dc.o() { // from class: androidx.compose.material3.SliderKt$Slider$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((U2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(U2 u3, InterfaceC0683j interfaceC0683j2, int i25) {
                    if ((i25 & 6) == 0) {
                        i25 |= ((C0691n) interfaceC0683j2).f(u3) ? 4 : 2;
                    }
                    if ((i25 & 19) == 18) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    Q2.f9995a.c(u3, null, p10, z10, interfaceC0683j2, (i25 & 14) | 24576, 2);
                }
            }), fVar2, c0691n, (i10 & 14) | 905969664 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i24 & 57344) | (i24 & 458752) | (i24 & 3670016) | ((i10 << 6) & 29360128), (i10 >> 12) & 14, 0);
            p3 = p10;
            mVar = mVar3;
            i12 = i23;
            fVar = fVar2;
            aVar = aVar3;
        }
        boolean z11 = z10;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SliderKt$Slider$4(f10, function1, pVar2, z11, fVar, i12, aVar, p3, mVar, i11, i14);
        }
    }
}
