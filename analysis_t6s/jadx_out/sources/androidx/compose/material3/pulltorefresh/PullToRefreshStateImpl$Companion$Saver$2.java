package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "isRefreshing", "Landroidx/compose/material3/pulltorefresh/d;", "invoke", "(Z)Landroidx/compose/material3/pulltorefresh/d;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PullToRefreshStateImpl$Companion$Saver$2 extends Lambda implements Function1 {
    final /* synthetic */ p051dc.a $enabled;
    final /* synthetic */ float $positionalThreshold;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshStateImpl$Companion$Saver$2(float f10, p051dc.a aVar) {
        super(1);
        this.$positionalThreshold = f10;
        this.$enabled = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Boolean) obj).booleanValue());
    }

    public final d invoke(boolean z10) {
        return new f(this.$positionalThreshold, z10);
    }
}
