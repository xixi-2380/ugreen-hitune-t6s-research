package io.mimi.sdk.core.internal.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.StartScenariosUseCaseImpl$invoke$1$10", f = "StartScenariosUseCase.kt", l = {46}, m = "invokeSuspend")
final class StartScenariosUseCaseImpl$invoke$1$10 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ D this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartScenariosUseCaseImpl$invoke$1$10(D d10, Continuation<? super StartScenariosUseCaseImpl$invoke$1$10> continuation) {
        super(2, continuation);
        this.this$0 = d10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new StartScenariosUseCaseImpl$invoke$1$10(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        Object obj3 = kotlin.m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj3;
        }
        kotlin.f.b(obj);
        p082g1.c cVar = this.this$0.j;
        this.label = 1;
        Object objC = ((io.mimi.sdk.core.internal.user.b) cVar.f30465b).a().c((String) cVar.f30464a, new io.mimi.sdk.core.internal.scenario.b(cVar, 0), this);
        if (objC != obj2) {
            objC = obj3;
        }
        return objC == obj2 ? obj2 : obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((StartScenariosUseCaseImpl$invoke$1$10) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
