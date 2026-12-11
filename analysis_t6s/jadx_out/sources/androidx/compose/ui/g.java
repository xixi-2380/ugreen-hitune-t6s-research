package androidx.compose.ui;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11104a;

    public g(float f10) {
        this.f11104a = f10;
    }

    @Override // androidx.compose.ui.c
    public final int a(int i3, int i10, LayoutDirection layoutDirection) {
        float f10 = (i10 - i3) / 2.0f;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f11 = this.f11104a;
        if (layoutDirection != layoutDirection2) {
            f11 *= -1;
        }
        return androidx.compose.foundation.text.o.b(1, f11, f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Float.compare(this.f11104a, ((g) obj).f11104a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11104a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("Horizontal(bias="), this.f11104a, ')');
    }
}
