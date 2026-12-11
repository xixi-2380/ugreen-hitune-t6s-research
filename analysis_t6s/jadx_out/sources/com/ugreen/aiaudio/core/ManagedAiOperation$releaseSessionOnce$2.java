package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.G;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/aiaudio/contract/G;", "Lkotlin/m;", "<anonymous>", "()Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.core.ManagedAiOperation$releaseSessionOnce$2", f = "ManagedAiOperation.kt", l = {HttpStatusCodesKt.HTTP_UNPROCESSABLE_ENTITY}, m = "invokeSuspend")
final class ManagedAiOperation$releaseSessionOnce$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ e $value;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedAiOperation$releaseSessionOnce$2(e eVar, Continuation<? super ManagedAiOperation$releaseSessionOnce$2> continuation) {
        super(1, continuation);
        this.$value = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new ManagedAiOperation$releaseSessionOnce$2(this.$value, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        e eVar = this.$value;
        this.label = 1;
        Object objA = eVar.a(this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super G> continuation) {
        return ((ManagedAiOperation$releaseSessionOnce$2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
