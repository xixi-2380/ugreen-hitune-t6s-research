package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.reactive.AwaitKt", f = "Await.kt", l = {166}, m = "awaitSingleOrElse")
final class AwaitKt$awaitSingleOrElse$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public AwaitKt$awaitSingleOrElse$1(Continuation<? super AwaitKt$awaitSingleOrElse$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i3 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p051dc.a aVar = (p051dc.a) this.L$0;
            kotlin.f.b(obj);
            return obj == null ? aVar.invoke() : obj;
        }
        kotlin.f.b(obj);
        Mode mode = Mode.SINGLE_OR_DEFAULT;
        this.L$0 = null;
        this.label = 1;
        R5.a.j(mode, this);
        throw null;
    }
}
