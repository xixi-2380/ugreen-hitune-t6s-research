package U2;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5144b;
    public final AtomicInteger c;

    public k(String str, int i3) {
        this.f5143a = i3;
        switch (i3) {
            case 1:
                this.f5144b = str;
                this.c = new AtomicInteger(1);
                break;
            default:
                this.f5144b = str;
                this.c = new AtomicInteger(1);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f5143a) {
            case 0:
                kotlin.jvm.internal.h.g(runnable, "runnable");
                return new Thread(new A0.a(15, this, runnable), D0.c.j(this.c.getAndIncrement(), this.f5144b, "-"));
            default:
                kotlin.jvm.internal.h.g(runnable, "r");
                Thread thread = new Thread(Thread.currentThread().getThreadGroup(), runnable, this.f5144b + "-thread-" + this.c.getAndIncrement(), 0L);
                if (thread.isDaemon()) {
                    thread.setDaemon(false);
                }
                if (thread.getPriority() != 5) {
                    thread.setPriority(5);
                }
                return thread;
        }
    }
}
