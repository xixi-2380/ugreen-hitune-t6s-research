package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.C;
import Nb.y;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleFlatMapNotification$FlatMapSingleObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements A, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 4375739915521278546L;
    final A downstream;
    final Ob.h onErrorMapper;
    final Ob.h onSuccessMapper;
    io.reactivex.rxjava3.disposables.b upstream;

    public SingleFlatMapNotification$FlatMapSingleObserver(A a2, Ob.h hVar, Ob.h hVar2) {
        this.downstream = a2;
        this.onSuccessMapper = hVar;
        this.onErrorMapper = hVar2;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        this.upstream.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        try {
            Object objApply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(objApply, "The onErrorMapper returned a null SingleSource");
            C c = (C) objApply;
            if (isDisposed()) {
                return;
            }
            ((y) c).e(new f(this));
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.A
    public void onSuccess(T t3) {
        try {
            Object objApply = this.onSuccessMapper.apply(t3);
            Objects.requireNonNull(objApply, "The onSuccessMapper returned a null SingleSource");
            C c = (C) objApply;
            if (isDisposed()) {
                return;
            }
            ((y) c).e(new f(this));
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.downstream.onError(th);
        }
    }
}
