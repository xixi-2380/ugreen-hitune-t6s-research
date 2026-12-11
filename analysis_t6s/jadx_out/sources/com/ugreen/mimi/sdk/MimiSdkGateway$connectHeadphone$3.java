package com.ugreen.mimi.sdk;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWa/c;", "<anonymous>", "()LWa/c;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.sdk.MimiSdkGateway$connectHeadphone$3", f = "MimiSdkGateway.kt", l = {}, m = "invokeSuspend")
final class MimiSdkGateway$connectHeadphone$3 extends SuspendLambda implements Function1 {
    int label;

    public MimiSdkGateway$connectHeadphone$3(Continuation<? super MimiSdkGateway$connectHeadphone$3> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new MimiSdkGateway$connectHeadphone$3(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        return new Wa.c();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Wa.c> continuation) {
        return ((MimiSdkGateway$connectHeadphone$3) create(continuation)).invokeSuspend(m.f33901a);
    }
}
