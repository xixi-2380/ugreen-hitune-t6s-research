package kotlinx.coroutines.channels;

import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends g implements p {
    @Override // kotlinx.coroutines.AbstractC2054a
    public final void k0(Throwable th, boolean z10) {
        if (this.f35113d.m(th, false) || z10) {
            return;
        }
        D.u(th, this.c);
    }

    @Override // kotlinx.coroutines.AbstractC2054a
    public final void l0(Object obj) {
        this.f35113d.q(null);
    }

    @Override // kotlinx.coroutines.channels.p
    public final s w() {
        return this;
    }
}
