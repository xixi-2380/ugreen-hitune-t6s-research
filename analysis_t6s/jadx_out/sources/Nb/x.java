package Nb;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3837a = Boolean.getBoolean("rx3.scheduler.use-nanotime");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f3838b;

    static {
        long nanos;
        long jLongValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        if ("seconds".equalsIgnoreCase(property)) {
            nanos = TimeUnit.SECONDS.toNanos(jLongValue);
        } else {
            nanos = "milliseconds".equalsIgnoreCase(property) ? TimeUnit.MILLISECONDS.toNanos(jLongValue) : TimeUnit.MINUTES.toNanos(jLongValue);
        }
        f3838b = nanos;
    }

    public static long a(TimeUnit timeUnit) {
        return !f3837a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract w b();

    public io.reactivex.rxjava3.disposables.b c(Runnable runnable) {
        return f(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public io.reactivex.rxjava3.disposables.b f(Runnable runnable, long j, TimeUnit timeUnit) {
        w wVarB = b();
        u uVar = new u(runnable, wVarB);
        wVarB.b(uVar, j, timeUnit);
        return uVar;
    }

    public io.reactivex.rxjava3.disposables.b g(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        w wVarB = b();
        Mb.d dVar = new Mb.d(runnable, wVarB);
        io.reactivex.rxjava3.disposables.b bVarC = wVarB.c(dVar, j, j2, timeUnit);
        return bVarC == EmptyDisposable.INSTANCE ? bVarC : dVar;
    }

    public void h() {
    }
}
