package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/pulltorefresh/d;", "invoke", "()Landroidx/compose/material3/pulltorefresh/d;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PullToRefreshKt$rememberPullToRefreshState$2$1 extends Lambda implements p051dc.a {
    final /* synthetic */ p051dc.a $enabled;
    final /* synthetic */ float $positionalThresholdPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshKt$rememberPullToRefreshState$2$1(float f10, p051dc.a aVar) {
        super(0);
        this.$positionalThresholdPx = f10;
        this.$enabled = aVar;
    }

    @Override // p051dc.a
    public final d invoke() {
        return new f(this.$positionalThresholdPx, false);
    }
}
