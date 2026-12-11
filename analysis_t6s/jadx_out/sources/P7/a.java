package P7;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.facebook.imagepipeline.nativecode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4103b;

    public a(int i3) {
        this.f4103b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f4103b == ((a) obj).f4103b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4103b);
    }

    public final String toString() {
        return d1.m(this.f4103b, "DrawableRes(resId=", ")");
    }
}
