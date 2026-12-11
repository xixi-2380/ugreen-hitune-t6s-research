package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/J;", "Landroidx/compose/ui/layout/G;", "measurable", "LT/a;", "constraints", "Landroidx/compose/ui/layout/I;", "invoke-3p2s80s", "(Landroidx/compose/ui/layout/J;Landroidx/compose/ui/layout/G;J)Landroidx/compose/ui/layout/I;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TabRowKt$TabRowImpl$1$scope$1$1$tabIndicatorLayout$1 extends Lambda implements p051dc.o {
    final /* synthetic */ p051dc.p $measure;
    final /* synthetic */ C0615p3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$TabRowImpl$1$scope$1$1$tabIndicatorLayout$1(p051dc.p pVar, C0615p3 c0615p3) {
        super(3);
        this.$measure = pVar;
        this.this$0 = c0615p3;
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m260invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final androidx.compose.ui.layout.I m260invoke3p2s80s(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        return (androidx.compose.ui.layout.I) this.$measure.invoke(j, g3, new T.a(j2), this.this$0.f10393a.getValue());
    }
}
