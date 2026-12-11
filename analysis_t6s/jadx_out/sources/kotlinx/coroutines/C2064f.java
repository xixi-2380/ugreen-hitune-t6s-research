package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: kotlinx.coroutines.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2064f extends AbstractC2054a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Thread f35150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f35151e;

    public C2064f(kotlin.coroutines.h hVar, Thread thread, W w) {
        super(hVar, true);
        this.f35150d = thread;
        this.f35151e = w;
    }

    @Override // kotlinx.coroutines.p0
    public final void y(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f35150d;
        if (kotlin.jvm.internal.h.b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
