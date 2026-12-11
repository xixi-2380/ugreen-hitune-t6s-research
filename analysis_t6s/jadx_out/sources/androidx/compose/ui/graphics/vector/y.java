package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.Y;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f11355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y f11356b;

    public y(List list, Y y6) {
        this.f11355a = list;
        this.f11356b = y6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        return this.f11356b.equals(yVar.f11356b) && kotlin.jvm.internal.h.b(this.f11355a, yVar.f11355a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + d1.b(d1.b(d1.b(d1.b(androidx.compose.foundation.text.o.c(2, androidx.compose.foundation.text.o.c(0, d1.b(d1.b(d1.b((this.f11356b.hashCode() + (this.f11355a.hashCode() * 31)) * 31, 1.0f, 961), 1.0f, 31), 1.0f, 31), 31), 31), 1.0f, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31), 1.0f, 31), CropImageView.DEFAULT_ASPECT_RATIO, 31);
    }
}
