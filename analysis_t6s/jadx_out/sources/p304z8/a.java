package p304z8;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39602b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39603d;

    public a(int i3, int i10, int i11, int i12) {
        this.f39601a = i3;
        this.f39602b = i10;
        this.c = i11;
        this.f39603d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f39601a == aVar.f39601a && this.f39602b == aVar.f39602b && this.c == aVar.c && this.f39603d == aVar.f39603d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f39603d) + G2.a.a(this.c, G2.a.a(this.f39602b, Integer.hashCode(this.f39601a) * 31));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcSportRealTimeData(sportTimeId=");
        sb2.append(this.f39601a);
        sb2.append(", step=");
        sb2.append(this.f39602b);
        sb2.append(", heartRate=");
        sb2.append(this.c);
        sb2.append(", calorie=");
        return c.m(sb2, this.f39603d, ')');
    }
}
