package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC0379g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0390s f8132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RepeatMode f8133b;
    public final long c;

    public B(InterfaceC0390s interfaceC0390s, RepeatMode repeatMode, long j) {
        this.f8132a = interfaceC0390s;
        this.f8133b = repeatMode;
        this.c = j;
    }

    @Override // androidx.compose.animation.core.InterfaceC0379g
    public final c0 a(Z z10) {
        e0 e0VarA = this.f8132a.a(z10);
        Z3.c cVar = new Z3.c();
        cVar.c = e0VarA;
        cVar.f6512d = this.f8133b;
        cVar.f6510a = ((long) (e0VarA.n() + e0VarA.i())) * 1000000;
        cVar.f6511b = this.c * 1000000;
        return cVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            B b10 = (B) obj;
            if (b10.f8132a.equals(this.f8132a) && b10.f8133b == this.f8133b && b10.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.f8133b.hashCode() + (this.f8132a.hashCode() * 31)) * 31);
    }
}
