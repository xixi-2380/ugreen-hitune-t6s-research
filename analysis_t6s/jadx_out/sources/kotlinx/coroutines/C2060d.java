package kotlinx.coroutines;

/* JADX INFO: renamed from: kotlinx.coroutines.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2060d implements InterfaceC2120i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2058c[] f35124a;

    public C2060d(C2058c[] c2058cArr) {
        this.f35124a = c2058cArr;
    }

    @Override // kotlinx.coroutines.InterfaceC2120i
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (C2058c c2058c : this.f35124a) {
            N n6 = c2058c.f35080f;
            if (n6 == null) {
                kotlin.jvm.internal.h.n("handle");
                throw null;
            }
            n6.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f35124a + ']';
    }
}
