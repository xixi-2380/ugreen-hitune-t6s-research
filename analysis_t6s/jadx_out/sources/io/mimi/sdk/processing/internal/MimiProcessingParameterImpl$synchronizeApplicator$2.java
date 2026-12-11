package io.mimi.sdk.processing.internal;

import io.mimi.sdk.processing.i;
import io.mimi.sdk.processing.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u000024\u0010\u0005\u001a0\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "Lkotlin/Function1;", "Lio/mimi/sdk/processing/j;", "Lkotlin/m;", "Lio/mimi/sdk/processing/internal/LockedParameterUpdater;", "lockedUpdater", "Lio/mimi/sdk/processing/i;", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/sdk/processing/i;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$synchronizeApplicator$2", f = "MimiProcessingParameterImpl.kt", l = {54}, m = "invokeSuspend")
final class MimiProcessingParameterImpl$synchronizeApplicator$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiProcessingParameterImpl$synchronizeApplicator$2(b bVar, Continuation<? super MimiProcessingParameterImpl$synchronizeApplicator$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        MimiProcessingParameterImpl$synchronizeApplicator$2 mimiProcessingParameterImpl$synchronizeApplicator$2 = new MimiProcessingParameterImpl$synchronizeApplicator$2(this.this$0, continuation);
        mimiProcessingParameterImpl$synchronizeApplicator$2.L$0 = obj;
        return mimiProcessingParameterImpl$synchronizeApplicator$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        Function1 function1 = (Function1) this.L$0;
        b bVar = this.this$0;
        this.label = 1;
        Object objD = bVar.d(((j) bVar.f31673e.f31322a.getValue()).f31680a, true, function1, this);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super i> continuation) {
        return ((MimiProcessingParameterImpl$synchronizeApplicator$2) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
