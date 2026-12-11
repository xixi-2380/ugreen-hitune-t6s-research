package io.mimi.sdk.core.internal.processing.automatic;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/Result;", "Lio/mimi/sdk/core/internal/processing/automatic/d;", "<anonymous>", "()Lkotlin/Result;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.processing.automatic.AutomaticProcessingSessionFactoryImpl$tryCreate$voiceClarityController$1", f = "AutomaticProcessingSessionFactory.kt", l = {92}, m = "invokeSuspend")
final class AutomaticProcessingSessionFactoryImpl$tryCreate$voiceClarityController$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ b $processor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutomaticProcessingSessionFactoryImpl$tryCreate$voiceClarityController$1(b bVar, Continuation<? super AutomaticProcessingSessionFactoryImpl$tryCreate$voiceClarityController$1> continuation) {
        super(1, continuation);
        this.$processor = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AutomaticProcessingSessionFactoryImpl$tryCreate$voiceClarityController$1(this.$processor, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            this.label = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        return Result.m707boximpl(((Result) obj).getValue());
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Result<? extends d>> continuation) {
        return ((AutomaticProcessingSessionFactoryImpl$tryCreate$voiceClarityController$1) create(continuation)).invokeSuspend(m.f33901a);
    }
}
