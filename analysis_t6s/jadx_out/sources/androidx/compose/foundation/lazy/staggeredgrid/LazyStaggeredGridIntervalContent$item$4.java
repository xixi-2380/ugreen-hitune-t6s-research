package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/f;", "", "it", "Lkotlin/m;", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/f;ILandroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyStaggeredGridIntervalContent$item$4 extends Lambda implements p051dc.p {
    final /* synthetic */ p051dc.o $content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridIntervalContent$item$4(p051dc.o oVar) {
        super(4);
        this.$content = oVar;
    }

    @Override // p051dc.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((f) obj, ((Number) obj2).intValue(), (InterfaceC0683j) obj3, ((Number) obj4).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(f fVar, int i3, InterfaceC0683j interfaceC0683j, int i10) {
        if ((i10 & 14) == 0) {
            i10 |= ((C0691n) interfaceC0683j).f(fVar) ? 4 : 2;
        }
        if ((i10 & 651) == 130) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        this.$content.invoke(fVar, interfaceC0683j, Integer.valueOf(i10 & 14));
    }
}
