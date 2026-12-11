package io.reactivex.rxjava3.internal.jdk8;

import Ae.c;
import com.facebook.imagepipeline.nativecode.b;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableFromStream$StreamSubscription<T> extends FlowableFromStream$AbstractStreamSubscription<T> {
    private static final long serialVersionUID = -9082954702547571853L;
    final c downstream;

    public FlowableFromStream$StreamSubscription(c cVar, Iterator<T> it, AutoCloseable autoCloseable) {
        super(it, autoCloseable);
        this.downstream = cVar;
    }

    @Override // io.reactivex.rxjava3.internal.jdk8.FlowableFromStream$AbstractStreamSubscription
    public void run(long j) {
        Iterator<T> it = this.iterator;
        c cVar = this.downstream;
        long j2 = 0;
        while (!this.cancelled) {
            try {
                T next = it.next();
                Objects.requireNonNull(next, "The Stream's Iterator returned a null value");
                cVar.onNext(next);
                if (this.cancelled) {
                    continue;
                } else {
                    try {
                        if (it.hasNext()) {
                            j2++;
                            if (j2 != j) {
                                continue;
                            } else {
                                j = get();
                                if (j2 != j) {
                                    continue;
                                } else if (compareAndSet(j, 0L)) {
                                    return;
                                } else {
                                    j = get();
                                }
                            }
                        } else {
                            cVar.onComplete();
                            this.cancelled = true;
                        }
                    } catch (Throwable th) {
                        b.j0(th);
                        cVar.onError(th);
                        this.cancelled = true;
                    }
                }
            } catch (Throwable th2) {
                b.j0(th2);
                cVar.onError(th2);
                this.cancelled = true;
            }
        }
        clear();
    }
}
