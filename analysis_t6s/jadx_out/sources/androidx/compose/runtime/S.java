package androidx.compose.runtime;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S implements T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f10666a;

    public S(p051dc.a aVar) {
        this.f10666a = kotlin.d.b(aVar);
    }

    @Override // androidx.compose.runtime.T0
    public final Object a(InterfaceC0688l0 interfaceC0688l0) {
        return this.f10666a.getValue();
    }
}
