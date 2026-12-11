package L;

import D0.c;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3143b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3144d;

    public b(long j, int i3, float f10, float f11) {
        this.f3142a = f10;
        this.f3143b = f11;
        this.c = j;
        this.f3144d = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f3142a == this.f3142a && bVar.f3143b == this.f3143b && bVar.c == this.c && bVar.f3144d == this.f3144d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3144d) + d1.d(d1.b(Float.hashCode(this.f3142a) * 31, this.f3143b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb2.append(this.f3142a);
        sb2.append(",horizontalScrollPixels=");
        sb2.append(this.f3143b);
        sb2.append(",uptimeMillis=");
        sb2.append(this.c);
        sb2.append(",deviceId=");
        return c.m(sb2, this.f3144d, ')');
    }
}
