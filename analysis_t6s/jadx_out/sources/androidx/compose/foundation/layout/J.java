package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8620b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8621d;

    public J(int i3, int i10, int i11, int i12) {
        this.f8619a = i3;
        this.f8620b = i10;
        this.c = i11;
        this.f8621d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j = (J) obj;
        return this.f8619a == j.f8619a && this.f8620b == j.f8620b && this.c == j.c && this.f8621d == j.f8621d;
    }

    public final int hashCode() {
        return (((((this.f8619a * 31) + this.f8620b) * 31) + this.c) * 31) + this.f8621d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f8619a);
        sb2.append(", top=");
        sb2.append(this.f8620b);
        sb2.append(", right=");
        sb2.append(this.c);
        sb2.append(", bottom=");
        return D0.c.m(sb2, this.f8621d, ')');
    }
}
