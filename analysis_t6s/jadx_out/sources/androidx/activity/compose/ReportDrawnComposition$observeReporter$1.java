package androidx.activity.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ReportDrawnComposition$observeReporter$1 extends Lambda implements p051dc.a {
    final /* synthetic */ p051dc.a $predicate;
    final /* synthetic */ Ref$BooleanRef $reporterPassed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportDrawnComposition$observeReporter$1(Ref$BooleanRef ref$BooleanRef, p051dc.a aVar) {
        super(0);
        this.$reporterPassed = ref$BooleanRef;
        this.$predicate = aVar;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m9invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m9invoke() {
        this.$reporterPassed.element = ((Boolean) this.$predicate.invoke()).booleanValue();
    }
}
