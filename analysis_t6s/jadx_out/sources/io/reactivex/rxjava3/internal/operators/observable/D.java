package io.reactivex.rxjava3.internal.operators.observable;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class D extends io.reactivex.rxjava3.internal.observers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.t f32853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f32854b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f32856e;

    public D(Nb.t tVar, Object[] objArr) {
        this.f32853a = tVar;
        this.f32854b = objArr;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final void clear() {
        this.c = this.f32854b.length;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32856e = true;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32856e;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return this.c == this.f32854b.length;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final Object poll() {
        int i3 = this.c;
        Object[] objArr = this.f32854b;
        if (i3 == objArr.length) {
            return null;
        }
        this.c = i3 + 1;
        Object obj = objArr[i3];
        Objects.requireNonNull(obj, "The array element is null");
        return obj;
    }

    @Override // io.reactivex.rxjava3.operators.c
    public final int requestFusion(int i3) {
        if ((i3 & 1) == 0) {
            return 0;
        }
        this.f32855d = true;
        return 1;
    }
}
