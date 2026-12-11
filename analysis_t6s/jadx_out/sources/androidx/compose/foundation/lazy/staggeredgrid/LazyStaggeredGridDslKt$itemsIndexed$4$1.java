package androidx.compose.foundation.lazy.staggeredgrid;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "Landroidx/compose/foundation/lazy/staggeredgrid/t;", "invoke", "(I)Landroidx/compose/foundation/lazy/staggeredgrid/t;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class LazyStaggeredGridDslKt$itemsIndexed$4$1 extends Lambda implements Function1 {
    final /* synthetic */ List<Object> $items;
    final /* synthetic */ Function2 $span;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridDslKt$itemsIndexed$4$1(Function2 function2, List<Object> list) {
        super(1);
        this.$span = function2;
        this.$items = list;
    }

    public final t invoke(int i3) {
        return (t) this.$span.invoke(Integer.valueOf(i3), this.$items.get(i3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }
}
