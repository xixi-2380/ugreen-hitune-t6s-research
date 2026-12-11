package io.mimi.sdk.common.observable;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.channels.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.common.observable.MimiObservableKt$asFlow$1", f = "MimiObservable.kt", l = {190}, m = "invokeSuspend")
final class MimiObservableKt$asFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ c $this_asFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiObservableKt$asFlow$1(c cVar, Continuation<? super MimiObservableKt$asFlow$1> continuation) {
        super(2, continuation);
        this.$this_asFlow = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        MimiObservableKt$asFlow$1 mimiObservableKt$asFlow$1 = new MimiObservableKt$asFlow$1(this.$this_asFlow, continuation);
        mimiObservableKt$asFlow$1.L$0 = obj;
        return mimiObservableKt$asFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            p pVar = (p) this.L$0;
            c cVar = this.$this_asFlow;
            d dVar = new d(pVar, 0);
            this.label = 1;
            y[] yVarArr = c.f31321e;
            if (cVar.c(null, dVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation<? super m> continuation) {
        return ((MimiObservableKt$asFlow$1) create(pVar, continuation)).invokeSuspend(m.f33901a);
    }
}
