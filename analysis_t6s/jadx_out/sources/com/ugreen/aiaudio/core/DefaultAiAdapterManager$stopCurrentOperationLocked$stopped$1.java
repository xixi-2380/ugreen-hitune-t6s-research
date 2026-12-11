package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.OperationCloseReason;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/aiaudio/contract/G;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.core.DefaultAiAdapterManager$stopCurrentOperationLocked$stopped$1", f = "DefaultAiAdapterManager.kt", l = {612}, m = "invokeSuspend")
final class DefaultAiAdapterManager$stopCurrentOperationLocked$stopped$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ OperationCloseReason $operationCloseReason;
    final /* synthetic */ u $previous;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAiAdapterManager$stopCurrentOperationLocked$stopped$1(u uVar, OperationCloseReason operationCloseReason, Continuation<? super DefaultAiAdapterManager$stopCurrentOperationLocked$stopped$1> continuation) {
        super(2, continuation);
        this.$previous = uVar;
        this.$operationCloseReason = operationCloseReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DefaultAiAdapterManager$stopCurrentOperationLocked$stopped$1(this.$previous, this.$operationCloseReason, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        u uVar = this.$previous;
        OperationCloseReason operationCloseReason = this.$operationCloseReason;
        this.label = 1;
        Object objE = uVar.e(operationCloseReason, this);
        return objE == coroutineSingletons ? coroutineSingletons : objE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super G> continuation) {
        return ((DefaultAiAdapterManager$stopCurrentOperationLocked$stopped$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
