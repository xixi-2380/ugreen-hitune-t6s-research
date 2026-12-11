package io.mimi.sdk.testflow.activity;

import com.google.android.exoplayer2.P;
import io.mimi.sdk.processing.o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.activity.TestFlowViewModel$disableMimiProcessing$1", f = "TestFlowViewModel.kt", l = {256}, m = "invokeSuspend")
final class TestFlowViewModel$disableMimiProcessing$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestFlowViewModel$disableMimiProcessing$1(c cVar, Continuation<? super TestFlowViewModel$disableMimiProcessing$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestFlowViewModel$disableMimiProcessing$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            P p3 = this.this$0.f32041d;
            this.label = 1;
            o oVar = (o) p3.f20693b;
            if (oVar != null) {
                obj = oVar.b(this);
                if (obj != coroutineSingletons) {
                    obj = (p164mb.c) obj;
                }
            } else {
                obj = null;
            }
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        p164mb.c cVar = (p164mb.c) obj;
        if (cVar instanceof p164mb.a) {
            e.t(c.i(this.this$0).f4320a, 5, "Failed to disable Mimi Processing for hearing test: " + cVar, null);
        } else if (cVar instanceof p164mb.b) {
            e.t(c.i(this.this$0).f4320a, 3, "Mimi Processing was successfully disabled for hearing test", null);
        } else if (cVar == null) {
            e.t(c.i(this.this$0).f4320a, 3, "Mimi Processing was unavailable to disable", null);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestFlowViewModel$disableMimiProcessing$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
