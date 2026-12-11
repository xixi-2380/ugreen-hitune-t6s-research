package io.reactivex.rxjava3.processors;

import Nb.i;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.operators.h f33098b;
    public final AtomicReference c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f33100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Throwable f33101f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f33103h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f33105l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33099d = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f33102g = new AtomicReference();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f33104i = new AtomicBoolean();
    public final BasicIntQueueSubscription j = new BasicIntQueueSubscription<Object>() { // from class: io.reactivex.rxjava3.processors.UnicastProcessor$UnicastQueueSubscription
        private static final long serialVersionUID = -4896760517184205454L;

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
        public void cancel() {
            if (this.this$0.f33103h) {
                return;
            }
            this.this$0.f33103h = true;
            Runnable runnable = (Runnable) this.this$0.c.getAndSet(null);
            if (runnable != null) {
                runnable.run();
            }
            this.this$0.f33102g.lazySet(null);
            if (this.this$0.j.getAndIncrement() == 0) {
                this.this$0.f33102g.lazySet(null);
                h hVar = this.this$0;
                if (hVar.f33105l) {
                    return;
                }
                hVar.f33098b.clear();
            }
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
        public void clear() {
            this.this$0.f33098b.clear();
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
        public boolean isEmpty() {
            return this.this$0.f33098b.isEmpty();
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
        public Object poll() {
            return this.this$0.f33098b.poll();
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                com.ugreen.unisdk.h6magic.custom.ota.a.d(this.this$0.k, j);
                this.this$0.h();
            }
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.c
        public int requestFusion(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.this$0.f33105l = true;
            return 2;
        }
    };
    public final AtomicLong k = new AtomicLong();

    public h(int i3, Runnable runnable) {
        this.f33098b = new io.reactivex.rxjava3.operators.h(i3);
        this.c = new AtomicReference(runnable);
    }

    public static h g(int i3, Runnable runnable) {
        Objects.requireNonNull(runnable, "onTerminate");
        io.reactivex.rxjava3.internal.functions.c.a(i3, "capacityHint");
        return new h(i3, runnable);
    }

    @Override // Nb.g
    public final void c(i iVar) {
        if (this.f33104i.get() || !this.f33104i.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), iVar);
            return;
        }
        iVar.onSubscribe(this.j);
        this.f33102g.set(iVar);
        if (this.f33103h) {
            this.f33102g.lazySet(null);
        } else {
            h();
        }
    }

    public final boolean f(boolean z10, boolean z11, boolean z12, Ae.c cVar, io.reactivex.rxjava3.operators.h hVar) {
        if (this.f33103h) {
            hVar.clear();
            this.f33102g.lazySet(null);
            return true;
        }
        if (!z11) {
            return false;
        }
        if (z10 && this.f33101f != null) {
            hVar.clear();
            this.f33102g.lazySet(null);
            cVar.onError(this.f33101f);
            return true;
        }
        if (!z12) {
            return false;
        }
        Throwable th = this.f33101f;
        this.f33102g.lazySet(null);
        if (th != null) {
            cVar.onError(th);
            return true;
        }
        cVar.onComplete();
        return true;
    }

    public final void h() {
        if (this.j.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        Ae.c cVar = (Ae.c) this.f33102g.get();
        int iAddAndGet2 = 1;
        while (cVar == null) {
            iAddAndGet2 = this.j.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                cVar = (Ae.c) this.f33102g.get();
            }
        }
        if (this.f33105l) {
            io.reactivex.rxjava3.operators.h hVar = this.f33098b;
            boolean z10 = this.f33099d;
            while (!this.f33103h) {
                boolean z11 = this.f33100e;
                if (!z10 && z11 && this.f33101f != null) {
                    hVar.clear();
                    this.f33102g.lazySet(null);
                    cVar.onError(this.f33101f);
                    return;
                }
                cVar.onNext(null);
                if (z11) {
                    this.f33102g.lazySet(null);
                    Throwable th = this.f33101f;
                    if (th != null) {
                        cVar.onError(th);
                        return;
                    } else {
                        cVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = this.j.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            this.f33102g.lazySet(null);
            return;
        }
        io.reactivex.rxjava3.operators.h hVar2 = this.f33098b;
        boolean z12 = !this.f33099d;
        int iAddAndGet3 = 1;
        while (true) {
            long j = this.k.get();
            long j2 = 0;
            while (j != j2) {
                boolean z13 = this.f33100e;
                Object objPoll = hVar2.poll();
                boolean z14 = objPoll == null;
                if (f(z12, z13, z14, cVar, hVar2)) {
                    return;
                }
                if (z14) {
                    break;
                }
                cVar.onNext(objPoll);
                j2++;
            }
            if (j == j2 && f(z12, this.f33100e, hVar2.isEmpty(), cVar, hVar2)) {
                return;
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.k.addAndGet(-j2);
            }
            iAddAndGet3 = this.j.addAndGet(-iAddAndGet3);
            if (iAddAndGet3 == 0) {
                return;
            } else {
                z12 = z12;
            }
        }
    }

    @Override // Ae.c
    public final void onComplete() {
        if (this.f33100e || this.f33103h) {
            return;
        }
        this.f33100e = true;
        Runnable runnable = (Runnable) this.c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        h();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        io.reactivex.rxjava3.internal.util.d.c(th, "onError called with a null Throwable.");
        if (this.f33100e || this.f33103h) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.f33101f = th;
        this.f33100e = true;
        Runnable runnable = (Runnable) this.c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        h();
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        io.reactivex.rxjava3.internal.util.d.c(obj, "onNext called with a null value.");
        if (this.f33100e || this.f33103h) {
            return;
        }
        this.f33098b.offer(obj);
        h();
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        if (this.f33100e || this.f33103h) {
            dVar.cancel();
        } else {
            dVar.request(Long.MAX_VALUE);
        }
    }
}
