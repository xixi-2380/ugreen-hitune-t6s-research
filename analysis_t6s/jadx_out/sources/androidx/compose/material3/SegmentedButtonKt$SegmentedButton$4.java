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
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SegmentedButtonKt$SegmentedButton$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ C0650x2 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onCheckedChange;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ V1 $this_SegmentedButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedButtonKt$SegmentedButton$4(V1 v1, boolean z10, Function1 function1, androidx.compose.ui.graphics.W w, androidx.compose.ui.p pVar, boolean z11, C0650x2 c0650x2, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, Function2 function2, Function2 function3, int i3, int i10, int i11) {
        super(2);
        this.$this_SegmentedButton = v1;
        this.$checked = z10;
        this.$onCheckedChange = function1;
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

    /* JADX WARN: Type inference failed for: r0v37, types: [androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        V1 v1;
        androidx.compose.ui.p pVar;
        C0650x2 c0650x2;
        final Function2 function2;
        int i13;
        int i14;
        long j;
        long j2;
        Function1 function1;
        androidx.compose.ui.graphics.W w;
        long j3;
        int i15;
        int i16;
        C0650x2 c0650x3;
        Function2 function3;
        androidx.compose.ui.graphics.W w3;
        C0491q c0491q;
        androidx.compose.foundation.interaction.m mVar;
        boolean z10;
        androidx.compose.ui.p pVar2;
        V1 v3 = this.$this_SegmentedButton;
        final boolean z11 = this.$checked;
        Function1 function4 = this.$onCheckedChange;
        androidx.compose.ui.graphics.W w10 = this.$shape;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z12 = this.$enabled;
        C0650x2 c0650x2C = this.$colors;
        C0491q c0491qA = this.$border;
        androidx.compose.foundation.interaction.m mVar2 = this.$interactionSource;
        Function2 function2B = this.$icon;
        final Function2 function5 = this.$label;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i17 = this.$$default;
        float f10 = A2.f9785a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1596038053);
        if ((Integer.MIN_VALUE & i17) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(v3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i17 & 1) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.g(z11) ? 32 : 16;
        }
        if ((i17 & 2) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(function4) ? 256 : 128;
        }
        if ((i17 & 4) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.f(w10) ? 2048 : 1024;
        }
        int i18 = i17 & 8;
        if (i18 != 0) {
            i10 |= 24576;
            i11 = i18;
        } else {
            i11 = i18;
            if ((iV & 24576) == 0) {
                i10 |= c0691n.f(pVar3) ? 16384 : 8192;
            }
        }
        int i19 = i17 & 16;
        int i20 = 196608;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 196608) == 0) {
            i20 = c0691n.g(z12) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i20;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i17 & 32) == 0 && c0691n.f(c0650x2C)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i17 & 64) == 0 && c0691n.f(c0491qA)) ? 8388608 : 4194304;
        }
        int i21 = i17 & 128;
        int i22 = 100663296;
        if (i21 != 0) {
            i10 |= i22;
        } else if ((iV & 100663296) == 0) {
            i22 = c0691n.f(mVar2) ? 67108864 : 33554432;
            i10 |= i22;
        }
        int i23 = i17 & 256;
        int i24 = 805306368;
        if (i23 != 0) {
            i10 |= i24;
        } else if ((iV & 805306368) == 0) {
            i24 = c0691n.h(function2B) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i24;
        }
        if ((i17 & 512) != 0) {
            i12 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i12 = iV2 | (c0691n.h(function5) ? 4 : 2);
        } else {
            i12 = iV2;
        }
        int i25 = i12;
        if ((i10 & 306783379) == 306783378 && (i25 & 3) == 2 && c0691n.z()) {
            c0691n.N();
            v1 = v3;
            w3 = w10;
            i15 = iV;
            i16 = i17;
            function3 = function2B;
            mVar = mVar2;
            c0491q = c0491qA;
            c0650x3 = c0650x2C;
            z10 = z12;
            pVar2 = pVar3;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                androidx.compose.ui.p pVar4 = i11 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if (i19 != 0) {
                    z12 = true;
                }
                if ((i17 & 32) != 0) {
                    C0658z2 c0658z2 = C0658z2.f10596a;
                    c0650x2C = C0658z2.c(c0691n);
                    i10 &= -3670017;
                }
                if ((i17 & 64) != 0) {
                    C0658z2 c0658z3 = C0658z2.f10596a;
                    c0650x2C.getClass();
                    if (z12 && z11) {
                        i14 = -29360129;
                        v1 = v3;
                        j = c0650x2C.c;
                    } else {
                        i14 = -29360129;
                        v1 = v3;
                        if (!z12 || z11) {
                            j = (z12 || !z11) ? c0650x2C.f10555l : c0650x2C.f10554i;
                        } else {
                            j = c0650x2C.f10551f;
                        }
                    }
                    c0491qA = AbstractC0446i.a(C0658z2.f10597b, j);
                    i10 &= i14;
                } else {
                    v1 = v3;
                }
                if (i21 != 0) {
                    c0691n.U(-773603666);
                    Object objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar2 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
                if (i23 != 0) {
                    function2B = androidx.compose.runtime.internal.b.b(c0691n, 970447394, new Function2() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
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
                i13 = i10;
            } else {
                c0691n.N();
                if ((i17 & 32) != 0) {
                    i10 &= -3670017;
                }
                if ((i17 & 64) != 0) {
                    i10 &= -29360129;
                }
                v1 = v3;
                c0650x2 = c0650x2C;
                function2 = function2B;
                i13 = i10;
                pVar = pVar3;
            }
            androidx.compose.foundation.interaction.m mVar3 = mVar2;
            c0691n.r();
            c0650x2.getClass();
            if (z12 && z11) {
                j2 = c0650x2.f10547a;
            } else if (!z12 || z11) {
                j2 = (z12 || !z11) ? c0650x2.j : c0650x2.f10552g;
            } else {
                j2 = c0650x2.f10549d;
            }
            if (z12 && z11) {
                function1 = function4;
                w = w10;
                j3 = c0650x2.f10548b;
            } else {
                function1 = function4;
                w = w10;
                if (!z12 || z11) {
                    j3 = (z12 || !z11) ? c0650x2.k : c0650x2.f10553h;
                } else {
                    j3 = c0650x2.f10550e;
                }
            }
            C0650x2 c0650x4 = c0650x2;
            androidx.compose.ui.p pVarA = androidx.compose.foundation.layout.j0.a(AbstractC0760q.j(((W1) v1).a(pVar, 1.0f), new SegmentedButtonKt$interactionZIndex$1(A2.b(mVar3, c0691n, (i13 >> 24) & 14), z11)), I.c, I.f9899d);
            int i26 = ((i13 >> 6) & 7168) | ((i13 >> 3) & 126) | ((i13 << 3) & 57344) | (1879048192 & (i13 << 6));
            androidx.compose.ui.graphics.W w11 = w;
            function4 = function1;
            C0491q c0491q2 = c0491qA;
            i15 = iV;
            i16 = i17;
            AbstractC0550c3.c(z11, function4, pVarA, z12, w11, j2, j3, c0491q2, mVar3, androidx.compose.runtime.internal.b.b(c0691n, 1635710341, new Function2() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i27) {
                    if ((i27 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    A2.a(function2, function5, interfaceC0683j2, 0);
                }
            }), c0691n, i26, 384);
            c0650x3 = c0650x4;
            function3 = function2;
            w3 = w11;
            c0491q = c0491q2;
            mVar = mVar3;
            z10 = z12;
            pVar2 = pVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SegmentedButtonKt$SegmentedButton$4(v1, z11, function4, w3, pVar2, z10, c0650x3, c0491q, mVar, function3, function5, i15, iV2, i16);
        }
    }
}
