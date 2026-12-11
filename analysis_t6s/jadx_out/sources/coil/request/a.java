package coil.request;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0960s f14347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2117g0 f14348b;

    public a(AbstractC0960s abstractC0960s, InterfaceC2117g0 interfaceC2117g0) {
        this.f14347a = abstractC0960s;
        this.f14348b = interfaceC2117g0;
    }

    @Override // coil.request.o
    public final void complete() {
        this.f14347a.c(this);
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        this.f14348b.a(null);
    }

    @Override // coil.request.o
    public final void start() {
        this.f14347a.a(this);
    }
}
