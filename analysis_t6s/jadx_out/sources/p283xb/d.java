package p283xb;

import android.graphics.Paint;
import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f38472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f38473b;
    public final Paint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f38474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f38475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f38476f;

    public d(Paint paint, Paint paint2, Paint paint3, Paint paint4, float f10, float f11) {
        this.f38472a = paint;
        this.f38473b = paint2;
        this.c = paint3;
        this.f38474d = paint4;
        this.f38475e = f10;
        this.f38476f = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return h.b(this.f38472a, dVar.f38472a) && h.b(this.f38473b, dVar.f38473b) && h.b(this.c, dVar.c) && h.b(this.f38474d, dVar.f38474d) && Float.compare(this.f38475e, dVar.f38475e) == 0 && Float.compare(this.f38476f, dVar.f38476f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f38476f) + d1.b((this.f38474d.hashCode() + ((this.c.hashCode() + ((this.f38473b.hashCode() + (this.f38472a.hashCode() * 31)) * 31)) * 31)) * 31, this.f38475e, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Style(gridPaint=");
        sb2.append(this.f38472a);
        sb2.append(", highlightedGridPaint=");
        sb2.append(this.f38473b);
        sb2.append(", tickLabelPaint=");
        sb2.append(this.c);
        sb2.append(", highlightedTickLabelPaint=");
        sb2.append(this.f38474d);
        sb2.append(", labelSpacingPx=");
        sb2.append(this.f38475e);
        sb2.append(", gridSpacingPx=");
        return d1.q(sb2, this.f38476f, ')');
    }
}
