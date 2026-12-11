package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/foundation/lazy/grid/n;", "", "it", "Landroidx/compose/foundation/lazy/grid/c;", "invoke-_-orMbw", "(Landroidx/compose/foundation/lazy/grid/n;I)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class LazyGridDslKt$itemsIndexed$3 extends Lambda implements Function2 {
    final /* synthetic */ List<Object> $items;
    final /* synthetic */ p051dc.o $span;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$itemsIndexed$3(p051dc.o oVar, List<Object> list) {
        super(2);
        this.$span = oVar;
        this.$items = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C0477c(m101invoke_orMbw((n) obj, ((Number) obj2).intValue()));
    }

    /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
    public final long m101invoke_orMbw(n nVar, int i3) {
        return ((C0477c) this.$span.invoke(nVar, Integer.valueOf(i3), this.$items.get(i3))).f8824a;
    }
}
