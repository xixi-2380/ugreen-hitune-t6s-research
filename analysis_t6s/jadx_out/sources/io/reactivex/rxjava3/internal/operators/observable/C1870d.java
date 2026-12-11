package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1870d extends Nb.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rb.a f32913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32914b;
    public final AtomicInteger c = new AtomicInteger();

    public C1870d(Rb.a aVar, int i3) {
        this.f32913a = aVar;
        this.f32914b = i3;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        Rb.a aVar = this.f32913a;
        aVar.subscribe(tVar);
        if (this.c.incrementAndGet() == this.f32914b) {
            aVar.u(io.reactivex.rxjava3.internal.functions.c.f32733d);
        }
    }
}
