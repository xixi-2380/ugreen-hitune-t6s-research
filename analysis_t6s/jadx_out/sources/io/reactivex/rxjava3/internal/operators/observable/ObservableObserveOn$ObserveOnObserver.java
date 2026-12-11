package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableObserveOn$ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Nb.t, Runnable {
    private static final long serialVersionUID = 6576896619930983584L;
    final int bufferSize;
    final boolean delayError;
    volatile boolean disposed;
    volatile boolean done;
    final Nb.t downstream;
    Throwable error;
    boolean outputFused;
    io.reactivex.rxjava3.operators.g queue;
    int sourceMode;
    io.reactivex.rxjava3.disposables.b upstream;
    final Nb.w worker;

    public ObservableObserveOn$ObserveOnObserver(Nb.t tVar, Nb.w wVar, boolean z10, int i3) {
        this.downstream = tVar;
        this.worker = wVar;
        this.delayError = z10;
        this.bufferSize = i3;
    }

    public boolean checkTerminated(boolean z10, boolean z11, Nb.t tVar) {
        if (this.disposed) {
            this.queue.clear();
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th = this.error;
        if (this.delayError) {
            if (!z11) {
                return false;
            }
            this.disposed = true;
            if (th != null) {
                tVar.onError(th);
            } else {
                tVar.onComplete();
            }
            this.worker.dispose();
            return true;
        }
        if (th != null) {
            this.disposed = true;
            this.queue.clear();
            tVar.onError(th);
            this.worker.dispose();
            return true;
        }
        if (!z11) {
            return false;
        }
        this.disposed = true;
        tVar.onComplete();
        this.worker.dispose();
        return true;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public void clear() {
        this.queue.clear();
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        this.upstream.dispose();
        this.worker.dispose();
        if (this.outputFused || getAndIncrement() != 0) {
            return;
        }
        this.queue.clear();
    }

    public void drainFused() {
        int iAddAndGet = 1;
        while (!this.disposed) {
            boolean z10 = this.done;
            Throwable th = this.error;
            if (!this.delayError && z10 && th != null) {
                this.disposed = true;
                this.downstream.onError(this.error);
                this.worker.dispose();
                return;
            }
            this.downstream.onNext(null);
            if (z10) {
                this.disposed = true;
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.downstream.onError(th2);
                } else {
                    this.downstream.onComplete();
                }
                this.worker.dispose();
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void drainNormal() {
        io.reactivex.rxjava3.operators.g gVar = this.queue;
        Nb.t tVar = this.downstream;
        int iAddAndGet = 1;
        while (!checkTerminated(this.done, gVar.isEmpty(), tVar)) {
            while (true) {
                boolean z10 = this.done;
                try {
                    Object objPoll = gVar.poll();
                    boolean z11 = objPoll == null;
                    if (checkTerminated(z10, z11, tVar)) {
                        return;
                    }
                    if (z11) {
                        break;
                    } else {
                        tVar.onNext(objPoll);
                    }
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    this.disposed = true;
                    this.upstream.dispose();
                    gVar.clear();
                    tVar.onError(th);
                    this.worker.dispose();
                    return;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.disposed;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // Nb.t
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        schedule();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.error = th;
        this.done = true;
        schedule();
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        if (this.sourceMode != 2) {
            this.queue.offer(t3);
        }
        schedule();
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            if (bVar instanceof io.reactivex.rxjava3.operators.b) {
                io.reactivex.rxjava3.operators.b bVar2 = (io.reactivex.rxjava3.operators.b) bVar;
                int iRequestFusion = bVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = bVar2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    schedule();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = bVar2;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new io.reactivex.rxjava3.operators.h(this.bufferSize);
            this.downstream.onSubscribe(this);
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.g
    public T poll() throws Throwable {
        return (T) this.queue.poll();
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        if ((i3 & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    public void schedule() {
        if (getAndIncrement() == 0) {
            this.worker.a(this);
        }
    }
}
