package com.jakewharton.rxrelay3;

import Nb.t;
import Nb.x;
import androidx.compose.foundation.text.o;
import java.lang.reflect.Array;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ReplayRelay$SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = -8056260896137901749L;
    volatile ReplayRelay$TimedNode<T> head;
    final long maxAge;
    final int maxSize;
    final x scheduler;
    int size;
    ReplayRelay$TimedNode<T> tail;
    final TimeUnit unit;

    public ReplayRelay$SizeAndTimeBoundReplayBuffer(int i3, long j, TimeUnit timeUnit, x xVar) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "maxSize > 0 required but it was "));
        }
        if (j <= 0) {
            throw new IllegalArgumentException(o.i(j, "maxAge > 0 required but it was "));
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        if (xVar == null) {
            throw new NullPointerException("scheduler == null");
        }
        this.maxSize = i3;
        this.maxAge = j;
        this.unit = timeUnit;
        this.scheduler = xVar;
        ReplayRelay$TimedNode<T> replayRelay$TimedNode = new ReplayRelay$TimedNode<>(null, 0L);
        this.tail = replayRelay$TimedNode;
        this.head = replayRelay$TimedNode;
    }

    public void add(T t3) {
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        ReplayRelay$TimedNode<T> replayRelay$TimedNode = new ReplayRelay$TimedNode<>(t3, x.a(timeUnit));
        ReplayRelay$TimedNode<T> replayRelay$TimedNode2 = this.tail;
        this.tail = replayRelay$TimedNode;
        this.size++;
        replayRelay$TimedNode2.set(replayRelay$TimedNode);
        trim();
    }

    public ReplayRelay$TimedNode<T> getHead() {
        ReplayRelay$TimedNode<T> replayRelay$TimedNode;
        ReplayRelay$TimedNode<T> replayRelay$TimedNode2 = this.head;
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = x.a(timeUnit) - this.maxAge;
        ReplayRelay$TimedNode<T> replayRelay$TimedNode3 = replayRelay$TimedNode2.get();
        while (true) {
            ReplayRelay$TimedNode<T> replayRelay$TimedNode4 = replayRelay$TimedNode3;
            replayRelay$TimedNode = replayRelay$TimedNode2;
            replayRelay$TimedNode2 = replayRelay$TimedNode4;
            if (replayRelay$TimedNode2 == null || replayRelay$TimedNode2.time > jA) {
                break;
            }
            replayRelay$TimedNode3 = replayRelay$TimedNode2.get();
        }
        return replayRelay$TimedNode;
    }

    public T getValue() {
        ReplayRelay$TimedNode<T> replayRelay$TimedNode = this.head;
        while (true) {
            ReplayRelay$TimedNode<T> replayRelay$TimedNode2 = replayRelay$TimedNode.get();
            if (replayRelay$TimedNode2 == null) {
                break;
            }
            replayRelay$TimedNode = replayRelay$TimedNode2;
        }
        x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        if (replayRelay$TimedNode.time < x.a(timeUnit) - this.maxAge) {
            return null;
        }
        return replayRelay$TimedNode.value;
    }

    public T[] getValues(T[] tArr) {
        ReplayRelay$TimedNode<T> head = getHead();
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

    public void replay(ReplayRelay$ReplayDisposable<T> replayRelay$ReplayDisposable) {
        if (replayRelay$ReplayDisposable.getAndIncrement() != 0) {
            return;
        }
        t tVar = replayRelay$ReplayDisposable.downstream;
        ReplayRelay$TimedNode<T> head = (ReplayRelay$TimedNode) replayRelay$ReplayDisposable.index;
        int iAddAndGet = 1;
        if (head == null) {
            head = getHead();
        }
        while (!replayRelay$ReplayDisposable.cancelled) {
            while (true) {
                if (replayRelay$ReplayDisposable.cancelled) {
                    replayRelay$ReplayDisposable.index = null;
                    return;
                }
                ReplayRelay$TimedNode<T> replayRelay$TimedNode = head.get();
                if (replayRelay$TimedNode == null) {
                    break;
                }
                tVar.onNext(replayRelay$TimedNode.value);
                head = replayRelay$TimedNode;
            }
            if (head.get() == null) {
                replayRelay$ReplayDisposable.index = head;
                iAddAndGet = replayRelay$ReplayDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        replayRelay$ReplayDisposable.index = null;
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
        ReplayRelay$TimedNode<T> replayRelay$TimedNode = this.head;
        while (this.size > 1) {
            ReplayRelay$TimedNode<T> replayRelay$TimedNode2 = replayRelay$TimedNode.get();
            if (replayRelay$TimedNode2 == null) {
                this.head = replayRelay$TimedNode;
                return;
            } else if (replayRelay$TimedNode2.time > jA) {
                this.head = replayRelay$TimedNode;
                return;
            } else {
                this.size--;
                replayRelay$TimedNode = replayRelay$TimedNode2;
            }
        }
        this.head = replayRelay$TimedNode;
    }

    public void trimHead() {
        ReplayRelay$TimedNode<T> replayRelay$TimedNode = this.head;
        if (replayRelay$TimedNode.value != null) {
            ReplayRelay$TimedNode<T> replayRelay$TimedNode2 = new ReplayRelay$TimedNode<>(null, 0L);
            replayRelay$TimedNode2.lazySet(replayRelay$TimedNode.get());
            this.head = replayRelay$TimedNode2;
        }
    }

    public int size(ReplayRelay$TimedNode<T> replayRelay$TimedNode) {
        int i3 = 0;
        while (i3 != Integer.MAX_VALUE && (replayRelay$TimedNode = replayRelay$TimedNode.get()) != null) {
            i3++;
        }
        return i3;
    }
}
