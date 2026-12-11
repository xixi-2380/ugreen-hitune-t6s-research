package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8947b;

    public j(int i3, int i10) {
        this.f8946a = i3;
        this.f8947b = i10;
        if (i3 < 0) {
            throw new IllegalArgumentException("negative start index");
        }
        if (i10 < i3) {
            throw new IllegalArgumentException("end index greater than start");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f8946a == jVar.f8946a && this.f8947b == jVar.f8947b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8947b) + (Integer.hashCode(this.f8946a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Interval(start=");
        sb2.append(this.f8946a);
        sb2.append(", end=");
        return D0.c.m(sb2, this.f8947b, ')');
    }
}
