package p283xb;

import android.graphics.Paint;
import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f38467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f38468b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f38469d;

    public b(Paint paint, Paint paint2, float f10, float f11) {
        this.f38467a = paint;
        this.f38468b = paint2;
        this.c = f10;
        this.f38469d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f38467a, bVar.f38467a) && h.b(this.f38468b, bVar.f38468b) && Float.compare(this.c, bVar.c) == 0 && Float.compare(this.f38469d, bVar.f38469d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f38469d) + d1.b((this.f38468b.hashCode() + (this.f38467a.hashCode() * 31)) * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EarPlotStyle(linePaint=");
        sb2.append(this.f38467a);
        sb2.append(", labelPaint=");
        sb2.append(this.f38468b);
        sb2.append(", pointRadiusPx=");
        sb2.append(this.c);
        sb2.append(", labelPointRadiusPx=");
        return d1.q(sb2, this.f38469d, ')');
    }
}
