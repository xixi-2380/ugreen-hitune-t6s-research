package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0241a f32766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.g f32767b;
    public final Ob.g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ob.a f32768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ob.a f32769e;

    public h(AbstractC0241a abstractC0241a, Ob.g gVar, Ob.g gVar2, Ob.a aVar, Ob.a aVar2) {
        this.f32766a = abstractC0241a;
        this.f32767b = gVar;
        this.c = gVar2;
        this.f32768d = aVar;
        this.f32769e = aVar2;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        this.f32766a.g(new g(this, interfaceC0243c));
    }
}
