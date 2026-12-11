package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.layout.X;
import androidx.compose.ui.node.B;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/Q;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/Q;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2", f = "LazyStaggeredGridState.kt", l = {}, m = "invokeSuspend")
final class LazyStaggeredGridState$scrollToItem$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $index;
    final /* synthetic */ int $scrollOffset;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridState$scrollToItem$2(r rVar, int i3, int i10, Continuation<? super LazyStaggeredGridState$scrollToItem$2> continuation) {
        super(2, continuation);
        this.this$0 = rVar;
        this.$index = i3;
        this.$scrollOffset = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        LazyStaggeredGridState$scrollToItem$2 lazyStaggeredGridState$scrollToItem$2 = new LazyStaggeredGridState$scrollToItem$2(this.this$0, this.$index, this.$scrollOffset, continuation);
        lazyStaggeredGridState$scrollToItem$2.L$0 = obj;
        return lazyStaggeredGridState$scrollToItem$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Q q3, Continuation<? super kotlin.m> continuation) {
        return ((LazyStaggeredGridState$scrollToItem$2) create(q3, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        r rVar = this.this$0;
        int i3 = this.$index;
        int i10 = this.$scrollOffset;
        k kVar = (k) rVar.f9055b.getValue();
        k kVar2 = l.f9043a;
        if (!kVar.f9041g.isEmpty()) {
            throw null;
        }
        n nVar = rVar.f9054a;
        Function2 function2 = (Function2) nVar.f9045b;
        C0682i0 c0682i0 = (C0682i0) nVar.c;
        int[] iArr = (int[]) function2.invoke(Integer.valueOf(i3), Integer.valueOf(((int[]) c0682i0.getValue()).length));
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = i10;
        }
        c0682i0.setValue(iArr);
        ((C0676f0) nVar.f9047e).l(n.b(iArr));
        ((C0682i0) nVar.f9046d).setValue(iArr2);
        ((C0676f0) nVar.f9048f).l(n.c(iArr, iArr2));
        ((z) nVar.f9050h).b(i3);
        nVar.f9049g = null;
        X x = rVar.f9058f;
        if (x != null) {
            ((B) x).i();
        }
        return kotlin.m.f33901a;
    }
}
