package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8697a = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8698b = true;
    public C0472x c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Float.compare(this.f8697a, c0Var.f8697a) == 0 && this.f8698b == c0Var.f8698b && kotlin.jvm.internal.h.b(this.c, c0Var.c);
    }

    public final int hashCode() {
        int iE = d1.e(Float.hashCode(this.f8697a) * 31, 31, this.f8698b);
        C0472x c0472x = this.c;
        return iE + (c0472x == null ? 0 : c0472x.f8790g.hashCode());
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f8697a + ", fill=" + this.f8698b + ", crossAxisAlignment=" + this.c + ')';
    }
}
