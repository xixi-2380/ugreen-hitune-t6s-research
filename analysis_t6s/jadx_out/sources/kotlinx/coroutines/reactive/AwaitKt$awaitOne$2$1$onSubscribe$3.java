package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class AwaitKt$awaitOne$2$1$onSubscribe$3 extends Lambda implements p051dc.a {
    final /* synthetic */ Mode $mode;
    final /* synthetic */ Ae.d $sub;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwaitKt$awaitOne$2$1$onSubscribe$3(Ae.d dVar, Mode mode) {
        super(0);
        this.$sub = dVar;
        this.$mode = mode;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m734invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m734invoke() {
        Ae.d dVar = this.$sub;
        Mode mode = this.$mode;
        dVar.request((mode == Mode.FIRST || mode == Mode.FIRST_OR_DEFAULT) ? 1L : Long.MAX_VALUE);
    }
}
