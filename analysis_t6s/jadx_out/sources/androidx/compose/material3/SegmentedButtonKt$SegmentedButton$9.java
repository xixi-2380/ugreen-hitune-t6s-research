package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.C0491q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.layout.AbstractC0760q;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SegmentedButtonKt$SegmentedButton$9 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ C0650x2 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ N2 $this_SegmentedButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedButtonKt$SegmentedButton$9(N2 n6, boolean z10, p051dc.a aVar, androidx.compose.ui.graphics.W w, androidx.compose.ui.p pVar, boolean z11, C0650x2 c0650x2, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, Function2 function2, Function2 function3, int i3, int i10, int i11) {
        super(2);
        this.$this_SegmentedButton = n6;
        this.$selected = z10;
        this.$onClick = aVar;
        this.$shape = w;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$colors = c0650x2;
        this.$border = c0491q;
        this.$interactionSource = mVar;
        this.$icon = function2;
        this.$label = function3;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [androidx.compose.material3.SegmentedButtonKt$SegmentedButton$8, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        N2 n6;
        androidx.compose.ui.p pVar;
        C0650x2 c0650x2;
        final Function2 function2;
        long j;
        p051dc.a aVar;
        androidx.compose.ui.graphics.W w;
        long j2;
        long j3;
        long j9;
        Function2 function3;
        int i13;
        C0691n c0691n;
        C0650x2 c0650x3;
        Function2 function4;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar;
        boolean z10;
        androidx.compose.ui.p pVar2;
        N2 n8 = this.$this_SegmentedButton;
        final boolean z11 = this.$selected;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.graphics.W w3 = this.$shape;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z12 = this.$enabled;
        C0650x2 c0650x2C = this.$colors;
        C0491q c0491qA = this.$border;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        Function2 function2B = this.$icon;
        final Function2 function5 = this.$label;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i14 = this.$$default;
        float f10 = A2.f9785a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1016574361);
        if ((Integer.MIN_VALUE & i14) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(n8) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i14 & 1) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.g(z11) ? 32 : 16;
        }
        if ((i14 & 2) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.h(aVar2) ? 256 : 128;
        }
        if ((i14 & 4) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.f(w3) ? 2048 : 1024;
        }
        int i15 = i14 & 8;
        if (i15 != 0) {
            i10 |= 24576;
            i11 = i15;
        } else {
            i11 = i15;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.f(pVar3) ? 16384 : 8192;
            }
        }
        int i16 = i14 & 16;
        int i17 = 196608;
        if (i16 != 0) {
            i10 |= i17;
        } else if ((iV & 196608) == 0) {
            i17 = c0691n2.g(z12) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i17;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i14 & 32) == 0 && c0691n2.f(c0650x2C)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i14 & 64) == 0 && c0691n2.f(c0491qA)) ? 8388608 : 4194304;
        }
        int i18 = i14 & 128;
        int i19 = 100663296;
        if (i18 != 0) {
            i10 |= i19;
        } else if ((iV & 100663296) == 0) {
            i19 = c0691n2.f(mVar2) ? 67108864 : 33554432;
            i10 |= i19;
        }
        int i20 = i14 & 256;
        int i21 = 805306368;
        if (i20 != 0) {
            i10 |= i21;
        } else if ((iV & 805306368) == 0) {
            i21 = c0691n2.h(function2B) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i21;
        }
        if ((i14 & 512) != 0) {
            i12 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i12 = iV2 | (c0691n2.h(function5) ? 4 : 2);
        } else {
            i12 = iV2;
        }
        int i22 = i12;
        if ((i10 & 306783379) == 306783378 && (i22 & 3) == 2 && c0691n2.z()) {
            c0691n2.N();
            n6 = n8;
            function3 = function5;
            i13 = iV;
            c0691n = c0691n2;
            function4 = function2B;
            mVar = mVar2;
            c0491q = c0491qA;
            c0650x3 = c0650x2C;
            z10 = z12;
            pVar2 = pVar3;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i11 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i16 != 0) {
                    z12 = true;
                }
                if ((i14 & 32) != 0) {
                    C0658z2 c0658z2 = C0658z2.f10596a;
                    c0650x2C = C0658z2.c(c0691n2);
                    i10 &= -3670017;
                }
                if ((i14 & 64) != 0) {
                    C0658z2 c0658z3 = C0658z2.f10596a;
                    c0650x2C.getClass();
                    if (z12 && z11) {
                        n6 = n8;
                        j = c0650x2C.c;
                    } else {
                        n6 = n8;
                        if (!z12 || z11) {
                            j = (z12 || !z11) ? c0650x2C.f10555l : c0650x2C.f10554i;
                        } else {
                            j = c0650x2C.f10551f;
                        }
                    }
                    c0491qA = AbstractC0446i.a(C0658z2.f10597b, j);
                    i10 &= -29360129;
                } else {
                    n6 = n8;
                }
                if (i18 != 0) {
                    c0691n2.U(-773600241);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                }
                if (i20 != 0) {
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, 1235063168, new Function2() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                            if ((i23 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0658z2.f10596a.b(z11, null, null, interfaceC0683j2, 3072, 6);
                        }
                    });
                }
                pVar = pVar4;
                c0650x2 = c0650x2C;
                function2 = function2B;
            } else {
                c0691n2.N();
                if ((i14 & 32) != 0) {
                    i10 &= -3670017;
                }
                if ((i14 & 64) != 0) {
                    i10 &= -29360129;
                }
                n6 = n8;
                c0650x2 = c0650x2C;
                function2 = function2B;
                pVar = pVar3;
            }
            c0691n2.r();
            c0650x2.getClass();
            if (z12 && z11) {
                aVar = aVar2;
                w = w3;
                j2 = c0650x2.f10547a;
            } else {
                aVar = aVar2;
                w = w3;
                if (!z12 || z11) {
                    j2 = (z12 || !z11) ? c0650x2.j : c0650x2.f10552g;
                } else {
                    j2 = c0650x2.f10549d;
                }
            }
            if (z12 && z11) {
                j3 = j2;
                j9 = c0650x2.f10548b;
            } else {
                j3 = j2;
                if (!z12 || z11) {
                    j9 = (z12 || !z11) ? c0650x2.k : c0650x2.f10553h;
                } else {
                    j9 = c0650x2.f10550e;
                }
            }
            C0650x2 c0650x4 = c0650x2;
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.foundation.layout.j0.a(AbstractC0760q.j(((O2) n6).a(pVar, 1.0f), new SegmentedButtonKt$interactionZIndex$1(A2.b(mVar2, c0691n2, (i10 >> 24) & 14), z11)), I.c, I.f9899d), false, new Function1() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 3);
                }
            });
            aVar2 = aVar;
            androidx.compose.ui.graphics.W w10 = w;
            function3 = function5;
            i13 = iV;
            C0491q c0491q2 = c0491qA;
            c0691n = c0691n2;
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            AbstractC0550c3.b(z11, aVar2, pVarB, z12, w10, j3, j9, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, c0491q2, mVar3, androidx.compose.runtime.internal.b.b(c0691n2, 383378045, new Function2() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i23) {
                    if ((i23 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    A2.a(function2, function5, interfaceC0683j2, 0);
                }
            }), c0691n, ((i10 >> 6) & 7168) | ((i10 >> 3) & 126) | ((i10 << 3) & 57344) | (1879048192 & (i10 << 6)), 384);
            c0650x3 = c0650x4;
            function4 = function2;
            w3 = w10;
            c0491q = c0491q2;
            mVar = mVar3;
            z10 = z12;
            pVar2 = pVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SegmentedButtonKt$SegmentedButton$9(n6, z11, aVar2, w3, pVar2, z10, c0650x3, c0491q, mVar, function4, function3, i13, iV2, i14);
        }
    }
}
