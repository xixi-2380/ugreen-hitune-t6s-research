package com.jieli.component.thread;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PriorityRunnable implements Runnable {
    public final Priority priority;
    private final Runnable runnable;
    long seq;

    public PriorityRunnable(Runnable runnable) {
        this(null, runnable);
    }

    public long getSeq() {
        return this.seq;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.runnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    public PriorityRunnable(Priority priority, Runnable runnable) {
        this.priority = priority == null ? Priority.Normal : priority;
        this.runnable = runnable;
    }
}
