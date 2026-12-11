package Mb;

import Nb.w;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3477a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f3478b;
    public volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3479d;

    public d(Handler handler, Runnable runnable) {
        this.f3479d = handler;
        this.f3478b = runnable;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        switch (this.f3477a) {
            case 0:
                ((Handler) this.f3479d).removeCallbacks(this);
                this.c = true;
                break;
            default:
                this.c = true;
                ((w) this.f3479d).dispose();
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        switch (this.f3477a) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3477a) {
            case 0:
                try {
                    this.f3478b.run();
                    return;
                } catch (Throwable th) {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                    return;
                }
            default:
                if (this.c) {
                    return;
                }
                try {
                    this.f3478b.run();
                    return;
                } catch (Throwable th2) {
                    dispose();
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th2);
                    throw th2;
                }
        }
    }

    public d(Runnable runnable, w wVar) {
        this.f3478b = runnable;
        this.f3479d = wVar;
    }
}
