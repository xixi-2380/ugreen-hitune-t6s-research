package androidx.compose.ui.text.style;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final n c = new n(1.0f, CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f12420b;

    public n(float f10, float f11) {
        this.f12419a = f10;
        this.f12420b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f12419a == nVar.f12419a && this.f12420b == nVar.f12420b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12420b) + (Float.hashCode(this.f12419a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f12419a);
        sb2.append(", skewX=");
        return d1.q(sb2, this.f12420b, ')');
    }
}
