package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f8613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T.b f8614b;

    public I(q0 q0Var, T.b bVar) {
        this.f8613a = q0Var;
        this.f8614b = bVar;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float a() {
        q0 q0Var = this.f8613a;
        T.b bVar = this.f8614b;
        return bVar.b0(q0Var.a(bVar));
    }

    @Override // androidx.compose.foundation.layout.U
    public final float b(LayoutDirection layoutDirection) {
        q0 q0Var = this.f8613a;
        T.b bVar = this.f8614b;
        return bVar.b0(q0Var.c(bVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.U
    public final float c(LayoutDirection layoutDirection) {
        q0 q0Var = this.f8613a;
        T.b bVar = this.f8614b;
        return bVar.b0(q0Var.d(bVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.U
    public final float d() {
        q0 q0Var = this.f8613a;
        T.b bVar = this.f8614b;
        return bVar.b0(q0Var.b(bVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i3 = (I) obj;
        return kotlin.jvm.internal.h.b(this.f8613a, i3.f8613a) && kotlin.jvm.internal.h.b(this.f8614b, i3.f8614b);
    }

    public final int hashCode() {
        return this.f8614b.hashCode() + (this.f8613a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f8613a + ", density=" + this.f8614b + ')';
    }
}
