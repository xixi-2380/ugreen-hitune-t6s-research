package io.reactivex.rxjava3.subjects;

import Nb.t;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ReplaySubject$SizeBoundReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = 1107649250281456395L;
    volatile boolean done;
    volatile ReplaySubject$Node<Object> head;
    final int maxSize;
    int size;
    ReplaySubject$Node<Object> tail;

    public ReplaySubject$SizeBoundReplayBuffer(int i3) {
        this.maxSize = i3;
        ReplaySubject$Node<Object> replaySubject$Node = new ReplaySubject$Node<>(null);
        this.tail = replaySubject$Node;
        this.head = replaySubject$Node;
    }

    public void add(T t3) {
        ReplaySubject$Node<Object> replaySubject$Node = new ReplaySubject$Node<>(t3);
        ReplaySubject$Node<Object> replaySubject$Node2 = this.tail;
        this.tail = replaySubject$Node;
        this.size++;
        replaySubject$Node2.set(replaySubject$Node);
        trim();
    }

    public void addFinal(Object obj) {
        ReplaySubject$Node<Object> replaySubject$Node = new ReplaySubject$Node<>(obj);
        ReplaySubject$Node<Object> replaySubject$Node2 = this.tail;
        this.tail = replaySubject$Node;
        this.size++;
        replaySubject$Node2.lazySet(replaySubject$Node);
        trimHead();
        this.done = true;
    }

    public T getValue() {
        ReplaySubject$Node<Object> replaySubject$Node = this.head;
        ReplaySubject$Node<Object> replaySubject$Node2 = null;
        while (true) {
            ReplaySubject$Node<T> replaySubject$Node3 = replaySubject$Node.get();
            if (replaySubject$Node3 == null) {
                break;
            }
            replaySubject$Node2 = replaySubject$Node;
            replaySubject$Node = replaySubject$Node3;
        }
        T t3 = (T) replaySubject$Node.value;
        if (t3 == null) {
            return null;
        }
        return (NotificationLite.isComplete(t3) || NotificationLite.isError(t3)) ? (T) replaySubject$Node2.value : t3;
    }

    public T[] getValues(T[] tArr) {
        ReplaySubject$Node<T> replaySubject$Node = this.head;
        int size = size();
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
            replaySubject$Node = replaySubject$Node.get();
            tArr[i3] = replaySubject$Node.value;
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
        ReplaySubject$Node<Object> replaySubject$Node = (ReplaySubject$Node) replaySubject$ReplayDisposable.index;
        if (replaySubject$Node == null) {
            replaySubject$Node = this.head;
        }
        int iAddAndGet = 1;
        while (!replaySubject$ReplayDisposable.cancelled) {
            ReplaySubject$Node<T> replaySubject$Node2 = replaySubject$Node.get();
            if (replaySubject$Node2 != null) {
                T t3 = replaySubject$Node2.value;
                if (this.done && replaySubject$Node2.get() == null) {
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
                replaySubject$Node = replaySubject$Node2;
            } else if (replaySubject$Node.get() != null) {
                continue;
            } else {
                replaySubject$ReplayDisposable.index = replaySubject$Node;
                iAddAndGet = replaySubject$ReplayDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        replaySubject$ReplayDisposable.index = null;
    }

    public int size() {
        ReplaySubject$Node<Object> replaySubject$Node = this.head;
        int i3 = 0;
        while (i3 != Integer.MAX_VALUE) {
            ReplaySubject$Node<T> replaySubject$Node2 = replaySubject$Node.get();
            if (replaySubject$Node2 == null) {
                Object obj = replaySubject$Node.value;
                if (!NotificationLite.isComplete(obj) && !NotificationLite.isError(obj)) {
                    break;
                }
                return i3 - 1;
            }
            i3++;
            replaySubject$Node = replaySubject$Node2;
        }
        return i3;
    }

    public void trim() {
        int i3 = this.size;
        if (i3 > this.maxSize) {
            this.size = i3 - 1;
            this.head = this.head.get();
        }
    }

    public void trimHead() {
        ReplaySubject$Node<Object> replaySubject$Node = this.head;
        if (replaySubject$Node.value != null) {
            ReplaySubject$Node<Object> replaySubject$Node2 = new ReplaySubject$Node<>(null);
            replaySubject$Node2.lazySet(replaySubject$Node.get());
            this.head = replaySubject$Node2;
        }
    }
}
