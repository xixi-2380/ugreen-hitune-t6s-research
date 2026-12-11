package p249u;

import F.f;
import T.b;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f37764a;

    public d(float f10) {
        this.f37764a = f10;
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO || f10 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p249u.a
    public final float a(b bVar, long j) {
        return (this.f37764a / 100.0f) * f.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f37764a, ((d) obj).f37764a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f37764a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f37764a + "%)";
    }
}
