package com.jieli.component.thread;

import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PriorityExecutor extends ThreadPoolExecutor implements AutoCloseable {
    public static final int CORE_POOL_SIZE = 10;
    private static final int KEEP_ALIVE = 1;
    private static final int MAXIMUM_POOL_SIZE = 256;
    private static final AtomicLong TASK_SEQ = new AtomicLong(0);
    private static final ThreadFactory threadFactory = new ThreadFactory() { // from class: com.jieli.component.thread.PriorityExecutor.1
        private final AtomicInteger mCount = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "priorityThread#" + this.mCount.getAndIncrement());
        }
    };
    private static final Comparator<Runnable> FIFO = new Comparator<Runnable>() { // from class: com.jieli.component.thread.PriorityExecutor.2
        @Override // java.util.Comparator
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof PriorityRunnable) || !(runnable2 instanceof PriorityRunnable)) {
                return 0;
            }
            PriorityRunnable priorityRunnable = (PriorityRunnable) runnable;
            PriorityRunnable priorityRunnable2 = (PriorityRunnable) runnable2;
            int iOrdinal = priorityRunnable.priority.ordinal() - priorityRunnable2.priority.ordinal();
            return iOrdinal == 0 ? (int) (priorityRunnable.seq - priorityRunnable2.seq) : iOrdinal;
        }
    };
    private static final Comparator<Runnable> LIFO = new Comparator<Runnable>() { // from class: com.jieli.component.thread.PriorityExecutor.3
        @Override // java.util.Comparator
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof PriorityRunnable) || !(runnable2 instanceof PriorityRunnable)) {
                return 0;
            }
            PriorityRunnable priorityRunnable = (PriorityRunnable) runnable;
            PriorityRunnable priorityRunnable2 = (PriorityRunnable) runnable2;
            int iOrdinal = priorityRunnable.priority.ordinal() - priorityRunnable2.priority.ordinal();
            return iOrdinal == 0 ? (int) (priorityRunnable2.seq - priorityRunnable.seq) : iOrdinal;
        }
    };

    public PriorityExecutor() {
        this(true);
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
        if (runnable instanceof PriorityRunnable) {
            ((PriorityRunnable) runnable).seq = TASK_SEQ.getAndIncrement();
        }
        super.execute(runnable);
    }

    public boolean isBusy() {
        return getActiveCount() >= getCorePoolSize();
    }

    public PriorityExecutor(boolean z10) {
        this(10, z10);
    }

    public PriorityExecutor(int i3, boolean z10) {
        this(i3, 256, 1L, TimeUnit.SECONDS, new PriorityBlockingQueue(256, z10 ? FIFO : LIFO), threadFactory);
    }

    public PriorityExecutor(int i3, int i10, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory2) {
        super(i3, i10, j, timeUnit, blockingQueue, threadFactory2);
    }
}
