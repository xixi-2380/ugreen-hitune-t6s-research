package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$stopRecording$collector$1", f = "UGRNAIAssistantModule.kt", l = {502}, m = "invokeSuspend")
public final class UGRNAIAssistantModule$stopRecording$collector$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$BooleanRef $completed;
    final /* synthetic */ Promise $promise;
    int label;
    final /* synthetic */ UGRNAIAssistantModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIAssistantModule$stopRecording$collector$1(UGRNAIAssistantModule uGRNAIAssistantModule, Ref$BooleanRef ref$BooleanRef, Promise promise, Continuation<? super UGRNAIAssistantModule$stopRecording$collector$1> continuation) {
        super(2, continuation);
        this.this$0 = uGRNAIAssistantModule;
        this.$completed = ref$BooleanRef;
        this.$promise = promise;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAIAssistantModule$stopRecording$collector$1(this.this$0, this.$completed, this.$promise, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        L0 l3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.rnmodule.ear.controller.r rVar = this.this$0.controller;
            if (rVar == null || (l3 = rVar.f29565a.f29490b) == null) {
                return kotlin.m.f33901a;
            }
            C1698m c1698m = new C1698m(this.$completed, this.$promise, this.this$0);
            this.label = 1;
            if (L0.l(l3, c1698m, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNAIAssistantModule$stopRecording$collector$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
