package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f13592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f13593b;
    public Runnable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13594d;

    public E(Executor executor) {
        kotlin.jvm.internal.h.g(executor, "executor");
        this.f13592a = executor;
        this.f13593b = new ArrayDeque();
        this.f13594d = new Object();
    }

    public final void a() {
        synchronized (this.f13594d) {
            Object objPoll = this.f13593b.poll();
            Runnable runnable = (Runnable) objPoll;
            this.c = runnable;
            if (objPoll != null) {
                this.f13592a.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        kotlin.jvm.internal.h.g(command, "command");
        synchronized (this.f13594d) {
            this.f13593b.offer(new A0.a(19, command, this));
            if (this.c == null) {
                a();
            }
        }
    }
}
