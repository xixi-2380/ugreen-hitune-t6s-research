package io.reactivex.rxjava3.subjects;

import Nb.t;
import Nb.x;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ReplaySubject$SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = -8056260896137901749L;
    volatile boolean done;
    volatile ReplaySubject$TimedNode<Object> head;
    final long maxAge;
    final int maxSize;
    final x scheduler;
    int size;
    ReplaySubject$TimedNode<Object> tail;
    final TimeUnit unit;

    public ReplaySubject$SizeAndTimeBoundReplayBuffer(int i3, long j, TimeUnit timeUnit, x xVar) {
        this.maxSize = i3;
        this.maxAge = j;
        this.unit = timeUnit;
        this.scheduler = xVar;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = new ReplaySubject$TimedNode<>(null, 0L);
        this.tail = replaySubject$TimedNode;
        this.head = replaySubject$TimedNode;
    }

    public void add(T t3) {
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = new ReplaySubject$TimedNode<>(t3, x.a(timeUnit));
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = this.tail;
        this.tail = replaySubject$TimedNode;
        this.size++;
        replaySubject$TimedNode2.set(replaySubject$TimedNode);
        trim();
    }

    public void addFinal(Object obj) {
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = new ReplaySubject$TimedNode<>(obj, Long.MAX_VALUE);
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = this.tail;
        this.tail = replaySubject$TimedNode;
        this.size++;
        replaySubject$TimedNode2.lazySet(replaySubject$TimedNode);
        trimFinal();
        this.done = true;
    }

    public ReplaySubject$TimedNode<Object> getHead() {
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = this.head;
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = x.a(timeUnit) - this.maxAge;
        ReplaySubject$TimedNode<T> replaySubject$TimedNode3 = replaySubject$TimedNode2.get();
        while (true) {
            ReplaySubject$TimedNode<T> replaySubject$TimedNode4 = replaySubject$TimedNode3;
            replaySubject$TimedNode = replaySubject$TimedNode2;
            replaySubject$TimedNode2 = replaySubject$TimedNode4;
            if (replaySubject$TimedNode2 == null || replaySubject$TimedNode2.time > jA) {
                break;
            }
            replaySubject$TimedNode3 = replaySubject$TimedNode2.get();
        }
        return replaySubject$TimedNode;
    }

    public T getValue() {
        T t3;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = null;
        while (true) {
            ReplaySubject$TimedNode<T> replaySubject$TimedNode3 = replaySubject$TimedNode.get();
            if (replaySubject$TimedNode3 == null) {
                break;
            }
            replaySubject$TimedNode2 = replaySubject$TimedNode;
            replaySubject$TimedNode = replaySubject$TimedNode3;
        }
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        if (replaySubject$TimedNode.time >= x.a(timeUnit) - this.maxAge && (t3 = (T) replaySubject$TimedNode.value) != null) {
            return (NotificationLite.isComplete(t3) || NotificationLite.isError(t3)) ? (T) replaySubject$TimedNode2.value : t3;
        }
        return null;
    }

    public T[] getValues(T[] tArr) {
        ReplaySubject$TimedNode<T> head = getHead();
        int size = size(head);
        if (size == 0) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        for (int i3 = 0; i3 != size; i3++) {
            head = head.get();
            tArr[i3] = head.value;
        }
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    public void replay(ReplaySubject$ReplayDisposable<T> replaySubject$ReplayDisposable) {
        if (replaySubject$ReplayDisposable.getAndIncrement() != 0) {
            return;
        }
        t tVar = replaySubject$ReplayDisposable.downstream;
        ReplaySubject$TimedNode<Object> head = (ReplaySubject$TimedNode) replaySubject$ReplayDisposable.index;
        if (head == null) {
            head = getHead();
        }
        int iAddAndGet = 1;
        while (!replaySubject$ReplayDisposable.cancelled) {
            ReplaySubject$TimedNode<T> replaySubject$TimedNode = head.get();
            if (replaySubject$TimedNode == null) {
                replaySubject$ReplayDisposable.index = head;
                iAddAndGet = replaySubject$ReplayDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                T t3 = replaySubject$TimedNode.value;
                if (this.done && replaySubject$TimedNode.get() == null) {
                    if (NotificationLite.isComplete(t3)) {
                        tVar.onComplete();
                    } else {
                        tVar.onError(NotificationLite.getError(t3));
                    }
                    replaySubject$ReplayDisposable.index = null;
                    replaySubject$ReplayDisposable.cancelled = true;
                    return;
                }
                tVar.onNext(t3);
                head = replaySubject$TimedNode;
            }
        }
        replaySubject$ReplayDisposable.index = null;
    }

    public int size() {
        return size(getHead());
    }

    public void trim() {
        int i3 = this.size;
        if (i3 > this.maxSize) {
            this.size = i3 - 1;
            this.head = this.head.get();
        }
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = x.a(timeUnit) - this.maxAge;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        while (this.size > 1) {
            ReplaySubject$TimedNode<T> replaySubject$TimedNode2 = replaySubject$TimedNode.get();
            if (replaySubject$TimedNode2.time > jA) {
                this.head = replaySubject$TimedNode;
                return;
            } else {
                this.size--;
                replaySubject$TimedNode = replaySubject$TimedNode2;
            }
        }
        this.head = replaySubject$TimedNode;
    }

    public void trimFinal() {
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = x.a(timeUnit) - this.maxAge;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        while (true) {
            ReplaySubject$TimedNode<T> replaySubject$TimedNode2 = replaySubject$TimedNode.get();
            if (replaySubject$TimedNode2.get() == null) {
                if (replaySubject$TimedNode.value == null) {
                    this.head = replaySubject$TimedNode;
                    return;
                }
                ReplaySubject$TimedNode<Object> replaySubject$TimedNode3 = new ReplaySubject$TimedNode<>(null, 0L);
                replaySubject$TimedNode3.lazySet(replaySubject$TimedNode.get());
                this.head = replaySubject$TimedNode3;
                return;
            }
            if (replaySubject$TimedNode2.time > jA) {
                if (replaySubject$TimedNode.value == null) {
                    this.head = replaySubject$TimedNode;
                    return;
                }
                ReplaySubject$TimedNode<Object> replaySubject$TimedNode4 = new ReplaySubject$TimedNode<>(null, 0L);
                replaySubject$TimedNode4.lazySet(replaySubject$TimedNode.get());
                this.head = replaySubject$TimedNode4;
                return;
            }
            replaySubject$TimedNode = replaySubject$TimedNode2;
        }
    }

    public void trimHead() {
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        if (replaySubject$TimedNode.value != null) {
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = new ReplaySubject$TimedNode<>(null, 0L);
            replaySubject$TimedNode2.lazySet(replaySubject$TimedNode.get());
            this.head = replaySubject$TimedNode2;
        }
    }

    public int size(ReplaySubject$TimedNode<Object> replaySubject$TimedNode) {
        int i3 = 0;
        while (i3 != Integer.MAX_VALUE) {
            ReplaySubject$TimedNode<T> replaySubject$TimedNode2 = replaySubject$TimedNode.get();
            if (replaySubject$TimedNode2 == null) {
                Object obj = replaySubject$TimedNode.value;
                if (!NotificationLite.isComplete(obj) && !NotificationLite.isError(obj)) {
                    break;
                }
                return i3 - 1;
            }
            i3++;
            replaySubject$TimedNode = replaySubject$TimedNode2;
        }
        return i3;
    }
}
