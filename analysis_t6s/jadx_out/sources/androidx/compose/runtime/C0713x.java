package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0713x implements InterfaceC0710u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f10992a;

    public C0713x(kotlinx.coroutines.internal.e eVar) {
        this.f10992a = eVar;
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
        kotlinx.coroutines.D.i(this.f10992a, new LeftCompositionCancellationException());
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        kotlinx.coroutines.D.i(this.f10992a, new LeftCompositionCancellationException());
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
    }
}
