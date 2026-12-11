package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1 extends Lambda implements p051dc.a {
    final /* synthetic */ O0 $listener;
    final /* synthetic */ p227s0.a $poolingContainerListener;
    final /* synthetic */ AbstractC0794a $view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(AbstractC0794a abstractC0794a, O0 o3, p227s0.a aVar) {
        super(0);
        this.$view = abstractC0794a;
        this.$listener = o3;
        this.$poolingContainerListener = aVar;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m339invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m339invoke() {
        this.$view.removeOnAttachStateChangeListener(this.$listener);
        AbstractC0794a abstractC0794a = this.$view;
        p227s0.a listener = this.$poolingContainerListener;
        kotlin.jvm.internal.h.g(abstractC0794a, "<this>");
        kotlin.jvm.internal.h.g(listener, "listener");
        com.bumptech.glide.d.J(abstractC0794a).f37571a.remove(listener);
    }
}
