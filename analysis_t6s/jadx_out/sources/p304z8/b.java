package p304z8;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39605b;

    public b(int i3, int i10) {
        this.f39604a = i3;
        this.f39605b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f39604a == bVar.f39604a && this.f39605b == bVar.f39605b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f39605b) + (Integer.hashCode(this.f39604a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcSportRealTimeStatus(sportTimeId=");
        sb2.append(this.f39604a);
        sb2.append(", sportStatus=");
        return c.m(sb2, this.f39605b, ')');
    }
}
