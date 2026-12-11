package io.reactivex.rxjava3.internal.util;

import Nb.A;
import Nb.InterfaceC0243c;
import Nb.f;
import Nb.l;
import Nb.t;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean isTerminated() {
        return get() == d.f33081a;
    }

    public Throwable terminate() {
        return d.d(this);
    }

    public boolean tryAddThrowable(Throwable th) {
        return d.a(this, th);
    }

    public boolean tryAddThrowableOrReport(Throwable th) {
        if (tryAddThrowable(th)) {
            return true;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        return false;
    }

    public void tryTerminateAndReport() {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == d.f33081a) {
            return;
        }
        com.ugreen.unisdk.h6magic.custom.ota.a.V(thTerminate);
    }

    public void tryTerminateConsumer(Ae.c cVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            cVar.onComplete();
        } else if (thTerminate != d.f33081a) {
            cVar.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(t tVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            tVar.onComplete();
        } else if (thTerminate != d.f33081a) {
            tVar.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(l lVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            lVar.onComplete();
        } else if (thTerminate != d.f33081a) {
            lVar.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(A a2) {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == d.f33081a) {
            return;
        }
        a2.onError(thTerminate);
    }

    public void tryTerminateConsumer(InterfaceC0243c interfaceC0243c) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            interfaceC0243c.onComplete();
        } else if (thTerminate != d.f33081a) {
            interfaceC0243c.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(f fVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            fVar.onComplete();
        } else if (thTerminate != d.f33081a) {
            fVar.onError(thTerminate);
        }
    }
}
