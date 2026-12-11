package io.reactivex.rxjava3.subjects;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.rxjava3.operators.h f33135a;
    public final AtomicReference c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f33138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f33139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f33140g;
    public boolean j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33137d = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f33136b = new AtomicReference();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f33141h = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BasicIntQueueDisposable f33142i = new BasicIntQueueDisposable<Object>() { // from class: io.reactivex.rxjava3.subjects.UnicastSubject$UnicastQueueDisposable
        private static final long serialVersionUID = 7926949470189395511L;

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
        public void clear() {
            this.this$0.f33135a.clear();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
        public void dispose() {
            if (this.this$0.f33138e) {
                return;
            }
            this.this$0.f33138e = true;
            this.this$0.w();
            this.this$0.f33136b.lazySet(null);
            if (this.this$0.f33142i.getAndIncrement() == 0) {
                this.this$0.f33136b.lazySet(null);
                k kVar = this.this$0;
                if (kVar.j) {
                    return;
                }
                kVar.f33135a.clear();
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
        public boolean isDisposed() {
            return this.this$0.f33138e;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
        public boolean isEmpty() {
            return this.this$0.f33135a.isEmpty();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
        public Object poll() {
            return this.this$0.f33135a.poll();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.c
        public int requestFusion(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.this$0.j = true;
            return 2;
        }
    };

    public k(int i3, Runnable runnable) {
        this.f33135a = new io.reactivex.rxjava3.operators.h(i3);
        this.c = new AtomicReference(runnable);
    }

    public static k v(int i3, Runnable runnable) {
        io.reactivex.rxjava3.internal.functions.c.a(i3, "capacityHint");
        Objects.requireNonNull(runnable, "onTerminate");
        return new k(i3, runnable);
    }

    @Override // Nb.o
    public final void o(t tVar) {
        if (this.f33141h.get() || !this.f33141h.compareAndSet(false, true)) {
            EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), tVar);
            return;
        }
        tVar.onSubscribe(this.f33142i);
        this.f33136b.lazySet(tVar);
        if (this.f33138e) {
            this.f33136b.lazySet(null);
        } else {
            x();
        }
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f33139f || this.f33138e) {
            return;
        }
        this.f33139f = true;
        w();
        x();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        io.reactivex.rxjava3.internal.util.d.c(th, "onError called with a null Throwable.");
        if (this.f33139f || this.f33138e) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.f33140g = th;
        this.f33139f = true;
        w();
        x();
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        io.reactivex.rxjava3.internal.util.d.c(obj, "onNext called with a null value.");
        if (this.f33139f || this.f33138e) {
            return;
        }
        this.f33135a.offer(obj);
        x();
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (this.f33139f || this.f33138e) {
            bVar.dispose();
        }
    }

    public final void w() {
        AtomicReference atomicReference = this.c;
        Runnable runnable = (Runnable) atomicReference.get();
        if (runnable != null) {
            while (!atomicReference.compareAndSet(runnable, null)) {
                if (atomicReference.get() != runnable) {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void x() {
        Throwable th;
        if (this.f33142i.getAndIncrement() != 0) {
            return;
        }
        t tVar = (t) this.f33136b.get();
        int iAddAndGet = 1;
        int iAddAndGet2 = 1;
        while (tVar == null) {
            iAddAndGet2 = this.f33142i.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                tVar = (t) this.f33136b.get();
            }
        }
        if (this.j) {
            io.reactivex.rxjava3.operators.h hVar = this.f33135a;
            boolean z10 = this.f33137d;
            while (!this.f33138e) {
                boolean z11 = this.f33139f;
                if (!z10 && z11 && (th = this.f33140g) != null) {
                    this.f33136b.lazySet(null);
                    hVar.clear();
                    tVar.onError(th);
                    return;
                }
                tVar.onNext(null);
                if (z11) {
                    this.f33136b.lazySet(null);
                    Throwable th2 = this.f33140g;
                    if (th2 != null) {
                        tVar.onError(th2);
                        return;
                    } else {
                        tVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = this.f33142i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            this.f33136b.lazySet(null);
            return;
        }
        io.reactivex.rxjava3.operators.h hVar2 = this.f33135a;
        boolean z12 = this.f33137d;
        boolean z13 = true;
        int iAddAndGet3 = 1;
        while (!this.f33138e) {
            boolean z14 = this.f33139f;
            Object objPoll = this.f33135a.poll();
            boolean z15 = objPoll == null;
            if (z14) {
                if (!z12 && z13) {
                    Throwable th3 = this.f33140g;
                    if (th3 != null) {
                        this.f33136b.lazySet(null);
                        hVar2.clear();
                        tVar.onError(th3);
                        return;
                    }
                    z13 = false;
                }
                if (z15) {
                    this.f33136b.lazySet(null);
                    Throwable th4 = this.f33140g;
                    if (th4 != null) {
                        tVar.onError(th4);
                        return;
                    } else {
                        tVar.onComplete();
                        return;
                    }
                }
            }
            if (z15) {
                iAddAndGet3 = this.f33142i.addAndGet(-iAddAndGet3);
                if (iAddAndGet3 == 0) {
                    return;
                }
            } else {
                tVar.onNext(objPoll);
            }
        }
        this.f33136b.lazySet(null);
        hVar2.clear();
    }
}
