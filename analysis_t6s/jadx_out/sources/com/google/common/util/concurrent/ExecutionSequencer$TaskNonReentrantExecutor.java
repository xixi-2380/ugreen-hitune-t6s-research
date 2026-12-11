package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ExecutionSequencer$TaskNonReentrantExecutor extends AtomicReference<ExecutionSequencer$RunningState> implements Executor, Runnable {
    Executor delegate;
    E sequencer;
    Thread submitting;
    Runnable task;

    public /* synthetic */ ExecutionSequencer$TaskNonReentrantExecutor(Executor executor, E e10, D d10) {
        this(executor, e10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean trySetCancelled() {
        return compareAndSet(ExecutionSequencer$RunningState.NOT_RUN, ExecutionSequencer$RunningState.CANCELLED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean trySetStarted() {
        return compareAndSet(ExecutionSequencer$RunningState.NOT_RUN, ExecutionSequencer$RunningState.STARTED);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (get() == ExecutionSequencer$RunningState.CANCELLED) {
            this.delegate = null;
            return;
        }
        this.submitting = Thread.currentThread();
        try {
            throw null;
        } catch (Throwable th) {
            this.submitting = null;
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Thread.currentThread() == this.submitting) {
            throw null;
        }
        Runnable runnable = this.task;
        Objects.requireNonNull(runnable);
        this.task = null;
        runnable.run();
    }

    private ExecutionSequencer$TaskNonReentrantExecutor(Executor executor, E e10) {
        super(ExecutionSequencer$RunningState.NOT_RUN);
        this.delegate = executor;
    }
}
