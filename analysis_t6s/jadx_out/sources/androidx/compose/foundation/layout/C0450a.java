package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0450a implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f8675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f8676b;

    public C0450a(X x, q0 q0Var) {
        this.f8675a = x;
        this.f8676b = q0Var;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int a(T.b bVar) {
        return this.f8676b.a(bVar) + this.f8675a.a(bVar);
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int b(T.b bVar) {
        return this.f8676b.b(bVar) + this.f8675a.b(bVar);
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int c(T.b bVar, LayoutDirection layoutDirection) {
        return this.f8676b.c(bVar, layoutDirection) + this.f8675a.c(bVar, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int d(T.b bVar, LayoutDirection layoutDirection) {
        return this.f8676b.d(bVar, layoutDirection) + this.f8675a.d(bVar, layoutDirection);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0450a)) {
            return false;
        }
        C0450a c0450a = (C0450a) obj;
        return c0450a.f8675a.equals(this.f8675a) && kotlin.jvm.internal.h.b(c0450a.f8676b, this.f8676b);
    }

    public final int hashCode() {
        return (this.f8676b.hashCode() * 31) + this.f8675a.f8671a.hashCode();
    }

    public final String toString() {
        return "(" + this.f8675a + " + " + this.f8676b + ')';
    }
}
