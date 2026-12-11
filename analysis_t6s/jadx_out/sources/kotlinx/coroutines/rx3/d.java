package kotlinx.coroutines.rx3;

import Nb.w;
import Nb.x;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.D;
import kotlinx.coroutines.y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends x {
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(d.class, "workerCounter$volatile");
    private volatile /* synthetic */ long workerCounter$volatile;

    @Override // Nb.x
    public final w b() {
        c.getAndIncrement(this);
        G2.a.H(null, new y0(null));
        throw null;
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [T, kotlinx.coroutines.N] */
    @Override // Nb.x
    public final io.reactivex.rxjava3.disposables.b f(Runnable runnable, long j, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j);
        Function1 function1 = new Function1() { // from class: kotlinx.coroutines.rx3.DispatcherScheduler$scheduleDirect$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Runnable invoke(Function1 function2) {
                return new c(this.this$0, function2);
            }
        };
        kotlinx.coroutines.internal.e eVar = null;
        kotlin.coroutines.h hVar = eVar.f35280a;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Runnable runnable2 = (Runnable) function1.invoke(new RxSchedulerKt$scheduleTask$toSchedule$1(io.reactivex.rxjava3.disposables.b.d(new j(ref$ObjectRef, 0)), hVar, runnable));
        if (!D.x(null)) {
            EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
            throw null;
        }
        if (millis <= 0) {
            runnable2.run();
            throw null;
        }
        ref$ObjectRef.element = D.q(hVar).w(millis, runnable2, hVar);
        throw null;
    }

    @Override // Nb.x
    public final void h() {
        throw null;
    }

    public final String toString() {
        throw null;
    }
}
