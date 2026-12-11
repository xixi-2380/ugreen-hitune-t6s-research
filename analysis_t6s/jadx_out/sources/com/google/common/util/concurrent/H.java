package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class H {
    public static Executor d() {
        return DirectExecutor.INSTANCE;
    }

    public static Object g(Future future) {
        com.google.common.base.y.p(future, "Future was expected to be done: %s", future.isDone());
        return h(future);
    }

    public static Object h(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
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

    public static RunnableC1328p k(N n6, D4.k kVar, Executor executor) {
        RunnableC1328p runnableC1328p = new RunnableC1328p();
        runnableC1328p.f22109h = n6;
        runnableC1328p.f22110i = kVar;
        executor.getClass();
        if (executor != DirectExecutor.INSTANCE) {
            executor = new P(executor, runnableC1328p);
        }
        n6.f(runnableC1328p, executor);
        return runnableC1328p;
    }

    public abstract boolean a(AbstractC1327o abstractC1327o, C1315c c1315c, C1315c c1315c2);

    public abstract boolean b(AbstractC1327o abstractC1327o, Object obj, Object obj2);

    public abstract boolean c(AbstractC1327o abstractC1327o, C1326n c1326n, C1326n c1326n2);

    public abstract C1315c e(AbstractC1327o abstractC1327o);

    public abstract C1326n f(AbstractC1327o abstractC1327o);

    public abstract void i(C1326n c1326n, C1326n c1326n2);

    public abstract void j(C1326n c1326n, Thread thread);
}
