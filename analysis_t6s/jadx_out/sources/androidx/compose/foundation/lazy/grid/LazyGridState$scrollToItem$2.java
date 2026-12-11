package androidx.compose.foundation.lazy.grid;

import androidx.appcompat.widget.y1;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.ui.layout.X;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/Q;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/Q;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", l = {}, m = "invokeSuspend")
final class LazyGridState$scrollToItem$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $index;
    final /* synthetic */ int $scrollOffset;
    int label;
    final /* synthetic */ A this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridState$scrollToItem$2(A a2, int i3, int i10, Continuation<? super LazyGridState$scrollToItem$2> continuation) {
        super(2, continuation);
        this.this$0 = a2;
        this.$index = i3;
        this.$scrollOffset = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LazyGridState$scrollToItem$2(this.this$0, this.$index, this.$scrollOffset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Q q3, Continuation<? super kotlin.m> continuation) {
        return ((LazyGridState$scrollToItem$2) create(q3, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        A a2 = this.this$0;
        int i3 = this.$index;
        int i10 = this.$scrollOffset;
        androidx.compose.foundation.lazy.p pVar = a2.f8803a;
        pVar.a(i3, i10);
        pVar.f9000e = null;
        y1 y1Var = a2.f8815p;
        ((androidx.collection.t) y1Var.f8007a).c();
        y1Var.f8008b = androidx.compose.foundation.lazy.layout.v.f8963a;
        X x = a2.f8811l;
        if (x != null) {
            ((androidx.compose.ui.node.B) x).i();
        }
        return kotlin.m.f33901a;
    }
}
