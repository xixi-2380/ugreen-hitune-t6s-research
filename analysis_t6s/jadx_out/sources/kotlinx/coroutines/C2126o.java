package kotlinx.coroutines;

/* JADX INFO: renamed from: kotlinx.coroutines.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2126o extends AbstractC2119h0 implements InterfaceC2125n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f35337e;

    public C2126o(p0 p0Var) {
        this.f35337e = p0Var;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        this.f35337e.D(i());
    }

    @Override // kotlinx.coroutines.InterfaceC2125n
    public final boolean b(Throwable th) {
        return i().I(th);
    }
}
