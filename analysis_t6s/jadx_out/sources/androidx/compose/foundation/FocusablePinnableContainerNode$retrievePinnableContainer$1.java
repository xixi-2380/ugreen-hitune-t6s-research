package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FocusablePinnableContainerNode$retrievePinnableContainer$1 extends Lambda implements p051dc.a {
    final /* synthetic */ Ref$ObjectRef<androidx.compose.ui.layout.S> $container;
    final /* synthetic */ G this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusablePinnableContainerNode$retrievePinnableContainer$1(Ref$ObjectRef<androidx.compose.ui.layout.S> ref$ObjectRef, G g3) {
        super(0);
        this.$container = ref$ObjectRef;
        this.this$0 = g3;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m62invoke();
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m62invoke() {
        this.$container.element = androidx.compose.ui.node.E.o(this.this$0, androidx.compose.ui.layout.T.f11482a);
    }
}
