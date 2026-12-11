package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V extends F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f8665b;

    public V(U u3) {
        this.f8665b = u3;
    }

    @Override // androidx.compose.foundation.layout.F
    public final q0 a(q0 q0Var) {
        return new C0450a(new X(this.f8665b), q0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof V) {
            return kotlin.jvm.internal.h.b(((V) obj).f8665b, this.f8665b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8665b.hashCode();
    }
}
