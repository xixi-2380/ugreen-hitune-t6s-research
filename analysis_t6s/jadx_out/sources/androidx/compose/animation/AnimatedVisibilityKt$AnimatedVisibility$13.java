package androidx.compose.animation;

import androidx.compose.animation.core.W;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AnimatedVisibilityKt$AnimatedVisibility$13 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ A $enter;
    final /* synthetic */ C $exit;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ W $this_AnimatedVisibility;
    final /* synthetic */ Function1 $visible;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$13(W w, Function1 function1, androidx.compose.ui.p pVar, A a2, C c, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$this_AnimatedVisibility = w;
        this.$visible = function1;
        this.$modifier = pVar;
        this.$enter = a2;
        this.$exit = c;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x0100  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        C c;
        A a2;
        androidx.compose.ui.p pVar;
        C0699r0 c0699r0S;
        W w = this.$this_AnimatedVisibility;
        Function1 function1 = this.$visible;
        androidx.compose.ui.p pVar2 = this.$modifier;
        A a10 = this.$enter;
        C cA = this.$exit;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1031950689);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(w) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i12 & 1) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.h(function1) ? 32 : 16;
        }
        int i13 = i12 & 2;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(pVar2) ? 256 : 128;
        }
        int i14 = i12 & 4;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.f(a10) ? 2048 : 1024;
        }
        int i15 = i12 & 8;
        if (i15 != 0) {
            i10 |= 24576;
        } else if ((57344 & iV) == 0) {
            i10 |= c0691n.f(cA) ? 16384 : 8192;
        }
        if ((i12 & 16) == 0) {
            if ((458752 & iV) == 0) {
                i11 = c0691n.h(oVar) ? 131072 : DataUtil.SIZE_64K;
            }
            if ((374491 & i10) == 74898 || !c0691n.z()) {
                if (i13 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i14 != 0) {
                    a10 = x.f(null, 3).a(x.d());
                }
                if (i15 != 0) {
                    cA = x.k().a(x.g(null, 3));
                }
                C c10 = cA;
                A a11 = a10;
                androidx.compose.ui.p pVar3 = pVar2;
                AbstractC0398d.h(w, function1, pVar3, a11, c10, oVar, c0691n, i10 & 524286);
                c = c10;
                a2 = a11;
                pVar = pVar3;
            } else {
                c0691n.N();
                a2 = a10;
                c = cA;
                pVar = pVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new AnimatedVisibilityKt$AnimatedVisibility$13(w, function1, pVar, a2, c, oVar, iV, i12);
            }
        }
        i11 = 196608;
        i10 |= i11;
        if ((374491 & i10) == 74898) {
            if (i13 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i14 != 0) {
                a10 = x.f(null, 3).a(x.d());
            }
            if (i15 != 0) {
                cA = x.k().a(x.g(null, 3));
            }
            C c11 = cA;
            A a12 = a10;
            androidx.compose.ui.p pVar4 = pVar2;
            AbstractC0398d.h(w, function1, pVar4, a12, c11, oVar, c0691n, i10 & 524286);
            c = c11;
            a2 = a12;
            pVar = pVar4;
        } else {
            if (i13 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i14 != 0) {
                a10 = x.f(null, 3).a(x.d());
            }
            if (i15 != 0) {
                cA = x.k().a(x.g(null, 3));
            }
            C c12 = cA;
            A a13 = a10;
            androidx.compose.ui.p pVar5 = pVar2;
            AbstractC0398d.h(w, function1, pVar5, a13, c12, oVar, c0691n, i10 & 524286);
            c = c12;
            a2 = a13;
            pVar = pVar5;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AnimatedVisibilityKt$AnimatedVisibility$13(w, function1, pVar, a2, c, oVar, iV, i12);
        }
    }
}
