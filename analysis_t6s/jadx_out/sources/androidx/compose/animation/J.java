package androidx.compose.animation;

import androidx.appcompat.widget.d1;
import androidx.compose.animation.core.Y;
import androidx.compose.ui.graphics.c0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8113b;
    public final Y c;

    public J(float f10, long j, Y y6) {
        this.f8112a = f10;
        this.f8113b = j;
        this.c = y6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J) {
            J j = (J) obj;
            if (Float.compare(this.f8112a, j.f8112a) == 0) {
                long j2 = j.f8113b;
                int i3 = c0.c;
                if (this.f8113b == j2 && this.c.equals(j.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f8112a) * 31;
        int i3 = c0.c;
        return this.c.hashCode() + d1.d(iHashCode, 31, this.f8113b);
    }

    public final String toString() {
        return "Scale(scale=" + this.f8112a + ", transformOrigin=" + ((Object) c0.a(this.f8113b)) + ", animationSpec=" + this.c + ')';
    }
}
