package com.ugreen.iot.viewModel;

import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1616f extends C1620h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U0 f29201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.G0 f29202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final L0 f29203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.F0 f29204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f29205i;

    public AbstractC1616f(InterfaceC1618g interfaceC1618g) {
        U0 u0C = AbstractC2086k.c(interfaceC1618g);
        this.f29201e = u0C;
        this.f29202f = new kotlinx.coroutines.flow.G0(u0C);
        L0 l0B = AbstractC2086k.b(0, 0, null, 7);
        this.f29203g = l0B;
        this.f29204h = new kotlinx.coroutines.flow.F0(l0B);
    }

    @Override // androidx.p011lifecycle.i0
    public void f() {
        this.f29205i = true;
    }

    public final InterfaceC1618g l() {
        return (InterfaceC1618g) this.f29201e.getValue();
    }

    public final void m(p051dc.a aVar) {
        if (this.f29205i) {
            return;
        }
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new BaseStateViewModel$sendEffect$1(this, aVar, null), 3);
    }
}
