package F;

import Q3.l;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1559b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f1563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1564h;

    static {
        long j = a.f1544a;
        l.a(a.b(j), a.c(j));
    }

    public e(float f10, float f11, float f12, float f13, long j, long j2, long j3, long j9) {
        this.f1558a = f10;
        this.f1559b = f11;
        this.c = f12;
        this.f1560d = f13;
        this.f1561e = j;
        this.f1562f = j2;
        this.f1563g = j3;
        this.f1564h = j9;
    }

    public final float a() {
        return this.f1560d - this.f1559b;
    }

    public final float b() {
        return this.c - this.f1558a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f1558a, eVar.f1558a) == 0 && Float.compare(this.f1559b, eVar.f1559b) == 0 && Float.compare(this.c, eVar.c) == 0 && Float.compare(this.f1560d, eVar.f1560d) == 0 && a.a(this.f1561e, eVar.f1561e) && a.a(this.f1562f, eVar.f1562f) && a.a(this.f1563g, eVar.f1563g) && a.a(this.f1564h, eVar.f1564h);
    }

    public final int hashCode() {
        int iB = d1.b(d1.b(d1.b(Float.hashCode(this.f1558a) * 31, this.f1559b, 31), this.c, 31), this.f1560d, 31);
        int i3 = a.f1545b;
        return Long.hashCode(this.f1564h) + d1.d(d1.d(d1.d(iB, 31, this.f1561e), 31, this.f1562f), 31, this.f1563g);
    }

    public final String toString() {
        String str = R5.a.X(this.f1558a) + ", " + R5.a.X(this.f1559b) + ", " + R5.a.X(this.c) + ", " + R5.a.X(this.f1560d);
        long j = this.f1561e;
        long j2 = this.f1562f;
        boolean zA = a.a(j, j2);
        long j3 = this.f1563g;
        long j9 = this.f1564h;
        if (!zA || !a.a(j2, j3) || !a.a(j3, j9)) {
            StringBuilder sbS = D0.c.s("RoundRect(rect=", str, ", topLeft=");
            sbS.append((Object) a.d(j));
            sbS.append(", topRight=");
            sbS.append((Object) a.d(j2));
            sbS.append(", bottomRight=");
            sbS.append((Object) a.d(j3));
            sbS.append(", bottomLeft=");
            sbS.append((Object) a.d(j9));
            sbS.append(')');
            return sbS.toString();
        }
        if (a.b(j) == a.c(j)) {
            StringBuilder sbS2 = D0.c.s("RoundRect(rect=", str, ", radius=");
            sbS2.append(R5.a.X(a.b(j)));
            sbS2.append(')');
            return sbS2.toString();
        }
        StringBuilder sbS3 = D0.c.s("RoundRect(rect=", str, ", x=");
        sbS3.append(R5.a.X(a.b(j)));
        sbS3.append(", y=");
        sbS3.append(R5.a.X(a.c(j)));
        sbS3.append(')');
        return sbS3.toString();
    }
}
