package io.mimi.sdk.testflow.steps.explanation;

import Db.I;
import Db.l0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.steps.explanation.TestExplanationStep$startHte$1", f = "TestExplanationStep.kt", l = {226}, m = "invokeSuspend")
final class TestExplanationStep$startHte$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestExplanationStep$startHte$1(c cVar, Continuation<? super TestExplanationStep$startHte$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestExplanationStep$startHte$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            io.mimi.sdk.testflow.hte.c cVar = this.this$0.f32253l;
            this.label = 1;
            objA = cVar.a(this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objA = ((Result) obj).getValue();
        }
        if (Result.m714isFailureimpl(objA)) {
            objA = null;
        }
        if (kotlin.jvm.internal.h.b(objA, Boolean.TRUE)) {
            io.mimi.sdk.testflow.shared.interruption.monitor.f fVar = this.this$0.f32264y;
            if (fVar == null) {
                kotlin.jvm.internal.h.n("phoneVolumeChangeMonitor");
                throw null;
            }
            fVar.a();
        } else {
            c cVar2 = this.this$0;
            y[] yVarArr = c.f32252A;
            cVar2.getClass();
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(cVar2, c.f32252A[0]).f4320a, 5, "Failed to start HTE", null);
            Ib.a aVar = this.this$0.f32258q;
            aVar.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new I(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar.f2764a))), null);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestExplanationStep$startHte$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
