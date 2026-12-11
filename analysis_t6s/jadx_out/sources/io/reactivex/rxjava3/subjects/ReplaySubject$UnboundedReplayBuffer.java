package io.reactivex.rxjava3.subjects;

import Nb.t;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ReplaySubject$UnboundedReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = -733876083048047795L;
    final List<Object> buffer;
    volatile boolean done;
    volatile int size;

    public ReplaySubject$UnboundedReplayBuffer(int i3) {
        this.buffer = new ArrayList(i3);
    }

    public void add(T t3) {
        this.buffer.add(t3);
        this.size++;
    }

    public void addFinal(Object obj) {
        this.buffer.add(obj);
        trimHead();
        this.size++;
        this.done = true;
    }

    public T getValue() {
        int i3 = this.size;
        if (i3 == 0) {
            return null;
        }
        List<Object> list = this.buffer;
        T t3 = (T) list.get(i3 - 1);
        if (!NotificationLite.isComplete(t3) && !NotificationLite.isError(t3)) {
            return t3;
        }
        if (i3 == 1) {
            return null;
        }
        return (T) list.get(i3 - 2);
    }

    public T[] getValues(T[] tArr) {
        int i3 = this.size;
        if (i3 == 0) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        List<Object> list = this.buffer;
        Object obj = list.get(i3 - 1);
        if ((NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) && (i3 = i3 - 1) == 0) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length < i3) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i3));
        }
        for (int i10 = 0; i10 < i3; i10++) {
            tArr[i10] = list.get(i10);
        }
        if (tArr.length > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    public void replay(ReplaySubject$ReplayDisposable<T> replaySubject$ReplayDisposable) {
        int iIntValue;
        int i3;
        if (replaySubject$ReplayDisposable.getAndIncrement() != 0) {
            return;
        }
        List<Object> list = this.buffer;
        t tVar = replaySubject$ReplayDisposable.downstream;
        Integer num = (Integer) replaySubject$ReplayDisposable.index;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
            replaySubject$ReplayDisposable.index = 0;
        }
        int iAddAndGet = 1;
        while (!replaySubject$ReplayDisposable.cancelled) {
            int i10 = this.size;
            while (i10 != iIntValue) {
                if (replaySubject$ReplayDisposable.cancelled) {
                    replaySubject$ReplayDisposable.index = null;
                    return;
                }
                Object obj = list.get(iIntValue);
                if (this.done && (i3 = iIntValue + 1) == i10 && i3 == (i10 = this.size)) {
                    if (NotificationLite.isComplete(obj)) {
                        tVar.onComplete();
                    } else {
                        tVar.onError(NotificationLite.getError(obj));
                    }
                    replaySubject$ReplayDisposable.index = null;
                    replaySubject$ReplayDisposable.cancelled = true;
                    return;
                }
                tVar.onNext(obj);
                iIntValue++;
            }
            if (iIntValue == this.size) {
                replaySubject$ReplayDisposable.index = Integer.valueOf(iIntValue);
                iAddAndGet = replaySubject$ReplayDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        replaySubject$ReplayDisposable.index = null;
    }

    public int size() {
        int i3 = this.size;
        if (i3 == 0) {
            return 0;
        }
        int i10 = i3 - 1;
        Object obj = this.buffer.get(i10);
        return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i10 : i3;
    }

    public void trimHead() {
    }
}
