package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11331a;

    public k(float f10) {
        this.f11331a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Float.compare(this.f11331a, ((k) obj).f11331a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11331a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("RelativeHorizontalTo(dx="), this.f11331a, ')');
    }
}
