package io.mimi.sdk.common.observable;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.common.observable.MimiObservable$observe$2", f = "MimiObservable.kt", l = {}, m = "invokeSuspend")
final class MimiObservable$observe$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ b $loggingObserver;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiObservable$observe$2(c cVar, b bVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$loggingObserver = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new MimiObservable$observe$2(this.this$0, this.$loggingObserver, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        c cVar = this.this$0;
        b bVar = this.$loggingObserver;
        y[] yVarArr = c.f31321e;
        cVar.getClass();
        cVar.b("OBSERVE", "Observer=" + bVar + ", observerCount=" + ((Number) cVar.f31322a.i().getValue()).intValue());
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2084j interfaceC2084j, Continuation<? super m> continuation) {
        return ((MimiObservable$observe$2) create(interfaceC2084j, continuation)).invokeSuspend(m.f33901a);
    }
}
