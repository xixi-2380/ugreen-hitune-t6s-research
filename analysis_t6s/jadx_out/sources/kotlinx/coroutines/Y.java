package kotlinx.coroutines;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Y extends X implements I {
    public final Executor c;

    public Y(Executor executor) {
        Method method;
        this.c = executor;
        Method method2 = kotlinx.coroutines.internal.c.f35277a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = kotlinx.coroutines.internal.c.f35277a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // kotlinx.coroutines.I
    public final void J(long j, C2122k c2122k) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            Ba.m mVar = new Ba.m(this, 17, c2122k, false);
            kotlin.coroutines.h hVar = c2122k.f35324e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(mVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                D.h(hVar, D.a("The task was rejected", e10));
            }
        }
        if (scheduledFutureSchedule != null) {
            c2122k.v(new C2118h(scheduledFutureSchedule, 0));
        } else {
            E.j.J(j, c2122k);
        }
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(kotlin.coroutines.h hVar, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e10) {
            D.h(hVar, D.a("The task was rejected", e10));
            L.f35055b.c0(hVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Y) && ((Y) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final String toString() {
        return this.c.toString();
    }

    @Override // kotlinx.coroutines.I
    public final N w(long j, Runnable runnable, kotlin.coroutines.h hVar) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                D.h(hVar, D.a("The task was rejected", e10));
            }
        }
        return scheduledFutureSchedule != null ? new M(scheduledFutureSchedule) : E.j.w(j, runnable, hVar);
    }
}
