package com.ugreen.mimi.api;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade$disconnectDevice$2$1", f = "MimiFeatureFacade.kt", l = {142}, m = "invokeSuspend")
final class DefaultMimiFeatureFacade$disconnectDevice$2$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ String $deviceUniqueCode;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$disconnectDevice$2$1(d dVar, String str, Continuation<? super DefaultMimiFeatureFacade$disconnectDevice$2$1> continuation) {
        super(1, continuation);
        this.this$0 = dVar;
        this.$deviceUniqueCode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new DefaultMimiFeatureFacade$disconnectDevice$2$1(this.this$0, this.$deviceUniqueCode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        m mVar = m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        K9.b bVar = this.this$0.f29321o;
        if (bVar != null) {
            if (!bVar.f3082b.equals(this.$deviceUniqueCode)) {
                throw new IllegalStateException("Mimi session belongs to another device");
            }
            d dVar = this.this$0;
            this.label = 1;
            if (d.a(dVar, "Mimi device disconnected", this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((DefaultMimiFeatureFacade$disconnectDevice$2$1) create(continuation)).invokeSuspend(m.f33901a);
    }
}
