package Nb;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements io.reactivex.rxjava3.disposables.b, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f3829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f3830b;
    public Thread c;

    public u(Runnable runnable, w wVar) {
        this.f3829a = runnable;
        this.f3830b = wVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.c == Thread.currentThread()) {
            w wVar = this.f3830b;
            if (wVar instanceof io.reactivex.rxjava3.internal.schedulers.p) {
                io.reactivex.rxjava3.internal.schedulers.p pVar = (io.reactivex.rxjava3.internal.schedulers.p) wVar;
                if (pVar.f33062b) {
                    return;
                }
                pVar.f33062b = true;
                pVar.f33061a.shutdown();
                return;
            }
        }
        this.f3830b.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f3830b.isDisposed();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c = Thread.currentThread();
        try {
            this.f3829a.run();
            dispose();
            this.c = null;
        } catch (Throwable th) {
            try {
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                throw th;
            } catch (Throwable th2) {
                dispose();
                this.c = null;
                throw th2;
            }
        }
    }
}
