package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements t, io.reactivex.rxjava3.operators.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32738b;
    public io.reactivex.rxjava3.operators.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32740e;

    public a(t tVar) {
        this.f32737a = tVar;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final void clear() {
        this.c.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32738b.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32738b.isDisposed();
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f32739d) {
            return;
        }
        this.f32739d = true;
        this.f32737a.onComplete();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.f32739d) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.f32739d = true;
            this.f32737a.onError(th);
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.f32738b, bVar)) {
            this.f32738b = bVar;
            if (bVar instanceof io.reactivex.rxjava3.operators.b) {
                this.c = (io.reactivex.rxjava3.operators.b) bVar;
            }
            this.f32737a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        io.reactivex.rxjava3.operators.b bVar = this.c;
        if (bVar == null || (i3 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = bVar.requestFusion(i3);
        if (iRequestFusion == 0) {
            return iRequestFusion;
        }
        this.f32740e = iRequestFusion;
        return iRequestFusion;
    }
}
