package Zc;

import kotlinx.coroutines.AbstractC2133w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends AbstractC2133w {
    public static final l c = new l();

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(kotlin.coroutines.h hVar, Runnable runnable) {
        e eVar = e.f6821d;
        eVar.c.c(runnable, k.f6831h, false);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void d0(kotlin.coroutines.h hVar, Runnable runnable) {
        e eVar = e.f6821d;
        eVar.c.c(runnable, k.f6831h, true);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final AbstractC2133w f0(int i3) {
        kotlinx.coroutines.internal.a.b(i3);
        return i3 >= k.f6827d ? this : super.f0(i3);
    }
}
