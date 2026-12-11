package T;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements U.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4797a;

    public l(float f10) {
        this.f4797a = f10;
    }

    @Override // U.a
    public final float a(float f10) {
        return f10 / this.f4797a;
    }

    @Override // U.a
    public final float b(float f10) {
        return f10 * this.f4797a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.f4797a, ((l) obj).f4797a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4797a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f4797a, ')');
    }
}
