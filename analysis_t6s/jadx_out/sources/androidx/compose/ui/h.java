package androidx.compose.ui;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11362a;

    public h(float f10) {
        this.f11362a = f10;
    }

    public final int a(int i3, int i10) {
        return androidx.compose.foundation.text.o.b(1, this.f11362a, (i10 - i3) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Float.compare(this.f11362a, ((h) obj).f11362a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11362a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("Vertical(bias="), this.f11362a, ')');
    }
}
