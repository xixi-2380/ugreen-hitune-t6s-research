package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableFromIterable$IteratorSubscription<T> extends FlowableFromIterable$BaseRangeSubscription<T> {
    private static final long serialVersionUID = -6022804456014692607L;
    final Ae.c downstream;

    public FlowableFromIterable$IteratorSubscription(Ae.c cVar, Iterator<? extends T> it) {
        super(it);
        this.downstream = cVar;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void fastPath() {
        Iterator<? extends T> it = this.iterator;
        Ae.c cVar = this.downstream;
        while (!this.cancelled) {
            try {
                T next = it.next();
                if (this.cancelled) {
                    return;
                }
                if (next == null) {
                    cVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                cVar.onNext(next);
                if (this.cancelled) {
                    return;
                }
                try {
                    if (!it.hasNext()) {
                        if (this.cancelled) {
                            return;
                        }
                        cVar.onComplete();
                        return;
                    }
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    cVar.onError(th);
                    return;
                }
            } catch (Throwable th2) {
                com.facebook.imagepipeline.nativecode.b.j0(th2);
                cVar.onError(th2);
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void slowPath(long j) {
        Iterator<? extends T> it = this.iterator;
        Ae.c cVar = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    j = get();
                    if (j2 == j) {
                        break;
                    }
                } else {
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        T next = it.next();
                        if (this.cancelled) {
                            return;
                        }
                        if (next == null) {
                            cVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        cVar.onNext(next);
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                if (this.cancelled) {
                                    return;
                                }
                                cVar.onComplete();
                                return;
                            }
                            j2++;
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            cVar.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        com.facebook.imagepipeline.nativecode.b.j0(th2);
                        cVar.onError(th2);
                        return;
                    }
                }
            }
            j = addAndGet(-j2);
        } while (j != 0);
    }
}
