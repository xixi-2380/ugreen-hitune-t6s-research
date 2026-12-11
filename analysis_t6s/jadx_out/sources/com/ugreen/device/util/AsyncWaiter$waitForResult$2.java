package com.ugreen.device.util;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/B;", "Lkotlin/Result;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.util.AsyncWaiter$waitForResult$2", f = "AsyncWaiter.kt", l = {23}, m = "invokeSuspend")
final class AsyncWaiter$waitForResult$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ a this$0;

    public AsyncWaiter$waitForResult$2(a aVar, Continuation<? super AsyncWaiter$waitForResult$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new AsyncWaiter$waitForResult$2(null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        return Result.m707boximpl(Result.m708constructorimpl(obj));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<Object>> continuation) {
        return ((AsyncWaiter$waitForResult$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
