package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.google.common.util.concurrent.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC1328p extends F implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N f22109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public D4.k f22110i;

    @Override // com.google.common.util.concurrent.AbstractC1327o
    public final void b() {
        N n6 = this.f22109h;
        boolean z10 = false;
        if ((n6 != null) & (this.f22107a instanceof C1313a)) {
            Object obj = this.f22107a;
            if ((obj instanceof C1313a) && ((C1313a) obj).f22083a) {
                z10 = true;
            }
            n6.cancel(z10);
        }
        this.f22109h = null;
        this.f22110i = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC1327o
    public final String i() {
        String str;
        N n6 = this.f22109h;
        D4.k kVar = this.f22110i;
        String strI = super.i();
        if (n6 != null) {
            str = "inputFuture=[" + n6 + "], ";
        } else {
            str = "";
        }
        if (kVar == null) {
            if (strI != null) {
                return androidx.compose.foundation.text.o.m(str, strI);
            }
            return null;
        }
        return str + "function=[" + kVar + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1314b c1314b;
        N n6 = this.f22109h;
        D4.k kVar = this.f22110i;
        if (((this.f22107a instanceof C1313a) | (n6 == null)) || (kVar == null)) {
            return;
        }
        this.f22109h = null;
        if (n6.isCancelled()) {
            Object obj = this.f22107a;
            if (obj == null) {
                if (n6.isDone()) {
                    if (AbstractC1327o.f22105f.b(this, null, AbstractC1327o.h(n6))) {
                        AbstractC1327o.d(this, false);
                        return;
                    }
                    return;
                }
                RunnableC1317e runnableC1317e = new RunnableC1317e(this, n6);
                if (AbstractC1327o.f22105f.b(this, null, runnableC1317e)) {
                    try {
                        n6.f(runnableC1317e, DirectExecutor.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        try {
                            c1314b = new C1314b(th);
                        } catch (Error | Exception unused) {
                            c1314b = C1314b.f22085b;
                        }
                        AbstractC1327o.f22105f.b(this, runnableC1317e, c1314b);
                        return;
                    }
                }
                obj = this.f22107a;
            }
            if (obj instanceof C1313a) {
                n6.cancel(((C1313a) obj).f22083a);
                return;
            }
            return;
        }
        try {
            Object objG = H.g(n6);
            try {
                kVar.apply(objG);
                this.f22110i = null;
                if (objG == null) {
                    objG = AbstractC1327o.f22106g;
                }
                if (AbstractC1327o.f22105f.b(this, null, objG)) {
                    AbstractC1327o.d(this, false);
                }
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    k(th2);
                } finally {
                    this.f22110i = null;
                }
            }
        } catch (Error e10) {
            k(e10);
        } catch (CancellationException unused2) {
            cancel(false);
        } catch (ExecutionException e11) {
            k(e11.getCause());
        } catch (Exception e12) {
            k(e12);
        }
    }
}
