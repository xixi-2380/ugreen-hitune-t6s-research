package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f8743b;

    public n0(q0 q0Var) {
        this.f8743b = q0Var;
    }

    @Override // androidx.compose.foundation.layout.F
    public final q0 a(q0 q0Var) {
        return new m0(this.f8743b, q0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            return kotlin.jvm.internal.h.b(((n0) obj).f8743b, this.f8743b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8743b.hashCode();
    }
}
