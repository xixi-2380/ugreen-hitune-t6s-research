package io.reactivex.rxjava3.internal.jdk8;

import Nb.t;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableFromCompletionStage$CompletionStageHandler<T> extends DeferredScalarDisposable<T> implements BiConsumer<T, Throwable> {
    private static final long serialVersionUID = 4665335664328839859L;
    final ObservableFromCompletionStage$BiConsumerAtomicReference<T> whenReference;

    public ObservableFromCompletionStage$CompletionStageHandler(t tVar, ObservableFromCompletionStage$BiConsumerAtomicReference<T> observableFromCompletionStage$BiConsumerAtomicReference) {
        super(tVar);
        this.whenReference = observableFromCompletionStage$BiConsumerAtomicReference;
    }

    @Override // io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable, io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.b
    public void dispose() {
        super.dispose();
        this.whenReference.set(null);
    }

    @Override // java.util.function.BiConsumer
    public void accept(T t3, Throwable th) {
        if (th != null) {
            this.downstream.onError(th);
        } else if (t3 != null) {
            complete(t3);
        } else {
            this.downstream.onError(new NullPointerException("The CompletionStage terminated with null."));
        }
    }
}
