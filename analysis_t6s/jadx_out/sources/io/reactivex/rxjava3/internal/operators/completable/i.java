package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import Nb.x;
import androidx.core.view.RunnableC0892p0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0241a f32770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32771b;
    public final TimeUnit c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f32772d;

    public i(AbstractC0241a abstractC0241a, long j, TimeUnit timeUnit, x xVar) {
        this.f32770a = abstractC0241a;
        this.f32771b = j;
        this.c = timeUnit;
        this.f32772d = xVar;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        io.reactivex.rxjava3.disposables.a aVar = new io.reactivex.rxjava3.disposables.a();
        interfaceC0243c.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        aVar.b(this.f32772d.f(new RunnableC0892p0(this, atomicBoolean, aVar, interfaceC0243c, 4, false), this.f32771b, this.c));
        this.f32770a.g(new J(4, aVar, atomicBoolean, interfaceC0243c));
    }
}
