package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0472x extends AbstractC0451b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.c f8790g;

    public C0472x(androidx.compose.ui.g gVar) {
        this.f8790g = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0472x) && kotlin.jvm.internal.h.b(this.f8790g, ((C0472x) obj).f8790g);
    }

    @Override // androidx.compose.foundation.layout.AbstractC0451b
    public final int f(int i3, LayoutDirection layoutDirection) {
        return this.f8790g.a(0, i3, layoutDirection);
    }

    public final int hashCode() {
        return this.f8790g.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f8790g + ')';
    }
}
