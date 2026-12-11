package com.jakewharton.rxrelay3;

import Nb.t;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ReplayRelay$SizeBoundReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = 1107649250281456395L;
    volatile ReplayRelay$Node<T> head;
    final int maxSize;
    int size;
    ReplayRelay$Node<T> tail;

    public ReplayRelay$SizeBoundReplayBuffer(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "maxSize > 0 required but it was "));
        }
        this.maxSize = i3;
        ReplayRelay$Node<T> replayRelay$Node = new ReplayRelay$Node<>(null);
        this.tail = replayRelay$Node;
        this.head = replayRelay$Node;
    }

    public void add(T t3) {
        ReplayRelay$Node<T> replayRelay$Node = new ReplayRelay$Node<>(t3);
        ReplayRelay$Node<T> replayRelay$Node2 = this.tail;
        this.tail = replayRelay$Node;
        this.size++;
        replayRelay$Node2.set(replayRelay$Node);
        trim();
    }

    public T getValue() {
        ReplayRelay$Node<T> replayRelay$Node = this.head;
        while (true) {
            ReplayRelay$Node<T> replayRelay$Node2 = replayRelay$Node.get();
            if (replayRelay$Node2 == null) {
                return replayRelay$Node.value;
            }
            replayRelay$Node = replayRelay$Node2;
        }
    }

    public T[] getValues(T[] tArr) {
        ReplayRelay$Node<T> replayRelay$Node = this.head;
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
            replayRelay$Node = replayRelay$Node.get();
            tArr[i3] = replayRelay$Node.value;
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
        ReplayRelay$Node<T> replayRelay$Node = (ReplayRelay$Node) replayRelay$ReplayDisposable.index;
        int iAddAndGet = 1;
        if (replayRelay$Node == null) {
            replayRelay$Node = this.head;
        }
        while (!replayRelay$ReplayDisposable.cancelled) {
            ReplayRelay$Node<T> replayRelay$Node2 = replayRelay$Node.get();
            if (replayRelay$Node2 != null) {
                tVar.onNext(replayRelay$Node2.value);
                replayRelay$Node = replayRelay$Node2;
            } else if (replayRelay$Node.get() != null) {
                continue;
            } else {
                replayRelay$ReplayDisposable.index = replayRelay$Node;
                iAddAndGet = replayRelay$ReplayDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        replayRelay$ReplayDisposable.index = null;
    }

    public int size() {
        ReplayRelay$Node<T> replayRelay$Node = this.head;
        int i3 = 0;
        while (i3 != Integer.MAX_VALUE && (replayRelay$Node = replayRelay$Node.get()) != null) {
            i3++;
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
        ReplayRelay$Node<T> replayRelay$Node = this.head;
        if (replayRelay$Node.value != null) {
            ReplayRelay$Node<T> replayRelay$Node2 = new ReplayRelay$Node<>(null);
            replayRelay$Node2.lazySet(replayRelay$Node.get());
            this.head = replayRelay$Node2;
        }
    }
}
