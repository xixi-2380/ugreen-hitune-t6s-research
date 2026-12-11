package androidx.compose.ui.graphics;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V f11146d = new V();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11148b;
    public final float c;

    public V(long j, long j2, float f10) {
        this.f11147a = j;
        this.f11148b = j2;
        this.c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v3 = (V) obj;
        return C0737u.c(this.f11147a, v3.f11147a) && F.c.b(this.f11148b, v3.f11148b) && this.c == v3.c;
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        int iHashCode = Long.hashCode(this.f11147a) * 31;
        int i10 = F.c.f1552e;
        return Float.hashCode(this.c) + d1.d(iHashCode, 31, this.f11148b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        d1.B(sb2, ", offset=", this.f11147a);
        sb2.append((Object) F.c.i(this.f11148b));
        sb2.append(", blurRadius=");
        return d1.q(sb2, this.c, ')');
    }

    public V() {
        this(C.c(4278190080L), F.c.f1550b, CropImageView.DEFAULT_ASPECT_RATIO);
    }
}
