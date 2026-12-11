package T;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4794b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4795d;

    public j(int i3, int i10, int i11, int i12) {
        this.f4793a = i3;
        this.f4794b = i10;
        this.c = i11;
        this.f4795d = i12;
    }

    public final int a() {
        return this.c - this.f4793a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f4793a == jVar.f4793a && this.f4794b == jVar.f4794b && this.c == jVar.c && this.f4795d == jVar.f4795d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4795d) + androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f4794b, Integer.hashCode(this.f4793a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f4793a);
        sb2.append(", ");
        sb2.append(this.f4794b);
        sb2.append(", ");
        sb2.append(this.c);
        sb2.append(", ");
        return D0.c.m(sb2, this.f4795d, ')');
    }
}
