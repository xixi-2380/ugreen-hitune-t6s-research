package D8;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f922b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f923d;

    public b(int i3, int i10, int i11, int i12) {
        this.f921a = i3;
        this.f922b = i10;
        this.c = i11;
        this.f923d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f921a == bVar.f921a && this.f922b == bVar.f922b && this.c == bVar.c && this.f923d == bVar.f923d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f923d) + G2.a.a(this.c, G2.a.a(this.f922b, Integer.hashCode(this.f921a) * 31));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcYogaAudioInfo(audioId=");
        sb2.append(this.f921a);
        sb2.append(", year=");
        sb2.append(this.f922b);
        sb2.append(", month=");
        sb2.append(this.c);
        sb2.append(", day=");
        return c.m(sb2, this.f923d, ')');
    }
}
