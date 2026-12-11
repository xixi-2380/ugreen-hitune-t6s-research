package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class U extends Nb.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rb.a f32891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32892b;
    public ObservableRefCount$RefConnection c;

    public U(Rb.a aVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f32891a = aVar;
        this.f32892b = 1;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        ObservableRefCount$RefConnection observableRefCount$RefConnection;
        boolean z10;
        io.reactivex.rxjava3.disposables.b bVar;
        synchronized (this) {
            try {
                observableRefCount$RefConnection = this.c;
                if (observableRefCount$RefConnection == null) {
                    observableRefCount$RefConnection = new ObservableRefCount$RefConnection(this);
                    this.c = observableRefCount$RefConnection;
                }
                long j = observableRefCount$RefConnection.subscriberCount;
                if (j == 0 && (bVar = observableRefCount$RefConnection.timer) != null) {
                    bVar.dispose();
                }
                long j2 = j + 1;
                observableRefCount$RefConnection.subscriberCount = j2;
                if (observableRefCount$RefConnection.connected || j2 != this.f32892b) {
                    z10 = false;
                } else {
                    z10 = true;
                    observableRefCount$RefConnection.connected = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f32891a.subscribe(new ObservableRefCount$RefCountObserver(tVar, this, observableRefCount$RefConnection));
        if (z10) {
            this.f32891a.u(observableRefCount$RefConnection);
        }
    }

    public final void u(ObservableRefCount$RefConnection observableRefCount$RefConnection) {
        synchronized (this) {
            try {
                if (this.c == observableRefCount$RefConnection) {
                    io.reactivex.rxjava3.disposables.b bVar = observableRefCount$RefConnection.timer;
                    if (bVar != null) {
                        bVar.dispose();
                        observableRefCount$RefConnection.timer = null;
                    }
                    long j = observableRefCount$RefConnection.subscriberCount - 1;
                    observableRefCount$RefConnection.subscriberCount = j;
                    if (j == 0) {
                        this.c = null;
                        this.f32891a.v();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(ObservableRefCount$RefConnection observableRefCount$RefConnection) {
        synchronized (this) {
            try {
                if (observableRefCount$RefConnection.subscriberCount == 0 && observableRefCount$RefConnection == this.c) {
                    this.c = null;
                    io.reactivex.rxjava3.disposables.b bVar = observableRefCount$RefConnection.get();
                    DisposableHelper.dispose(observableRefCount$RefConnection);
                    if (bVar == null) {
                        observableRefCount$RefConnection.disconnectedEarly = true;
                    } else {
                        this.f32891a.v();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
