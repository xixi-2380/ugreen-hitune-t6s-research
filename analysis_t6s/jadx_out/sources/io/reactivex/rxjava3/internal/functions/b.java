package io.reactivex.rxjava3.internal.functions;

import Ob.h;
import Ob.j;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Callable, j, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32730a;

    public b(Throwable th) {
        this.f32730a = th;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        return this.f32730a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f32730a;
    }

    @Override // Ob.j
    public final Object get() {
        return this.f32730a;
    }
}
