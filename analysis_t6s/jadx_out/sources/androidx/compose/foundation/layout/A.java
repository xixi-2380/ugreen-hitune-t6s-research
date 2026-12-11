package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f8595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f8596b;

    public A(q0 q0Var, q0 q0Var2) {
        this.f8595a = q0Var;
        this.f8596b = q0Var2;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int a(T.b bVar) {
        int iA = this.f8595a.a(bVar) - this.f8596b.a(bVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int b(T.b bVar) {
        int iB = this.f8595a.b(bVar) - this.f8596b.b(bVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int c(T.b bVar, LayoutDirection layoutDirection) {
        int iC = this.f8595a.c(bVar, layoutDirection) - this.f8596b.c(bVar, layoutDirection);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int d(T.b bVar, LayoutDirection layoutDirection) {
        int iD = this.f8595a.d(bVar, layoutDirection) - this.f8596b.d(bVar, layoutDirection);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return kotlin.jvm.internal.h.b(a2.f8595a, this.f8595a) && kotlin.jvm.internal.h.b(a2.f8596b, this.f8596b);
    }

    public final int hashCode() {
        return this.f8596b.hashCode() + (this.f8595a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f8595a + " - " + this.f8596b + ')';
    }
}
