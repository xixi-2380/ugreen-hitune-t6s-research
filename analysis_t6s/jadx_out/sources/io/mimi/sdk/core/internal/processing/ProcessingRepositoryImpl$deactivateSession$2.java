package io.mimi.sdk.core.internal.processing;

import Wb.c;
import io.mimi.sdk.core.internal.processing.recommendation.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032.\u0010\u0004\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "Lio/mimi/sdk/processing/o;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.core.internal.processing.ProcessingRepositoryImpl$deactivateSession$2", f = "ProcessingRepositoryImpl.kt", l = {}, m = "invokeSuspend")
final class ProcessingRepositoryImpl$deactivateSession$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingRepositoryImpl$deactivateSession$2(b bVar, Continuation<? super ProcessingRepositoryImpl$deactivateSession$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ProcessingRepositoryImpl$deactivateSession$2 processingRepositoryImpl$deactivateSession$2 = new ProcessingRepositoryImpl$deactivateSession$2(this.this$0, continuation);
        processingRepositoryImpl$deactivateSession$2.L$0 = obj;
        return processingRepositoryImpl$deactivateSession$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        Function1 function1 = (Function1) this.L$0;
        j jVar = this.this$0.f31447b;
        x0 x0Var = jVar.f31508d;
        if (x0Var != null) {
            x0Var.a(null);
        }
        jVar.f31509e = null;
        function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.processing.ProcessingRepositoryImpl$performDeactivateSession$1
            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) {
                h.g(it, "it");
                return new Oa.a(null, Oa.b.f3918a);
            }
        });
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super m> continuation) {
        return ((ProcessingRepositoryImpl$deactivateSession$2) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
