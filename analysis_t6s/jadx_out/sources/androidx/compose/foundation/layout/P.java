package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f8641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8642b;

    public P(q0 q0Var, int i3) {
        this.f8641a = q0Var;
        this.f8642b = i3;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int a(T.b bVar) {
        if ((this.f8642b & 32) != 0) {
            return this.f8641a.a(bVar);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int b(T.b bVar) {
        if ((this.f8642b & 16) != 0) {
            return this.f8641a.b(bVar);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int c(T.b bVar, LayoutDirection layoutDirection) {
        if (((layoutDirection == LayoutDirection.Ltr ? 8 : 2) & this.f8642b) != 0) {
            return this.f8641a.c(bVar, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int d(T.b bVar, LayoutDirection layoutDirection) {
        if (((layoutDirection == LayoutDirection.Ltr ? 4 : 1) & this.f8642b) != 0) {
            return this.f8641a.d(bVar, layoutDirection);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        return kotlin.jvm.internal.h.b(this.f8641a, p3.f8641a) && this.f8642b == p3.f8642b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8642b) + (this.f8641a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f8641a);
        sb2.append(" only ");
        StringBuilder sb3 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb4 = new StringBuilder();
        int i3 = this.f8642b;
        int i10 = AbstractC0451b.f8682a;
        if ((i3 & i10) == i10) {
            AbstractC0451b.u(sb4, "Start");
        }
        int i11 = AbstractC0451b.c;
        if ((i3 & i11) == i11) {
            AbstractC0451b.u(sb4, "Left");
        }
        if ((i3 & 16) == 16) {
            AbstractC0451b.u(sb4, "Top");
        }
        int i12 = AbstractC0451b.f8683b;
        if ((i3 & i12) == i12) {
            AbstractC0451b.u(sb4, "End");
        }
        int i13 = AbstractC0451b.f8684d;
        if ((i3 & i13) == i13) {
            AbstractC0451b.u(sb4, "Right");
        }
        if ((i3 & 32) == 32) {
            AbstractC0451b.u(sb4, "Bottom");
        }
        String string = sb4.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        sb3.append(string);
        sb3.append(')');
        sb2.append((Object) sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}
