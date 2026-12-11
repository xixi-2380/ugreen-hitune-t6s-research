package androidx.compose.ui.graphics.vector;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11327b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11330f;

    public j(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f11326a = f10;
        this.f11327b = f11;
        this.c = f12;
        this.f11328d = f13;
        this.f11329e = f14;
        this.f11330f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f11326a, jVar.f11326a) == 0 && Float.compare(this.f11327b, jVar.f11327b) == 0 && Float.compare(this.c, jVar.c) == 0 && Float.compare(this.f11328d, jVar.f11328d) == 0 && Float.compare(this.f11329e, jVar.f11329e) == 0 && Float.compare(this.f11330f, jVar.f11330f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11330f) + d1.b(d1.b(d1.b(d1.b(Float.hashCode(this.f11326a) * 31, this.f11327b, 31), this.c, 31), this.f11328d, 31), this.f11329e, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeCurveTo(dx1=");
        sb2.append(this.f11326a);
        sb2.append(", dy1=");
        sb2.append(this.f11327b);
        sb2.append(", dx2=");
        sb2.append(this.c);
        sb2.append(", dy2=");
        sb2.append(this.f11328d);
        sb2.append(", dx3=");
        sb2.append(this.f11329e);
        sb2.append(", dy3=");
        return d1.q(sb2, this.f11330f, ')');
    }
}
