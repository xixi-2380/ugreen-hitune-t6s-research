package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.C;
import Nb.x;
import Nb.y;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f33015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33016b;
    public final TimeUnit c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f33017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C f33018e;

    public h(y yVar, long j, TimeUnit timeUnit, x xVar, C c) {
        this.f33015a = yVar;
        this.f33016b = j;
        this.c = timeUnit;
        this.f33017d = xVar;
        this.f33018e = c;
    }

    @Override // Nb.y
    public final void f(A a2) {
        SingleTimeout$TimeoutMainObserver singleTimeout$TimeoutMainObserver = new SingleTimeout$TimeoutMainObserver(a2, this.f33018e, this.f33016b, this.c);
        a2.onSubscribe(singleTimeout$TimeoutMainObserver);
        DisposableHelper.replace(singleTimeout$TimeoutMainObserver.task, this.f33017d.f(singleTimeout$TimeoutMainObserver, this.f33016b, this.c));
        this.f33015a.e(singleTimeout$TimeoutMainObserver);
    }
}
