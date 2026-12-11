package io.mimi.sdk.core.internal.processing.recommendation.action;

import io.mimi.sdk.processing.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lio/mimi/sdk/processing/i;", "<anonymous>", "()Lio/mimi/sdk/processing/i;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.processing.recommendation.action.RecommendationsKt$recommendUserDefaults$3", f = "Recommendations.kt", l = {24}, m = "invokeSuspend")
final class RecommendationsKt$recommendUserDefaults$3 extends SuspendLambda implements Function1 {
    final /* synthetic */ p118ib.a $this_recommendUserDefaults;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationsKt$recommendUserDefaults$3(p118ib.a aVar, Continuation<? super RecommendationsKt$recommendUserDefaults$3> continuation) {
        super(1, continuation);
        this.$this_recommendUserDefaults = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new RecommendationsKt$recommendUserDefaults$3(this.$this_recommendUserDefaults, continuation);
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
        io.mimi.sdk.processing.internal.suspension.c cVar = this.$this_recommendUserDefaults.f31140b;
        Boolean bool = Boolean.TRUE;
        this.label = 1;
        Object objE = cVar.e(bool, this);
        return objE == coroutineSingletons ? coroutineSingletons : objE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super i> continuation) {
        return ((RecommendationsKt$recommendUserDefaults$3) create(continuation)).invokeSuspend(m.f33901a);
    }
}
