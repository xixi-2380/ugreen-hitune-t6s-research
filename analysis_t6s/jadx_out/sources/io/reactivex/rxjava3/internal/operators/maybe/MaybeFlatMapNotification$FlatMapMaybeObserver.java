package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeFlatMapNotification$FlatMapMaybeObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.l, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 4375739915521278546L;
    final Nb.l downstream;
    final Ob.j onCompleteSupplier;
    final Ob.h onErrorMapper;
    final Ob.h onSuccessMapper;
    io.reactivex.rxjava3.disposables.b upstream;

    public MaybeFlatMapNotification$FlatMapMaybeObserver(Nb.l lVar, Ob.h hVar, Ob.h hVar2, Ob.j jVar) {
        this.downstream = lVar;
        this.onSuccessMapper = hVar;
        this.onErrorMapper = hVar2;
        this.onCompleteSupplier = jVar;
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

    @Override // Nb.l
    public void onComplete() {
        try {
            Object obj = this.onCompleteSupplier.get();
            Objects.requireNonNull(obj, "The onCompleteSupplier returned a null MaybeSource");
            Nb.m mVar = (Nb.m) obj;
            if (isDisposed()) {
                return;
            }
            ((Nb.j) mVar).b(new f(this, 0));
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.downstream.onError(th);
        }
    }

    @Override // Nb.l, Nb.A
    public void onError(Throwable th) {
        try {
            Object objApply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(objApply, "The onErrorMapper returned a null MaybeSource");
            Nb.m mVar = (Nb.m) objApply;
            if (isDisposed()) {
                return;
            }
            ((Nb.j) mVar).b(new f(this, 0));
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // Nb.l, Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Nb.l, Nb.A
    public void onSuccess(T t3) {
        try {
            Object objApply = this.onSuccessMapper.apply(t3);
            Objects.requireNonNull(objApply, "The onSuccessMapper returned a null MaybeSource");
            Nb.m mVar = (Nb.m) objApply;
            if (isDisposed()) {
                return;
            }
            ((Nb.j) mVar).b(new f(this, 0));
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.downstream.onError(th);
        }
    }
}
