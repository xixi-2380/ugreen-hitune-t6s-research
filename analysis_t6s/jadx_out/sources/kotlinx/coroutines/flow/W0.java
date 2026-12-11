package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class W0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2084j f35198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f35199b;

    public W0(InterfaceC2084j interfaceC2084j, Function2 function2) {
        this.f35198a = interfaceC2084j;
        this.f35199b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.SafeCollector] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    public final Object b(ContinuationImpl continuationImpl) {
        SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$1;
        SafeCollector safeCollector;
        W0 w3;
        if (continuationImpl instanceof SubscribedFlowCollector$onSubscription$1) {
            subscribedFlowCollector$onSubscription$1 = (SubscribedFlowCollector$onSubscription$1) continuationImpl;
            int i3 = subscribedFlowCollector$onSubscription$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                subscribedFlowCollector$onSubscription$1.label = i3 - Integer.MIN_VALUE;
            } else {
                subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, continuationImpl);
            }
        } else {
            subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, continuationImpl);
        }
        Object obj = subscribedFlowCollector$onSubscription$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r3 = subscribedFlowCollector$onSubscription$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (r3 == 0) {
                kotlin.f.b(obj);
                safeCollector = new SafeCollector(this.f35198a, subscribedFlowCollector$onSubscription$1.getContext());
                Function2 function2 = this.f35199b;
                subscribedFlowCollector$onSubscription$1.L$0 = this;
                subscribedFlowCollector$onSubscription$1.L$1 = safeCollector;
                subscribedFlowCollector$onSubscription$1.label = 1;
                if (function2.invoke(safeCollector, subscribedFlowCollector$onSubscription$1) != coroutineSingletons) {
                    w3 = this;
                }
                return coroutineSingletons;
            }
            if (r3 != 1) {
                if (r3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            safeCollector = (SafeCollector) subscribedFlowCollector$onSubscription$1.L$1;
            w3 = (W0) subscribedFlowCollector$onSubscription$1.L$0;
            kotlin.f.b(obj);
            safeCollector.releaseIntercepted();
            InterfaceC2084j interfaceC2084j = w3.f35198a;
            r3 = interfaceC2084j instanceof W0;
            if (r3 != 0) {
                subscribedFlowCollector$onSubscription$1.L$0 = null;
                subscribedFlowCollector$onSubscription$1.L$1 = null;
                subscribedFlowCollector$onSubscription$1.label = 2;
                if (((W0) interfaceC2084j).b(subscribedFlowCollector$onSubscription$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return mVar;
        } catch (Throwable th) {
            r3.releaseIntercepted();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        return this.f35198a.emit(obj, continuation);
    }
}
