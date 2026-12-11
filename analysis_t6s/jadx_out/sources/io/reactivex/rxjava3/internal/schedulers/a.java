package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Nb.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pb.a f33023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.disposables.a f33024b;
    public final Pb.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f33025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f33026e;

    public a(c cVar) {
        this.f33025d = cVar;
        Pb.a aVar = new Pb.a();
        this.f33023a = aVar;
        io.reactivex.rxjava3.disposables.a aVar2 = new io.reactivex.rxjava3.disposables.a();
        this.f33024b = aVar2;
        Pb.a aVar3 = new Pb.a();
        this.c = aVar3;
        aVar3.b(aVar);
        aVar3.b(aVar2);
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b a(Runnable runnable) {
        return this.f33026e ? EmptyDisposable.INSTANCE : this.f33025d.f(runnable, 0L, TimeUnit.MILLISECONDS, this.f33023a);
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f33026e ? EmptyDisposable.INSTANCE : this.f33025d.f(runnable, j, timeUnit, this.f33024b);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.f33026e) {
            return;
        }
        this.f33026e = true;
        this.c.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f33026e;
    }
}
