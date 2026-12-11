package kotlinx.coroutines.reactive;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;
import kotlinx.coroutines.AbstractC2054a;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AbstractC2054a implements Ae.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35346d = AtomicLongFieldUpdater.newUpdater(c.class, "requested$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35347e = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "producer$volatile");
    private volatile boolean cancellationRequested;
    private volatile /* synthetic */ Object producer$volatile;
    private volatile /* synthetic */ long requested$volatile;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final void m0(c cVar, Continuation continuation) {
        FlowSubscription$flowProcessing$1 flowSubscription$flowProcessing$1;
        cVar.getClass();
        if (continuation instanceof FlowSubscription$flowProcessing$1) {
            flowSubscription$flowProcessing$1 = (FlowSubscription$flowProcessing$1) continuation;
            int i3 = flowSubscription$flowProcessing$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowSubscription$flowProcessing$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowSubscription$flowProcessing$1 = new FlowSubscription$flowProcessing$1(cVar, continuation);
            }
        } else {
            flowSubscription$flowProcessing$1 = new FlowSubscription$flowProcessing$1(cVar, continuation);
        }
        Object obj = flowSubscription$flowProcessing$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowSubscription$flowProcessing$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                flowSubscription$flowProcessing$1.L$0 = cVar;
                flowSubscription$flowProcessing$1.label = 1;
                throw null;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c cVar2 = (c) flowSubscription$flowProcessing$1.L$0;
            kotlin.f.b(obj);
            try {
                cVar2.getClass();
                throw null;
            } catch (Throwable th) {
                D.u(th, cVar2.c);
            }
        } catch (Throwable th2) {
            if (cVar.cancellationRequested && !cVar.isActive() && th2 == cVar.n()) {
                return;
            }
            try {
                throw null;
            } catch (Throwable th3) {
                kotlin.d.a(th2, th3);
                D.u(th2, cVar.c);
            }
        }
    }

    @Override // Ae.d
    public final void cancel() {
        this.cancellationRequested = true;
        a(null);
    }

    @Override // Ae.d
    public final void request(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        Continuation continuation;
        if (j <= 0) {
            return;
        }
        do {
            atomicLongFieldUpdater = f35346d;
            j2 = atomicLongFieldUpdater.get(this);
            j3 = j2 + j;
            if (j3 <= 0) {
                j3 = Long.MAX_VALUE;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j3));
        if (j2 <= 0) {
            do {
                continuation = (Continuation) f35347e.getAndSet(this, null);
            } while (continuation == null);
            continuation.resumeWith(Result.m708constructorimpl(m.f33901a));
        }
    }
}
