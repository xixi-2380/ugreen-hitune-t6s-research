package io.mimi.sdk.core.internal.processing.recommendation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.processing.recommendation.RecommendationEngine$startImpl$1", f = "RecommendationEngine.kt", l = {47}, m = "invokeSuspend")
final class RecommendationEngine$startImpl$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ io.mimi.sdk.processing.o $processingSession;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationEngine$startImpl$1(j jVar, io.mimi.sdk.processing.o oVar, Continuation<? super RecommendationEngine$startImpl$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
        this.$processingSession = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new RecommendationEngine$startImpl$1(this.this$0, this.$processingSession, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            j jVar = this.this$0;
            p095h3.c cVar = jVar.c;
            io.mimi.sdk.processing.o processingSession = this.$processingSession;
            kotlin.jvm.internal.h.g(processingSession, "processingSession");
            jVar.f31509e = new l((c) cVar.f30783b, (t) ((Function1) cVar.c).invoke(processingSession));
            j jVar2 = this.this$0;
            kotlinx.coroutines.flow.internal.j jVar3 = jVar2.f31506a;
            i iVar = new i(jVar2);
            this.label = 1;
            if (jVar3.c(iVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((RecommendationEngine$startImpl$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
