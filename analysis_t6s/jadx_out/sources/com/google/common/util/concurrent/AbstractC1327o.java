package com.google.common.util.concurrent;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.hermes.intl.Constants;
import com.quick.qt.analytics.pro.az;
import java.util.Locale;
import java.util.Objects;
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

/* JADX INFO: renamed from: com.google.common.util.concurrent.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1327o extends p125j5.a implements N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f22103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final M f22104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final H f22105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f22106g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f22107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile C1315c f22108b;
    public volatile C1326n c;

    static {
        boolean z10;
        Throwable th;
        H c1318f;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", Constants.CASEFIRST_FALSE));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f22103d = z10;
        f22104e = new M(AbstractC1327o.class);
        Throwable th2 = null;
        try {
            c1318f = new C1325m();
            th = null;
        } catch (Error | Exception e10) {
            th = e10;
            try {
                c1318f = new C1316d(AtomicReferenceFieldUpdater.newUpdater(C1326n.class, Thread.class, az.av), AtomicReferenceFieldUpdater.newUpdater(C1326n.class, C1326n.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1327o.class, C1326n.class, az.aF), AtomicReferenceFieldUpdater.newUpdater(AbstractC1327o.class, C1315c.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1327o.class, Object.class, az.av));
            } catch (Error | Exception e11) {
                th2 = e11;
                c1318f = new C1318f();
            }
        }
        f22105f = c1318f;
        if (th2 != null) {
            M m2 = f22104e;
            Logger loggerA = m2.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            m2.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        f22106g = new Object();
    }

    public static void d(AbstractC1327o abstractC1327o, boolean z10) {
        C1315c c1315c = null;
        while (true) {
            for (C1326n c1326nF = f22105f.f(abstractC1327o); c1326nF != null; c1326nF = c1326nF.f22102b) {
                Thread thread = c1326nF.f22101a;
                if (thread != null) {
                    c1326nF.f22101a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z10) {
                z10 = false;
            }
            abstractC1327o.b();
            C1315c c1315c2 = c1315c;
            C1315c c1315cE = f22105f.e(abstractC1327o);
            C1315c c1315c3 = c1315c2;
            while (c1315cE != null) {
                C1315c c1315c4 = c1315cE.c;
                c1315cE.c = c1315c3;
                c1315c3 = c1315cE;
                c1315cE = c1315c4;
            }
            while (c1315c3 != null) {
                c1315c = c1315c3.c;
                Runnable runnable = c1315c3.f22088a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC1317e) {
                    RunnableC1317e runnableC1317e = (RunnableC1317e) runnable;
                    abstractC1327o = runnableC1317e.f22094a;
                    if (abstractC1327o.f22107a == runnableC1317e) {
                        if (f22105f.b(abstractC1327o, runnableC1317e, h(runnableC1317e.f22095b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c1315c3.f22089b;
                    Objects.requireNonNull(executor);
                    e(runnable, executor);
                }
                c1315c3 = c1315c;
            }
            return;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f22104e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof C1313a) {
            Throwable th = ((C1313a) obj).f22084b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C1314b) {
            throw new ExecutionException(((C1314b) obj).f22086a);
        }
        if (obj == f22106g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(N n6) {
        Object obj;
        Throwable th;
        if (n6 instanceof InterfaceC1319g) {
            Object c1313a = ((AbstractC1327o) n6).f22107a;
            if (c1313a instanceof C1313a) {
                C1313a c1313a2 = (C1313a) c1313a;
                if (c1313a2.f22083a) {
                    c1313a = c1313a2.f22084b != null ? new C1313a(c1313a2.f22084b, false) : C1313a.f22082d;
                }
            }
            Objects.requireNonNull(c1313a);
            return c1313a;
        }
        if (n6 instanceof p125j5.a) {
            AbstractC1327o abstractC1327o = (AbstractC1327o) ((p125j5.a) n6);
            if (abstractC1327o instanceof InterfaceC1319g) {
                Object obj2 = abstractC1327o.f22107a;
                th = obj2 instanceof C1314b ? ((C1314b) obj2).f22086a : null;
                if (th != null) {
                    return new C1314b(th);
                }
            } else {
                abstractC1327o.getClass();
            }
            if (th != null) {
                return new C1314b(th);
            }
        }
        boolean zIsCancelled = n6.isCancelled();
        boolean z10 = true;
        if ((!f22103d) && zIsCancelled) {
            C1313a c1313a3 = C1313a.f22082d;
            Objects.requireNonNull(c1313a3);
            return c1313a3;
        }
        boolean z11 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = n6.get();
                        break;
                    } catch (Error e10) {
                        e = e10;
                        return new C1314b(e);
                    }
                } catch (InterruptedException unused) {
                    z11 = z10;
                } catch (Throwable th2) {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e11) {
                e = e11;
                return new C1314b(e);
            } catch (CancellationException e12) {
                if (zIsCancelled) {
                    return new C1313a(e12, false);
                }
                return new C1314b(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + n6, e12));
            } catch (ExecutionException e13) {
                if (!zIsCancelled) {
                    return new C1314b(e13.getCause());
                }
                return new C1313a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + n6, e13), false);
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? f22106g : obj;
        }
        return new C1313a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + n6), false);
    }

    public final void a(StringBuilder sb2) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (ExecutionException e10) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e10.getCause());
                sb2.append("]");
                return;
            } catch (Exception e11) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e11.getClass());
                sb2.append(" thrown from get()]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        c(sb2, obj);
        sb2.append("]");
    }

    public final void c(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        C1313a c1313a;
        Object obj = this.f22107a;
        if (!(obj == null) && !(obj instanceof RunnableC1317e)) {
            return false;
        }
        if (f22103d) {
            c1313a = new C1313a(new CancellationException("Future.cancel() was called."), z10);
        } else {
            c1313a = z10 ? C1313a.c : C1313a.f22082d;
            Objects.requireNonNull(c1313a);
        }
        AbstractC1327o abstractC1327o = this;
        boolean z11 = false;
        while (true) {
            if (f22105f.b(abstractC1327o, obj, c1313a)) {
                d(abstractC1327o, z10);
                if (obj instanceof RunnableC1317e) {
                    N n6 = ((RunnableC1317e) obj).f22095b;
                    if (n6 instanceof InterfaceC1319g) {
                        abstractC1327o = (AbstractC1327o) n6;
                        obj = abstractC1327o.f22107a;
                        if ((obj == null) | (obj instanceof RunnableC1317e)) {
                            z11 = true;
                        }
                    } else {
                        n6.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC1327o.f22107a;
            if (!(obj instanceof RunnableC1317e)) {
                return z11;
            }
        }
    }

    @Override // com.google.common.util.concurrent.N
    public void f(Runnable runnable, Executor executor) {
        C1315c c1315c;
        C1315c c1315c2 = C1315c.f22087d;
        com.google.common.base.y.l(executor, "Executor was null.");
        if (!isDone() && (c1315c = this.f22108b) != c1315c2) {
            C1315c c1315c3 = new C1315c(runnable, executor);
            do {
                c1315c3.c = c1315c;
                if (f22105f.a(this, c1315c, c1315c3)) {
                    return;
                } else {
                    c1315c = this.f22108b;
                }
            } while (c1315c != c1315c2);
        }
        e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z10;
        long j2;
        C1326n c1326n = C1326n.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f22107a;
        if ((obj != null) && (!(obj instanceof RunnableC1317e))) {
            return g(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1326n c1326n2 = this.c;
            if (c1326n2 != c1326n) {
                C1326n c1326n3 = new C1326n();
                z10 = true;
                while (true) {
                    H h10 = f22105f;
                    h10.i(c1326n3, c1326n2);
                    if (h10.c(this, c1326n2, c1326n3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                j(c1326n3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f22107a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC1317e))) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(c1326n3);
                        break;
                    }
                    long j9 = j3;
                    c1326n2 = this.c;
                    if (c1326n2 != c1326n) {
                        j3 = j9;
                    }
                }
            }
            Object obj3 = this.f22107a;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        z10 = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.f22107a;
            if ((obj4 != null ? z10 : false) && (!(obj4 instanceof RunnableC1317e))) {
                return g(obj4);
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
        StringBuilder sbV = androidx.compose.foundation.text.o.v(j, "Waited ", " ");
        sbV.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbV.toString();
        if (nanos + 1000 < j2) {
            String strM = androidx.compose.foundation.text.o.m(string3, " (plus ");
            long j10 = -nanos;
            long jConvert = timeUnit.convert(j10, TimeUnit.NANOSECONDS);
            long nanos2 = j10 - timeUnit.toNanos(jConvert);
            boolean z11 = (jConvert == j2 || nanos2 > 1000) ? z10 : false;
            if (jConvert > j2) {
                String strM2 = strM + jConvert + " " + lowerCase;
                if (z11) {
                    strM2 = androidx.compose.foundation.text.o.m(strM2, ",");
                }
                strM = androidx.compose.foundation.text.o.m(strM2, " ");
            }
            if (z11) {
                strM = strM + nanos2 + " nanoseconds ";
            }
            string3 = androidx.compose.foundation.text.o.m(strM, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(androidx.compose.foundation.text.o.m(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(androidx.compose.foundation.text.o.o(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean isCancelled() {
        return this.f22107a instanceof C1313a;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f22107a;
        return (!(obj instanceof RunnableC1317e)) & (obj != null);
    }

    public final void j(C1326n c1326n) {
        c1326n.f22101a = null;
        while (true) {
            C1326n c1326n2 = this.c;
            if (c1326n2 == C1326n.c) {
                return;
            }
            C1326n c1326n3 = null;
            while (c1326n2 != null) {
                C1326n c1326n4 = c1326n2.f22102b;
                if (c1326n2.f22101a != null) {
                    c1326n3 = c1326n2;
                } else if (c1326n3 != null) {
                    c1326n3.f22102b = c1326n4;
                    if (c1326n3.f22101a == null) {
                    }
                } else if (!f22105f.c(this, c1326n2, c1326n4)) {
                }
                c1326n2 = c1326n4;
            }
            return;
        }
    }

    public boolean k(Throwable th) {
        th.getClass();
        if (!f22105f.b(this, null, new C1314b(th))) {
            return false;
        }
        d(this, false);
        return true;
    }

    public final String toString() {
        String strI;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f22107a;
            if (obj instanceof RunnableC1317e) {
                sb2.append(", setFuture=[");
                N n6 = ((RunnableC1317e) obj).f22095b;
                try {
                    if (n6 == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(n6);
                    }
                } catch (Exception e10) {
                    e = e10;
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e.getClass());
                } catch (StackOverflowError e11) {
                    e = e11;
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strI = i();
                    if (strI == null || strI.isEmpty()) {
                        strI = null;
                    }
                } catch (Exception | StackOverflowError e12) {
                    strI = "Exception thrown from implementation: " + e12.getClass();
                }
                if (strI != null) {
                    androidx.compose.foundation.text.o.B(sb2, ", info=[", strI, "]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                a(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        C1326n c1326n = C1326n.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f22107a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC1317e))) {
                return g(obj2);
            }
            C1326n c1326n2 = this.c;
            if (c1326n2 != c1326n) {
                C1326n c1326n3 = new C1326n();
                do {
                    H h10 = f22105f;
                    h10.i(c1326n3, c1326n2);
                    if (h10.c(this, c1326n2, c1326n3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f22107a;
                            } else {
                                j(c1326n3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC1317e))));
                        return g(obj);
                    }
                    c1326n2 = this.c;
                } while (c1326n2 != c1326n);
            }
            Object obj3 = this.f22107a;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
