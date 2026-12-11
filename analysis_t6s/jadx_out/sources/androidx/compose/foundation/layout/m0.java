package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f8739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f8740b;

    public m0(q0 q0Var, q0 q0Var2) {
        this.f8739a = q0Var;
        this.f8740b = q0Var2;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int a(T.b bVar) {
        return Math.max(this.f8739a.a(bVar), this.f8740b.a(bVar));
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int b(T.b bVar) {
        return Math.max(this.f8739a.b(bVar), this.f8740b.b(bVar));
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int c(T.b bVar, LayoutDirection layoutDirection) {
        return Math.max(this.f8739a.c(bVar, layoutDirection), this.f8740b.c(bVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int d(T.b bVar, LayoutDirection layoutDirection) {
        return Math.max(this.f8739a.d(bVar, layoutDirection), this.f8740b.d(bVar, layoutDirection));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return kotlin.jvm.internal.h.b(m0Var.f8739a, this.f8739a) && kotlin.jvm.internal.h.b(m0Var.f8740b, this.f8740b);
    }

    public final int hashCode() {
        return (this.f8740b.hashCode() * 31) + this.f8739a.hashCode();
    }

    public final String toString() {
        return "(" + this.f8739a + " ∪ " + this.f8740b + ')';
    }
}
