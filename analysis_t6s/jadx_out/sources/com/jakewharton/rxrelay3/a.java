package com.jakewharton.rxrelay3;

import Nb.t;
import Ob.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements io.reactivex.rxjava3.disposables.b, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f22613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f22614b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B5.b f22616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f22618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f22619h;

    public a(t tVar, b bVar) {
        this.f22613a = tVar;
        this.f22614b = bVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.f22618g) {
            return;
        }
        this.f22618g = true;
        this.f22614b.w(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f22618g;
    }

    @Override // Ob.i
    public final boolean test(Object obj) {
        if (this.f22618g) {
            return false;
        }
        this.f22613a.onNext(obj);
        return false;
    }
}
