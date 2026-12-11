package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.model.group.MimiGroup;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/model/group/MimiGroup;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.DeactivateGroupUseCaseImpl$invoke$2", f = "DeactivateGroupUseCase.kt", l = {}, m = "invokeSuspend")
final class DeactivateGroupUseCaseImpl$invoke$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public DeactivateGroupUseCaseImpl$invoke$2(Continuation<? super DeactivateGroupUseCaseImpl$invoke$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DeactivateGroupUseCaseImpl$invoke$2 deactivateGroupUseCaseImpl$invoke$2 = new DeactivateGroupUseCaseImpl$invoke$2(continuation);
        deactivateGroupUseCaseImpl$invoke$2.L$0 = obj;
        return deactivateGroupUseCaseImpl$invoke$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        ((Function1) this.L$0).invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.DeactivateGroupUseCaseImpl$invoke$2.1
            @Override // kotlin.jvm.functions.Function1
            public final MimiGroup invoke(MimiGroup mimiGroup) {
                return null;
            }
        });
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
        return ((DeactivateGroupUseCaseImpl$invoke$2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
