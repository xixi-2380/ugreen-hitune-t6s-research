package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0473y extends AbstractC0451b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.h f8791g;

    public C0473y(androidx.compose.ui.h hVar) {
        this.f8791g = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0473y) && this.f8791g.equals(((C0473y) obj).f8791g);
    }

    @Override // androidx.compose.foundation.layout.AbstractC0451b
    public final int f(int i3, LayoutDirection layoutDirection) {
        return this.f8791g.a(0, i3);
    }

    public final int hashCode() {
        return Float.hashCode(this.f8791g.f11362a);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.f8791g + ')';
    }
}
