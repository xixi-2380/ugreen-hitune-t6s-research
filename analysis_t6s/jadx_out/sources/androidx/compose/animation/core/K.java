package androidx.compose.animation.core;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f8155a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f8156b = new kotlinx.coroutines.sync.d();

    public static final void a(K k, J j) {
        AtomicReference atomicReference = k.f8155a;
        while (true) {
            J j2 = (J) atomicReference.get();
            if (j2 != null && j.f8153a.compareTo(j2.f8153a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(j2, j)) {
                    if (j2 != null) {
                        j2.f8154b.a(new MutationInterruptedException());
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == j2);
        }
    }

    public static Object b(K k, Function1 function1, Continuation continuation) {
        MutatePriority mutatePriority = MutatePriority.Default;
        k.getClass();
        return kotlinx.coroutines.D.l(new MutatorMutex$mutate$2(mutatePriority, k, function1, null), continuation);
    }
}
