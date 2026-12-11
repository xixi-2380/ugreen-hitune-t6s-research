package io.mimi.sdk.testflow.shared.interruption;

import androidx.compose.ui.platform.Z0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.X;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.shared.interruption.InterruptionRepository$start$1", f = "InterruptionRepository.kt", l = {62}, m = "invokeSuspend")
final class InterruptionRepository$start$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<InterfaceC2082i> $monitorFlows;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InterruptionRepository$start$1(List<? extends InterfaceC2082i> list, h hVar, Continuation<? super InterruptionRepository$start$1> continuation) {
        super(2, continuation);
        this.$monitorFlows = list;
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new InterruptionRepository$start$1(this.$monitorFlows, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            List<InterfaceC2082i> list = this.$monitorFlows;
            int i10 = X.f35200a;
            kotlinx.coroutines.flow.internal.j jVar = new kotlinx.coroutines.flow.internal.j(list, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
            Z0 z10 = new Z0(this.this$0, 16);
            this.label = 1;
            if (jVar.c(z10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((InterruptionRepository$start$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
