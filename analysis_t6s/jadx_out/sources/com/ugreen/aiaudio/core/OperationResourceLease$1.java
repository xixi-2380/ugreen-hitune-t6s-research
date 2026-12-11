package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.F;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/aiaudio/contract/F;", "Lkotlin/m;", "<anonymous>", "()Lcom/ugreen/aiaudio/contract/F;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.core.OperationResourceLease$1", f = "OperationResourceScopes.kt", l = {}, m = "invokeSuspend")
public final class OperationResourceLease$1 extends SuspendLambda implements Function1 {
    int label;

    public OperationResourceLease$1(Continuation<? super OperationResourceLease$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new OperationResourceLease$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        return new F(kotlin.m.f33901a);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super F> continuation) {
        return ((OperationResourceLease$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
