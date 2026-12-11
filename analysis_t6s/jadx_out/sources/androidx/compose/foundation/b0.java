package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.ui.graphics.C0737u;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.layout.W f8398b;

    public b0() {
        long jC = androidx.compose.ui.graphics.C.c(4284900966L);
        androidx.compose.foundation.layout.W wB = AbstractC0451b.b(CropImageView.DEFAULT_ASPECT_RATIO, 3);
        this.f8397a = jC;
        this.f8398b = wB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        b0 b0Var = (b0) obj;
        return C0737u.c(this.f8397a, b0Var.f8397a) && kotlin.jvm.internal.h.b(this.f8398b, b0Var.f8398b);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return this.f8398b.hashCode() + (Long.hashCode(this.f8397a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        d1.B(sb2, ", drawPadding=", this.f8397a);
        sb2.append(this.f8398b);
        sb2.append(')');
        return sb2.toString();
    }
}
