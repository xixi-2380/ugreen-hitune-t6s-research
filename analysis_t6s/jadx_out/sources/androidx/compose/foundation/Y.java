package androidx.compose.foundation;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f8387a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f8388b = new kotlinx.coroutines.sync.d();

    public static final void a(Y y6, X x) {
        AtomicReference atomicReference = y6.f8387a;
        while (true) {
            X x8 = (X) atomicReference.get();
            if (x8 != null && x.f8385a.compareTo(x8.f8385a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(x8, x)) {
                    if (x8 != null) {
                        x8.f8386b.a(new MutationInterruptedException());
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == x8);
        }
    }

    public final Object b(MutatePriority mutatePriority, Function1 function1, ContinuationImpl continuationImpl) {
        return kotlinx.coroutines.D.l(new MutatorMutex$mutate$2(mutatePriority, this, function1, null), continuationImpl);
    }

    public final Object c(Object obj, MutatePriority mutatePriority, Function2 function2, SuspendLambda suspendLambda) {
        return kotlinx.coroutines.D.l(new MutatorMutex$mutateWith$2(mutatePriority, this, function2, obj, null), suspendLambda);
    }
}
