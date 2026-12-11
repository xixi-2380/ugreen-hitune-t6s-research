package androidx.compose.material3;

import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S3 implements L1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.f f10009a;

    public S3(androidx.compose.ui.f fVar) {
        this.f10009a = fVar;
    }

    @Override // androidx.compose.material3.L1
    public final int a(T.j jVar, long j, int i3, LayoutDirection layoutDirection) {
        int i10 = (int) (j >> 32);
        if (i3 < i10) {
            return p000a.a.p(this.f10009a.a(i3, i10, layoutDirection), 0, i10 - i3);
        }
        float f10 = (i10 - i3) / 2.0f;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (layoutDirection != layoutDirection2) {
            f11 = CropImageView.DEFAULT_ASPECT_RATIO * (-1);
        }
        return androidx.compose.foundation.text.o.b(1, f11, f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof S3) && this.f10009a.equals(((S3) obj).f10009a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.f10009a.f11060a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f10009a + ", margin=0)";
    }
}
