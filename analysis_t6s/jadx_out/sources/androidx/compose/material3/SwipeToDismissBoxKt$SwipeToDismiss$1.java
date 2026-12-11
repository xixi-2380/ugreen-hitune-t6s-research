package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SwipeToDismissBoxKt$SwipeToDismiss$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $background;
    final /* synthetic */ Set<SwipeToDismissBoxValue> $directions;
    final /* synthetic */ p051dc.o $dismissContent;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ C0565f3 $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SwipeToDismissBoxKt$SwipeToDismiss$1(C0565f3 c0565f3, p051dc.o oVar, p051dc.o oVar2, androidx.compose.ui.p pVar, Set<? extends SwipeToDismissBoxValue> set, int i3, int i10) {
        super(2);
        this.$state = c0565f3;
        this.$background = oVar;
        this.$dismissContent = oVar2;
        this.$modifier = pVar;
        this.$directions = set;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        Set<SwipeToDismissBoxValue> set;
        C0565f3 c0565f3 = this.$state;
        p051dc.o oVar = this.$background;
        p051dc.o oVar2 = this.$dismissContent;
        androidx.compose.ui.p pVar2 = this.$modifier;
        Set<SwipeToDismissBoxValue> setU0 = this.$directions;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = AbstractC0560e3.f10152a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-539317584);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(c0565f3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(oVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(oVar2) ? 256 : 128;
        }
        int i12 = i11 & 8;
        if (i12 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.f(pVar2) ? 2048 : 1024;
        }
        int i13 = i11 & 16;
        if (i13 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.h(setU0) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
            set = setU0;
        } else {
            if (i12 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i13 != 0) {
                setU0 = kotlin.collections.p.U0(new SwipeToDismissBoxValue[]{SwipeToDismissBoxValue.EndToStart, SwipeToDismissBoxValue.StartToEnd});
            }
            Set<SwipeToDismissBoxValue> set2 = setU0;
            androidx.compose.ui.p pVar3 = pVar2;
            AbstractC0560e3.a(c0565f3, oVar, pVar3, set2.contains(SwipeToDismissBoxValue.StartToEnd), set2.contains(SwipeToDismissBoxValue.EndToStart), oVar2, c0691n, (i10 & 126) | ((i10 >> 3) & 896) | ((i10 << 9) & 458752), 0);
            oVar2 = oVar2;
            pVar = pVar3;
            set = set2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SwipeToDismissBoxKt$SwipeToDismiss$1(c0565f3, oVar, oVar2, pVar, set, iV, i11);
        }
    }
}
