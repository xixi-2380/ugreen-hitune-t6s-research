package io.mimi.sdk.testflow.shared.interruption.monitor;

import io.mimi.sdk.testflow.shared.interruption.i;
import io.mimi.sdk.testflow.util.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.channels.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/p;", "Lio/mimi/sdk/testflow/shared/interruption/monitor/e;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.shared.interruption.monitor.HeadphoneConnectivityMonitor$events$1", f = "HeadphoneConnectivityMonitor.kt", l = {28}, m = "invokeSuspend")
final class HeadphoneConnectivityMonitor$events$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadphoneConnectivityMonitor$events$1(b bVar, Continuation<? super HeadphoneConnectivityMonitor$events$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(p pVar, boolean z10) {
        if (z10) {
            pVar.g(new c(i.class));
        } else {
            pVar.g(new d(i.f32183a));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        HeadphoneConnectivityMonitor$events$1 headphoneConnectivityMonitor$events$1 = new HeadphoneConnectivityMonitor$events$1(this.this$0, continuation);
        headphoneConnectivityMonitor$events$1.L$0 = obj;
        return headphoneConnectivityMonitor$events$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            final p pVar = (p) this.L$0;
            this.this$0.f32187a.e(new g() { // from class: io.mimi.sdk.testflow.shared.interruption.monitor.a
                @Override // io.mimi.sdk.testflow.util.g
                public final void a(boolean z10) {
                    HeadphoneConnectivityMonitor$events$1.invokeSuspend$lambda$0(pVar, z10);
                }
            });
            final b bVar = this.this$0;
            p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.interruption.monitor.HeadphoneConnectivityMonitor$events$1.2
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m645invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m645invoke() {
                    bVar.f32187a.f();
                }
            };
            this.label = 1;
            if (l.d(pVar, aVar, this) == coroutineSingletons) {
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
    public final Object invoke(p pVar, Continuation<? super m> continuation) {
        return ((HeadphoneConnectivityMonitor$events$1) create(pVar, continuation)).invokeSuspend(m.f33901a);
    }
}
