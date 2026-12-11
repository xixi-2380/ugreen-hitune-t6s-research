package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/foundation/lazy/staggeredgrid/f;", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "Lkotlin/m;", "invoke", "(Landroidx/compose/foundation/lazy/staggeredgrid/f;ILandroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class LazyStaggeredGridDslKt$itemsIndexed$5 extends Lambda implements p051dc.p {
    final /* synthetic */ p051dc.q $itemContent;
    final /* synthetic */ List<Object> $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridDslKt$itemsIndexed$5(p051dc.q qVar, List<Object> list) {
        super(4);
        this.$itemContent = qVar;
        this.$items = list;
    }

    @Override // p051dc.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((f) obj, ((Number) obj2).intValue(), (InterfaceC0683j) obj3, ((Number) obj4).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(f fVar, int i3, InterfaceC0683j interfaceC0683j, int i10) {
        int i11;
        if ((i10 & 14) == 0) {
            i11 = (((C0691n) interfaceC0683j).f(fVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= ((C0691n) interfaceC0683j).d(i3) ? 32 : 16;
        }
        if ((i11 & 731) == 146) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        this.$itemContent.invoke(fVar, Integer.valueOf(i3), this.$items.get(i3), interfaceC0683j, Integer.valueOf(i11 & 126));
    }
}
