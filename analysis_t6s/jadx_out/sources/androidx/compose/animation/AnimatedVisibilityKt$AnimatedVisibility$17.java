package androidx.compose.animation;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AnimatedVisibilityKt$AnimatedVisibility$17 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ A $enter;
    final /* synthetic */ C $exit;
    final /* synthetic */ boolean $initiallyVisible;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ boolean $visible;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$17(boolean z10, androidx.compose.ui.p pVar, A a2, C c, boolean z11, Function2 function2, int i3, int i10) {
        super(2);
        this.$visible = z10;
        this.$modifier = pVar;
        this.$enter = a2;
        this.$exit = c;
        this.$initiallyVisible = z11;
        this.$content = function2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r7v36, types: [androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$16, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        C c;
        A a2;
        androidx.compose.ui.p pVar;
        boolean z10 = this.$visible;
        androidx.compose.ui.p pVar2 = this.$modifier;
        A a10 = this.$enter;
        C c10 = this.$exit;
        boolean z11 = this.$initiallyVisible;
        final Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1121582420);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(a10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.f(c10) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i10 |= 24576;
        } else if ((57344 & iV) == 0) {
            i10 |= c0691n.g(z11) ? 16384 : 8192;
        }
        if ((i11 & 32) != 0) {
            i10 |= 196608;
        } else if ((458752 & iV) == 0) {
            i10 |= c0691n.h(function2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((374491 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
            c = c10;
            a2 = a10;
        } else {
            if (i12 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            c0691n.U(-492369756);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = new androidx.compose.animation.core.I(Boolean.valueOf(z11));
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.animation.core.I i13 = (androidx.compose.animation.core.I) objJ;
            i13.f8152d.setValue(Boolean.valueOf(z10));
            c = c10;
            a2 = a10;
            androidx.compose.ui.p pVar3 = pVar2;
            AbstractC0398d.d(i13, pVar3, a2, c, null, androidx.compose.runtime.internal.b.b(c0691n, 1996320812, new p051dc.o() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$16
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i14) {
                    if ((i14 & 81) == 16) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    function2.invoke(interfaceC0683j2, 0);
                }
            }), c0691n, 196608 | (i10 & 112) | (i10 & 896) | (i10 & 7168), 16);
            pVar = pVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AnimatedVisibilityKt$AnimatedVisibility$17(z10, pVar, a2, c, z11, function2, iV, i11);
        }
    }
}
