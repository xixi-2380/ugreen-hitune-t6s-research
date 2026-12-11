package kotlinx.coroutines.rx3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.rx3.RxAwaitKt", f = "RxAwait.kt", l = {174}, m = "awaitFirstOrElse")
final class RxAwaitKt$awaitFirstOrElse$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public RxAwaitKt$awaitFirstOrElse$1(Continuation<? super RxAwaitKt$awaitFirstOrElse$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RxAwaitKt$awaitFirstOrElse$1<T> rxAwaitKt$awaitFirstOrElse$1;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            rxAwaitKt$awaitFirstOrElse$1 = this;
        } else {
            rxAwaitKt$awaitFirstOrElse$1 = new RxAwaitKt$awaitFirstOrElse$1<>(this);
        }
        Object obj2 = rxAwaitKt$awaitFirstOrElse$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = rxAwaitKt$awaitFirstOrElse$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p051dc.a aVar = (p051dc.a) rxAwaitKt$awaitFirstOrElse$1.L$0;
            kotlin.f.b(obj2);
            return obj2 == null ? aVar.invoke() : obj2;
        }
        kotlin.f.b(obj2);
        Mode mode = Mode.FIRST;
        rxAwaitKt$awaitFirstOrElse$1.L$0 = null;
        rxAwaitKt$awaitFirstOrElse$1.label = 1;
        new C2122k(1, J.c.J(rxAwaitKt$awaitFirstOrElse$1)).r();
        throw null;
    }
}
