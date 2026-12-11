package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableBuffer$PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements Nb.i, Ae.d, Ob.e {
    private static final long serialVersionUID = -7370244972039324525L;
    final Ob.j bufferSupplier;
    volatile boolean cancelled;
    boolean done;
    final Ae.c downstream;
    int index;
    long produced;
    final int size;
    final int skip;
    Ae.d upstream;
    final AtomicBoolean once = new AtomicBoolean();
    final ArrayDeque<C> buffers = new ArrayDeque<>();

    public FlowableBuffer$PublisherBufferOverlappingSubscriber(Ae.c cVar, int i3, int i10, Ob.j jVar) {
        this.downstream = cVar;
        this.size = i3;
        this.skip = i10;
        this.bufferSupplier = jVar;
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    @Override // Ob.e
    public boolean getAsBoolean() {
        return this.cancelled;
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        long j = this.produced;
        if (j != 0) {
            com.ugreen.unisdk.h6magic.custom.ota.a.W(this, j);
        }
        Ae.c cVar = this.downstream;
        ArrayDeque<C> arrayDeque = this.buffers;
        if (arrayDeque.isEmpty()) {
            cVar.onComplete();
            return;
        }
        FlowableBuffer$PublisherBufferOverlappingSubscriber<T, C> flowableBuffer$PublisherBufferOverlappingSubscriber = this;
        if (p095h3.d.J(get(), cVar, arrayDeque, flowableBuffer$PublisherBufferOverlappingSubscriber, this)) {
            return;
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                return;
            }
            long j3 = j2 | Long.MIN_VALUE;
            if (compareAndSet(j2, j3)) {
                if (j2 != 0) {
                    p095h3.d.J(j3, cVar, arrayDeque, flowableBuffer$PublisherBufferOverlappingSubscriber, this);
                    return;
                }
                return;
            }
            flowableBuffer$PublisherBufferOverlappingSubscriber = this;
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        this.buffers.clear();
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        ArrayDeque<C> arrayDeque = this.buffers;
        int i3 = this.index;
        int i10 = i3 + 1;
        if (i3 == 0) {
            try {
                Object obj = this.bufferSupplier.get();
                Objects.requireNonNull(obj, "The bufferSupplier returned a null buffer");
                arrayDeque.offer((C) ((Collection) obj));
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                cancel();
                onError(th);
                return;
            }
        }
        C cPeek = arrayDeque.peek();
        if (cPeek.size() + 1 == this.size) {
            arrayDeque.poll();
            cPeek.add(t3);
            this.produced++;
            this.downstream.onNext(cPeek);
        }
        Iterator<C> it = arrayDeque.iterator();
        while (it.hasNext()) {
            it.next().add(t3);
        }
        if (i10 == this.skip) {
            i10 = 0;
        }
        this.index = i10;
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            Ae.c cVar = this.downstream;
            ArrayDeque<C> arrayDeque = this.buffers;
            do {
                j2 = get();
            } while (!compareAndSet(j2, com.ugreen.unisdk.h6magic.custom.ota.a.f(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
            if (j2 == Long.MIN_VALUE) {
                p095h3.d.J(j | Long.MIN_VALUE, cVar, arrayDeque, this, this);
                return;
            }
            if (this.once.get() || !this.once.compareAndSet(false, true)) {
                this.upstream.request(com.ugreen.unisdk.h6magic.custom.ota.a.T(this.skip, j));
            } else {
                this.upstream.request(com.ugreen.unisdk.h6magic.custom.ota.a.f(this.size, com.ugreen.unisdk.h6magic.custom.ota.a.T(this.skip, j - 1)));
            }
        }
    }
}
