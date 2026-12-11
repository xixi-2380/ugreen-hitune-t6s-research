package androidx.p011lifecycle;

import J5.a;
import N7.k;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: renamed from: androidx.lifecycle.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0961t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0960s f13221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lifecycle$State f13222b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f13223d;

    public C0961t(AbstractC0960s lifecycle, Lifecycle$State minState, k dispatchQueue, InterfaceC2117g0 interfaceC2117g0) {
        h.g(lifecycle, "lifecycle");
        h.g(minState, "minState");
        h.g(dispatchQueue, "dispatchQueue");
        this.f13221a = lifecycle;
        this.f13222b = minState;
        this.c = dispatchQueue;
        a aVar = new a(2, this, interfaceC2117g0);
        this.f13223d = aVar;
        if (lifecycle.b() != Lifecycle$State.DESTROYED) {
            lifecycle.a(aVar);
        } else {
            interfaceC2117g0.a(null);
            a();
        }
    }

    public final void a() {
        this.f13221a.c(this.f13223d);
        k kVar = this.c;
        kVar.f3774b = true;
        kVar.a();
    }
}
