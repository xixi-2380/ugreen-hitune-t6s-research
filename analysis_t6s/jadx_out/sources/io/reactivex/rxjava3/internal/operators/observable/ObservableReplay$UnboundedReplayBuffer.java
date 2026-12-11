package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableReplay$UnboundedReplayBuffer<T> extends ArrayList<Object> implements W {
    private static final long serialVersionUID = 7063189396499112664L;
    volatile int size;

    public ObservableReplay$UnboundedReplayBuffer(int i3) {
        super(i3);
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public void complete() {
        add(NotificationLite.complete());
        this.size++;
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public void error(Throwable th) {
        add(NotificationLite.error(th));
        this.size++;
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public void next(T t3) {
        add(NotificationLite.next(t3));
        this.size++;
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public void replay(ObservableReplay$InnerDisposable<T> observableReplay$InnerDisposable) {
        if (observableReplay$InnerDisposable.getAndIncrement() != 0) {
            return;
        }
        Nb.t tVar = observableReplay$InnerDisposable.child;
        int iAddAndGet = 1;
        while (!observableReplay$InnerDisposable.isDisposed()) {
            int i3 = this.size;
            Integer num = (Integer) observableReplay$InnerDisposable.index();
            int iIntValue = num != null ? num.intValue() : 0;
            while (iIntValue < i3) {
                if (NotificationLite.accept(get(iIntValue), tVar) || observableReplay$InnerDisposable.isDisposed()) {
                    return;
                } else {
                    iIntValue++;
                }
            }
            observableReplay$InnerDisposable.index = Integer.valueOf(iIntValue);
            iAddAndGet = observableReplay$InnerDisposable.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }
}
