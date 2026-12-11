package io.reactivex.rxjava3.internal.operators.parallel;

import Ae.c;
import Ae.d;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelSortedJoin$SortedJoinSubscription<T> extends AtomicInteger implements d {
    private static final long serialVersionUID = 3481980673745556697L;
    volatile boolean cancelled;
    final Comparator<? super T> comparator;
    final c downstream;
    final int[] indexes;
    final List<T>[] lists;
    final ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] subscribers;
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger remaining = new AtomicInteger();
    final AtomicReference<Throwable> error = new AtomicReference<>();

    public ParallelSortedJoin$SortedJoinSubscription(c cVar, int i3, Comparator<? super T> comparator) {
        this.downstream = cVar;
        this.comparator = comparator;
        ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] parallelSortedJoin$SortedJoinInnerSubscriberArr = new ParallelSortedJoin$SortedJoinInnerSubscriber[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            parallelSortedJoin$SortedJoinInnerSubscriberArr[i10] = new ParallelSortedJoin$SortedJoinInnerSubscriber<>(this, i10);
        }
        this.subscribers = parallelSortedJoin$SortedJoinInnerSubscriberArr;
        this.lists = new List[i3];
        this.indexes = new int[i3];
        this.remaining.lazySet(i3);
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            Arrays.fill(this.lists, (Object) null);
        }
    }

    public void cancelAll() {
        for (ParallelSortedJoin$SortedJoinInnerSubscriber<T> parallelSortedJoin$SortedJoinInnerSubscriber : this.subscribers) {
            parallelSortedJoin$SortedJoinInnerSubscriber.cancel();
        }
    }

    public void drain() {
        int i3;
        if (getAndIncrement() != 0) {
            return;
        }
        c cVar = this.downstream;
        List<T>[] listArr = this.lists;
        int[] iArr = this.indexes;
        int length = iArr.length;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                i3 = 0;
                if (j2 != j) {
                    if (this.cancelled) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th = this.error.get();
                    if (th != null) {
                        cancelAll();
                        Arrays.fill(listArr, (Object) null);
                        cVar.onError(th);
                        return;
                    }
                    int i10 = -1;
                    T t3 = null;
                    while (i3 < length) {
                        List<T> list = listArr[i3];
                        int i11 = iArr[i3];
                        if (list.size() != i11) {
                            if (t3 == null) {
                                t3 = list.get(i11);
                            } else {
                                T t8 = list.get(i11);
                                try {
                                    if (this.comparator.compare(t3, t8) > 0) {
                                        t3 = t8;
                                    }
                                } catch (Throwable th2) {
                                    b.j0(th2);
                                    cancelAll();
                                    Arrays.fill(listArr, (Object) null);
                                    AtomicReference<Throwable> atomicReference = this.error;
                                    for (Throwable th3 = null; !atomicReference.compareAndSet(th3, th2); th3 = null) {
                                        if (atomicReference.get() != null) {
                                            com.ugreen.unisdk.h6magic.custom.ota.a.V(th2);
                                            break;
                                        }
                                    }
                                    cVar.onError(this.error.get());
                                    return;
                                }
                            }
                            i10 = i3;
                        }
                        i3++;
                    }
                    if (t3 == null) {
                        Arrays.fill(listArr, (Object) null);
                        cVar.onComplete();
                        return;
                    } else {
                        cVar.onNext(t3);
                        iArr[i10] = iArr[i10] + 1;
                        j2++;
                    }
                }
            }
            if (this.cancelled) {
                Arrays.fill(listArr, (Object) null);
                return;
            }
            Throwable th4 = this.error.get();
            if (th4 != null) {
                cancelAll();
                Arrays.fill(listArr, (Object) null);
                cVar.onError(th4);
                return;
            }
            while (true) {
                if (i3 >= length) {
                    Arrays.fill(listArr, (Object) null);
                    cVar.onComplete();
                    return;
                } else if (iArr[i3] != listArr[i3].size()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (j2 != 0) {
                com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j2);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public void innerError(Throwable th) {
        AtomicReference<Throwable> atomicReference = this.error;
        while (!atomicReference.compareAndSet(null, th)) {
            if (atomicReference.get() != null) {
                if (th != this.error.get()) {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                    return;
                }
                return;
            }
        }
        drain();
    }

    public void innerNext(List<T> list, int i3) {
        this.lists[i3] = list;
        if (this.remaining.decrementAndGet() == 0) {
            drain();
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            if (this.remaining.get() == 0) {
                drain();
            }
        }
    }
}
