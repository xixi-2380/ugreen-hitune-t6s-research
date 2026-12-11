package androidx.concurrent.futures;

import androidx.compose.foundation.text.o;
import com.facebook.hermes.intl.Constants;
import com.google.common.util.concurrent.N;
import com.quick.qt.analytics.pro.az;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f12561d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", Constants.CASEFIRST_FALSE));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f12562e = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p000a.a f12563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f12564g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f12565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f12566b;
    public volatile f c;

    static {
        p000a.a eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, az.av), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, az.aF), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, az.av));
            th = null;
        } catch (Throwable th) {
            th = th;
            eVar = new e();
        }
        f12563f = eVar;
        if (th != null) {
            f12562e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f12564g = new Object();
    }

    public static void b(g gVar) {
        f fVar;
        c cVar;
        c cVar2;
        c cVar3;
        do {
            fVar = gVar.c;
        } while (!f12563f.m(gVar, fVar, f.c));
        while (true) {
            cVar = null;
            if (fVar == null) {
                break;
            }
            Thread thread = fVar.f12559a;
            if (thread != null) {
                fVar.f12559a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f12560b;
        }
        do {
            cVar2 = gVar.f12566b;
        } while (!f12563f.k(gVar, cVar2, c.f12551d));
        while (true) {
            cVar3 = cVar;
            cVar = cVar2;
            if (cVar == null) {
                break;
            }
            cVar2 = cVar.c;
            cVar.c = cVar3;
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.c;
            c(cVar3.f12552a, cVar3.f12553b);
            cVar3 = cVar4;
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f12562e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object d(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th = ((a) obj).f12550a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof b) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f12564g) {
            return null;
        }
        return obj;
    }

    public static Object e(g gVar) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = gVar.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb2) {
        try {
            Object objE = e(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objE == this ? "this future" : String.valueOf(objE));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        a aVar;
        Object obj = this.f12565a;
        if (obj != null) {
            return false;
        }
        if (f12561d) {
            aVar = new a(new CancellationException("Future.cancel() was called."), z10);
        } else {
            aVar = z10 ? a.f12549b : a.c;
        }
        if (!f12563f.l(this, obj, aVar)) {
            return false;
        }
        b(this);
        return true;
    }

    @Override // com.google.common.util.concurrent.N
    public final void f(Runnable runnable, Executor executor) {
        executor.getClass();
        c cVar = this.f12566b;
        c cVar2 = c.f12551d;
        if (cVar != cVar2) {
            c cVar3 = new c(runnable, executor);
            do {
                cVar3.c = cVar;
                if (f12563f.k(this, cVar, cVar3)) {
                    return;
                } else {
                    cVar = this.f12566b;
                }
            } while (cVar != cVar2);
        }
        c(runnable, executor);
    }

    public final void g(f fVar) {
        fVar.f12559a = null;
        while (true) {
            f fVar2 = this.c;
            if (fVar2 == f.c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f12560b;
                if (fVar2.f12559a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f12560b = fVar4;
                    if (fVar3.f12559a == null) {
                    }
                } else if (!f12563f.m(this, fVar2, fVar4)) {
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        f fVar = f.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f12565a;
        if (obj != null) {
            return d(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar2 = this.c;
            if (fVar2 != fVar) {
                f fVar3 = new f();
                while (true) {
                    p000a.a aVar = f12563f;
                    aVar.g0(fVar3, fVar2);
                    if (aVar.m(this, fVar2, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f12565a;
                            if (obj2 != null) {
                                return d(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(fVar3);
                        break;
                    }
                    fVar2 = this.c;
                    if (fVar2 == fVar) {
                    }
                }
            }
            return d(this.f12565a);
        }
        while (nanos > 0) {
            Object obj3 = this.f12565a;
            if (obj3 != null) {
                return d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbV = o.v(j, "Waited ", " ");
        sbV.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbV.toString();
        if (nanos + 1000 < 0) {
            String strM = o.m(string3, " (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strM2 = strM + jConvert + " " + lowerCase;
                if (z10) {
                    strM2 = o.m(strM2, ",");
                }
                strM = o.m(strM2, " ");
            }
            if (z10) {
                strM = strM + nanos2 + " nanoseconds ";
            }
            string3 = o.m(strM, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(o.m(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(o.o(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f12565a instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f12565a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f12565a instanceof a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e10) {
                str = "Exception thrown from implementation: " + e10.getClass();
            }
            if (str != null && !str.isEmpty()) {
                o.B(sb2, "PENDING, info=[", str, "]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        f fVar = f.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f12565a;
            if (obj2 != null) {
                return d(obj2);
            }
            f fVar2 = this.c;
            if (fVar2 != fVar) {
                f fVar3 = new f();
                do {
                    p000a.a aVar = f12563f;
                    aVar.g0(fVar3, fVar2);
                    if (aVar.m(this, fVar2, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f12565a;
                            } else {
                                g(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return d(obj);
                    }
                    fVar2 = this.c;
                } while (fVar2 != fVar);
            }
            return d(this.f12565a);
        }
        throw new InterruptedException();
    }
}
