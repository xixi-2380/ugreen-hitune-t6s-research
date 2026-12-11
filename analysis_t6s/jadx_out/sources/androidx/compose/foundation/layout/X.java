package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class X implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f8671a;

    public X(U u3) {
        this.f8671a = u3;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int a(T.b bVar) {
        return bVar.L(this.f8671a.a());
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int b(T.b bVar) {
        return bVar.L(this.f8671a.d());
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int c(T.b bVar, LayoutDirection layoutDirection) {
        return bVar.L(this.f8671a.b(layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int d(T.b bVar, LayoutDirection layoutDirection) {
        return bVar.L(this.f8671a.c(layoutDirection));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof X) {
            return kotlin.jvm.internal.h.b(((X) obj).f8671a, this.f8671a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8671a.hashCode();
    }

    public final String toString() {
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        U u3 = this.f8671a;
        return "PaddingValues(" + ((Object) T.e.b(u3.b(layoutDirection))) + ", " + ((Object) T.e.b(u3.d())) + ", " + ((Object) T.e.b(u3.c(layoutDirection))) + ", " + ((Object) T.e.b(u3.a())) + ')';
    }
}
