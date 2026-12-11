package com.jakewharton.rxrelay3;

import Nb.t;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ReplayRelay$UnboundedReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = -733876083048047795L;
    final List<T> buffer;
    volatile int size;

    public ReplayRelay$UnboundedReplayBuffer(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "capacityHint > 0 required but it was "));
        }
        this.buffer = new ArrayList(i3);
    }

    public void add(T t3) {
        this.buffer.add(t3);
        this.size++;
    }

    public T getValue() {
        int i3 = this.size;
        if (i3 != 0) {
            return this.buffer.get(i3 - 1);
        }
        return null;
    }

    public T[] getValues(T[] tArr) {
        int i3 = this.size;
        if (i3 == 0) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length < i3) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i3));
        }
        List<T> list = this.buffer;
        for (int i10 = 0; i10 < i3; i10++) {
            tArr[i10] = list.get(i10);
        }
        if (tArr.length > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    public void replay(ReplayRelay$ReplayDisposable<T> replayRelay$ReplayDisposable) {
        int iIntValue;
        if (replayRelay$ReplayDisposable.getAndIncrement() != 0) {
            return;
        }
        List<T> list = this.buffer;
        t tVar = replayRelay$ReplayDisposable.downstream;
        Integer num = (Integer) replayRelay$ReplayDisposable.index;
        int iAddAndGet = 1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
            replayRelay$ReplayDisposable.index = 0;
        }
        while (!replayRelay$ReplayDisposable.cancelled) {
            int i3 = this.size;
            while (i3 != iIntValue) {
                if (replayRelay$ReplayDisposable.cancelled) {
                    replayRelay$ReplayDisposable.index = null;
                    return;
                } else {
                    tVar.onNext(list.get(iIntValue));
                    iIntValue++;
                }
            }
            if (iIntValue == this.size) {
                replayRelay$ReplayDisposable.index = Integer.valueOf(iIntValue);
                iAddAndGet = replayRelay$ReplayDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        replayRelay$ReplayDisposable.index = null;
    }

    public int size() {
        return this.size;
    }

    public void trimHead() {
    }
}
