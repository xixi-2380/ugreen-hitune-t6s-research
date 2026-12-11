package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class P implements InterfaceC2057b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35059a;

    public P(boolean z10) {
        this.f35059a = z10;
    }

    @Override // kotlinx.coroutines.InterfaceC2057b0
    public final s0 c() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC2057b0
    public final boolean isActive() {
        return this.f35059a;
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("Empty{"), this.f35059a ? "Active" : "New", '}');
    }
}
