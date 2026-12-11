package C8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f687b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f690f;

    public a(int i3, int i10, int i11, int i12, int i13, int i14) {
        this.f686a = i3;
        this.f687b = i10;
        this.c = i11;
        this.f688d = i12;
        this.f689e = i13;
        this.f690f = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f686a == aVar.f686a && this.f687b == aVar.f687b && this.c == aVar.c && this.f688d == aVar.f688d && this.f689e == aVar.f689e && this.f690f == aVar.f690f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f690f) + G2.a.a(this.f689e, G2.a.a(this.f688d, G2.a.a(this.c, G2.a.a(this.f687b, Integer.hashCode(this.f686a) * 31))));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcDialComponent(styleCurrent=");
        sb2.append(this.f686a);
        sb2.append(", styleCount=");
        sb2.append(this.f687b);
        sb2.append(", positionX=");
        sb2.append(this.c);
        sb2.append(", positionY=");
        sb2.append(this.f688d);
        sb2.append(", width=");
        sb2.append(this.f689e);
        sb2.append(", height=");
        return D0.c.m(sb2, this.f690f, ')');
    }
}
