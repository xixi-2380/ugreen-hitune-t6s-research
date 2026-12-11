package androidx.compose.foundation.text2.input.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9588b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9589d;

    public d(int i3, int i10, int i11, int i12) {
        this.f9587a = i3;
        this.f9588b = i10;
        this.c = i11;
        this.f9589d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9587a == dVar.f9587a && this.f9588b == dVar.f9588b && this.c == dVar.c && this.f9589d == dVar.f9589d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9589d) + androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f9588b, Integer.hashCode(this.f9587a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Change(preStart=");
        sb2.append(this.f9587a);
        sb2.append(", preEnd=");
        sb2.append(this.f9588b);
        sb2.append(", originalStart=");
        sb2.append(this.c);
        sb2.append(", originalEnd=");
        return D0.c.m(sb2, this.f9589d, ')');
    }
}
