package androidx.compose.ui;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11060a;

    public f(float f10) {
        this.f11060a = f10;
    }

    @Override // androidx.compose.ui.c
    public final int a(int i3, int i10, LayoutDirection layoutDirection) {
        return androidx.compose.foundation.text.o.b(1, this.f11060a, (i10 - i3) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f11060a, ((f) obj).f11060a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11060a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("Horizontal(bias="), this.f11060a, ')');
    }
}
