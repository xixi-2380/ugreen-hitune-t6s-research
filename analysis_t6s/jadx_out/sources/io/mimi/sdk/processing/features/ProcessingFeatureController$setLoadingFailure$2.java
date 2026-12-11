package io.mimi.sdk.processing.features;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002.\u0010\u0005\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/Function1;", "LOa/a;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.processing.features.ProcessingFeatureController$setLoadingFailure$2", f = "ProcessingFeatureController.kt", l = {}, m = "invokeSuspend")
final class ProcessingFeatureController$setLoadingFailure$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Exception $cause;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingFeatureController$setLoadingFailure$2(Exception exc, Continuation<? super ProcessingFeatureController$setLoadingFailure$2> continuation) {
        super(2, continuation);
        this.$cause = exc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ProcessingFeatureController$setLoadingFailure$2 processingFeatureController$setLoadingFailure$2 = new ProcessingFeatureController$setLoadingFailure$2(this.$cause, continuation);
        processingFeatureController$setLoadingFailure$2.L$0 = obj;
        return processingFeatureController$setLoadingFailure$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        Function1 function1 = (Function1) this.L$0;
        final Exception exc = this.$cause;
        function1.invoke(new Function1() { // from class: io.mimi.sdk.processing.features.ProcessingFeatureController$setLoadingFailure$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) {
                h.g(it, "it");
                return Oa.a.a(it, null, new Oa.c(exc), 1);
            }
        });
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super m> continuation) {
        return ((ProcessingFeatureController$setLoadingFailure$2) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
