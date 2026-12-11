package kotlin;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f33821e = new b(2, 1, 20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33823b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33824d;

    public b(int i3, int i10, int i11) {
        this.f33822a = i3;
        this.f33823b = i10;
        this.c = i11;
        if (i3 >= 0 && i3 < 256 && i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256) {
            this.f33824d = (i3 << 16) + (i10 << 8) + i11;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i3 + '.' + i10 + '.' + i11).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b other = (b) obj;
        kotlin.jvm.internal.h.g(other, "other");
        return this.f33824d - other.f33824d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && this.f33824d == bVar.f33824d;
    }

    public final int hashCode() {
        return this.f33824d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33822a);
        sb2.append('.');
        sb2.append(this.f33823b);
        sb2.append('.');
        sb2.append(this.c);
        return sb2.toString();
    }
}
