package io.mimi.sdk.processing.internal.suspension;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/processing/internal/suspension/b;", "it", "Lmb/c;", "<anonymous>", "(Lio/mimi/sdk/processing/internal/suspension/b;)Lmb/c;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.processing.internal.suspension.SessionSuspender$suspend$2", f = "SessionSuspender.kt", l = {13}, m = "invokeSuspend")
final class SessionSuspender$suspend$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public SessionSuspender$suspend$2(Continuation<? super SessionSuspender$suspend$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        SessionSuspender$suspend$2 sessionSuspender$suspend$2 = new SessionSuspender$suspend$2(continuation);
        sessionSuspender$suspend$2.L$0 = obj;
        return sessionSuspender$suspend$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(b bVar, Continuation<? super p164mb.c> continuation) {
        return ((SessionSuspender$suspend$2) create(bVar, continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return obj;
        }
        f.b(obj);
        b bVar = (b) this.L$0;
        this.label = 1;
        Object objC = bVar.c(this);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }
}
