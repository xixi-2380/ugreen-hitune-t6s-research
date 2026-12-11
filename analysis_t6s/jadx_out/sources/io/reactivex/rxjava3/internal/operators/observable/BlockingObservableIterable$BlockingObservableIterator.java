package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class BlockingObservableIterable$BlockingObservableIterator<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.t, Iterator<T>, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 6695226475494099826L;
    final Condition condition;
    volatile boolean done;
    volatile Throwable error;
    final Lock lock;
    final io.reactivex.rxjava3.operators.h queue;

    public BlockingObservableIterable$BlockingObservableIterator(int i3) {
        this.queue = new io.reactivex.rxjava3.operators.h(i3);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        signalConsumer();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (!isDisposed()) {
            boolean z10 = this.done;
            boolean zIsEmpty = this.queue.isEmpty();
            if (z10) {
                Throwable th = this.error;
                if (th != null) {
                    throw io.reactivex.rxjava3.internal.util.d.f(th);
                }
                if (zIsEmpty) {
                    return false;
                }
            }
            if (!zIsEmpty) {
                return true;
            }
            try {
                this.lock.lock();
                while (!this.done && this.queue.isEmpty() && !isDisposed()) {
                    try {
                        this.condition.await();
                    } catch (Throwable th2) {
                        this.lock.unlock();
                        throw th2;
                    }
                }
                this.lock.unlock();
            } catch (InterruptedException e10) {
                DisposableHelper.dispose(this);
                signalConsumer();
                throw io.reactivex.rxjava3.internal.util.d.f(e10);
            }
        }
        Throwable th3 = this.error;
        if (th3 == null) {
            return false;
        }
        throw io.reactivex.rxjava3.internal.util.d.f(th3);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            return (T) this.queue.poll();
        }
        throw new NoSuchElementException();
    }

    @Override // Nb.t
    public void onComplete() {
        this.done = true;
        signalConsumer();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        signalConsumer();
    }

    @Override // Nb.t
    public void onNext(T t3) {
        this.queue.offer(t3);
        signalConsumer();
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    public void signalConsumer() {
        this.lock.lock();
        try {
            this.condition.signalAll();
        } finally {
            this.lock.unlock();
        }
    }
}
