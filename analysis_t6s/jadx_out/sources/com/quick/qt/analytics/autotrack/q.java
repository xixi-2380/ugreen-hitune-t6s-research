package com.quick.qt.analytics.autotrack;

import androidx.appcompat.widget.d1;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23788a = "QT.ThreadUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Integer, Map<Integer, ExecutorService>> f23789b = new HashMap();
    private static final byte c = -1;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class a extends LinkedBlockingQueue<Runnable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile b f23790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23791b;

        public a() {
            this.f23791b = Integer.MAX_VALUE;
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(Runnable runnable) {
            if (this.f23791b > size() || this.f23790a == null || this.f23790a.getPoolSize() >= this.f23790a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }

        public a(boolean z10) {
            this.f23791b = Integer.MAX_VALUE;
            if (z10) {
                this.f23791b = 0;
            }
        }

        public a(int i3) {
            this.f23791b = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class b extends ThreadPoolExecutor implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f23792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a f23793b;

        public b(int i3, int i10, long j, TimeUnit timeUnit, a aVar, ThreadFactory threadFactory) {
            super(i3, i10, j, timeUnit, aVar, threadFactory);
            this.f23792a = new AtomicInteger();
            aVar.f23790a = this;
            this.f23793b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ExecutorService b(int i3, int i10) {
            return i3 != -1 ? new b(i3, i3, 0L, TimeUnit.MILLISECONDS, new a(), new c(d1.m(i3, "fixed(", ")"), i10)) : new b(1, 1, 0L, TimeUnit.MILLISECONDS, new a(), new c("single", i10));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            this.f23792a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            boolean zIsTerminated;
            if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
                return;
            }
            shutdown();
            boolean z10 = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z10) {
                        shutdownNow();
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (isShutdown()) {
                return;
            }
            this.f23792a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                UMRTLog.i(q.f23788a, "This will not happen!");
                this.f23793b.offer(runnable);
            } catch (Throwable unused2) {
                this.f23792a.decrementAndGet();
            }
        }

        private int a() {
            return this.f23792a.get();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class c extends AtomicLong implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AtomicInteger f23794a = new AtomicInteger(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23795b;
        private final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f23796d;

        public c(String str, int i3) {
            this(str, i3, false);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f23795b + getAndIncrement()) { // from class: com.quick.qt.analytics.autotrack.q.c.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        super.run();
                    } catch (Throwable unused) {
                        UMRTLog.i("ThreadUtils", "Request threw uncaught throwable");
                    }
                }
            };
            thread.setDaemon(this.f23796d);
            thread.setPriority(this.c);
            return thread;
        }

        public c(String str, int i3, boolean z10) {
            StringBuilder sbR = D0.c.r(str, "-pool-");
            sbR.append(f23794a.getAndIncrement());
            sbR.append("-thread-");
            this.f23795b = sbR.toString();
            this.c = i3;
            this.f23796d = z10;
        }
    }

    public static ExecutorService a() {
        return b(-1);
    }

    private static ExecutorService b(int i3) {
        return a(i3, 5);
    }

    public static ExecutorService a(int i3) {
        return a(-1, i3);
    }

    private static ExecutorService a(int i3, int i10) {
        ExecutorService executorServiceB;
        Map<Integer, Map<Integer, ExecutorService>> map = f23789b;
        synchronized (map) {
            try {
                Map<Integer, ExecutorService> map2 = map.get(Integer.valueOf(i3));
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorServiceB = b.b(i3, i10);
                    concurrentHashMap.put(Integer.valueOf(i10), executorServiceB);
                    map.put(Integer.valueOf(i3), concurrentHashMap);
                } else {
                    executorServiceB = map2.get(Integer.valueOf(i10));
                    if (executorServiceB == null) {
                        executorServiceB = b.b(i3, i10);
                        map2.put(Integer.valueOf(i10), executorServiceB);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorServiceB;
    }
}
