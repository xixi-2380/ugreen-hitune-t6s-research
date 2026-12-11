package io.reactivex.rxjava3.internal.operators.observable;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class F extends io.reactivex.rxjava3.internal.observers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.t f32858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f32859b;
    public volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32862f;

    public F(Nb.t tVar, Iterator it) {
        this.f32858a = tVar;
        this.f32859b = it;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final void clear() {
        this.f32861e = true;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.c = true;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.c;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return this.f32861e;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final Object poll() {
        if (this.f32861e) {
            return null;
        }
        boolean z10 = this.f32862f;
        Iterator it = this.f32859b;
        if (!z10) {
            this.f32862f = true;
        } else if (!it.hasNext()) {
            this.f32861e = true;
            return null;
        }
        Object next = it.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        return next;
    }

    @Override // io.reactivex.rxjava3.operators.c
    public final int requestFusion(int i3) {
        if ((i3 & 1) == 0) {
            return 0;
        }
        this.f32860d = true;
        return 1;
    }
}
