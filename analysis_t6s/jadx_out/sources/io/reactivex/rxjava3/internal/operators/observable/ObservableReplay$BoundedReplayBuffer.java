package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class ObservableReplay$BoundedReplayBuffer<T> extends AtomicReference<ObservableReplay$Node> implements W {
    private static final long serialVersionUID = 2346567790059478686L;
    final boolean eagerTruncate;
    int size;
    ObservableReplay$Node tail;

    public ObservableReplay$BoundedReplayBuffer(boolean z10) {
        this.eagerTruncate = z10;
        ObservableReplay$Node observableReplay$Node = new ObservableReplay$Node(null);
        this.tail = observableReplay$Node;
        set(observableReplay$Node);
    }

    public final void addLast(ObservableReplay$Node observableReplay$Node) {
        this.tail.set(observableReplay$Node);
        this.tail = observableReplay$Node;
        this.size++;
    }

    public final void collect(Collection<? super T> collection) {
        ObservableReplay$Node head = getHead();
        while (true) {
            head = head.get();
            if (head == null) {
                return;
            }
            Object objLeaveTransform = leaveTransform(head.value);
            if (NotificationLite.isComplete(objLeaveTransform) || NotificationLite.isError(objLeaveTransform)) {
                return;
            } else {
                collection.add((Object) NotificationLite.getValue(objLeaveTransform));
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public final void complete() {
        addLast(new ObservableReplay$Node(enterTransform(NotificationLite.complete())));
        truncateFinal();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public final void error(Throwable th) {
        addLast(new ObservableReplay$Node(enterTransform(NotificationLite.error(th))));
        truncateFinal();
    }

    public ObservableReplay$Node getHead() {
        return get();
    }

    public boolean hasCompleted() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isComplete(leaveTransform(obj));
    }

    public boolean hasError() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isError(leaveTransform(obj));
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public final void next(T t3) {
        addLast(new ObservableReplay$Node(enterTransform(NotificationLite.next(t3))));
        truncate();
    }

    public final void removeFirst() {
        ObservableReplay$Node observableReplay$Node = get().get();
        this.size--;
        setFirst(observableReplay$Node);
    }

    public final void removeSome(int i3) {
        ObservableReplay$Node observableReplay$Node = get();
        while (i3 > 0) {
            observableReplay$Node = observableReplay$Node.get();
            i3--;
            this.size--;
        }
        setFirst(observableReplay$Node);
        ObservableReplay$Node observableReplay$Node2 = get();
        if (observableReplay$Node2.get() == null) {
            this.tail = observableReplay$Node2;
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.W
    public final void replay(ObservableReplay$InnerDisposable<T> observableReplay$InnerDisposable) {
        if (observableReplay$InnerDisposable.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        do {
            ObservableReplay$Node head = (ObservableReplay$Node) observableReplay$InnerDisposable.index();
            if (head == null) {
                head = getHead();
                observableReplay$InnerDisposable.index = head;
            }
            while (true) {
                if (observableReplay$InnerDisposable.isDisposed()) {
                    observableReplay$InnerDisposable.index = null;
                    return;
                }
                ObservableReplay$Node observableReplay$Node = head.get();
                if (observableReplay$Node != null) {
                    if (NotificationLite.accept(leaveTransform(observableReplay$Node.value), observableReplay$InnerDisposable.child)) {
                        observableReplay$InnerDisposable.index = null;
                        return;
                    }
                    head = observableReplay$Node;
                }
            }
            observableReplay$InnerDisposable.index = head;
            iAddAndGet = observableReplay$InnerDisposable.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public final void setFirst(ObservableReplay$Node observableReplay$Node) {
        if (this.eagerTruncate) {
            ObservableReplay$Node observableReplay$Node2 = new ObservableReplay$Node(null);
            observableReplay$Node2.lazySet(observableReplay$Node.get());
            observableReplay$Node = observableReplay$Node2;
        }
        set(observableReplay$Node);
    }

    public final void trimHead() {
        ObservableReplay$Node observableReplay$Node = get();
        if (observableReplay$Node.value != null) {
            ObservableReplay$Node observableReplay$Node2 = new ObservableReplay$Node(null);
            observableReplay$Node2.lazySet(observableReplay$Node.get());
            set(observableReplay$Node2);
        }
    }

    public abstract void truncate();

    public void truncateFinal() {
        trimHead();
    }

    public Object enterTransform(Object obj) {
        return obj;
    }

    public Object leaveTransform(Object obj) {
        return obj;
    }
}
