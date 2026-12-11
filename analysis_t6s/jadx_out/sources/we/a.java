package we;

import java.util.logging.Level;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f38302a = new z(25, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f38303b;
    public volatile boolean c;

    public a(d dVar) {
        this.f38303b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVarK0;
        while (true) {
            try {
                try {
                    z zVar = this.f38302a;
                    synchronized (zVar) {
                        try {
                            if (((i) zVar.f34331b) == null) {
                                zVar.wait(1000);
                            }
                            iVarK0 = zVar.k0();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (iVarK0 == null) {
                        synchronized (this) {
                            iVarK0 = this.f38302a.k0();
                            if (iVarK0 == null) {
                                this.c = false;
                                this.c = false;
                                return;
                            }
                        }
                    }
                    this.f38303b.c(iVarK0);
                } catch (InterruptedException e10) {
                    this.f38303b.f38323p.i(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e10);
                    this.c = false;
                    return;
                }
            } catch (Throwable th2) {
                this.c = false;
                throw th2;
            }
        }
    }
}
