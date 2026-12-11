package io.mimi.sdk.testflow.steps.testcompleted;

import io.mimi.sdk.ux.util.ActivityIndicator$State;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.steps.testcompleted.CompletedStep$onTransition$updateContentSection$block$1", f = "CompletedStep.kt", l = {}, m = "invokeSuspend")
final class CompletedStep$onTransition$updateContentSection$block$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ ActivityIndicator$State $state;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletedStep$onTransition$updateContentSection$block$1(c cVar, ActivityIndicator$State activityIndicator$State, Continuation<? super CompletedStep$onTransition$updateContentSection$block$1> continuation) {
        super(1, continuation);
        this.this$0 = cVar;
        this.$state = activityIndicator$State;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new CompletedStep$onTransition$updateContentSection$block$1(this.this$0, this.$state, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        CompletedContentSection completedContentSection = this.this$0.f32487q;
        if (completedContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        ActivityIndicator$State completedState = this.$state;
        h.g(completedState, "completedState");
        ((io.mimi.sdk.ux.util.d) completedContentSection.f32475h.getValue()).b(completedState, false);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((CompletedStep$onTransition$updateContentSection$block$1) create(continuation)).invokeSuspend(m.f33901a);
    }
}
