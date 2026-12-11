package p107i;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p071f2.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f30963a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f30964b = new ArrayDeque();
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f30965d;

    public n(e eVar) {
        this.c = eVar;
    }

    public final void a() {
        synchronized (this.f30963a) {
            try {
                Runnable runnable = (Runnable) this.f30964b.poll();
                this.f30965d = runnable;
                if (runnable != null) {
                    this.c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f30963a) {
            try {
                this.f30964b.add(new com.jieli.jl_bt_ota.impl.e(11, this, runnable));
                if (this.f30965d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
