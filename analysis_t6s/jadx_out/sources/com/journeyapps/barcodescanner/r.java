package com.journeyapps.barcodescanner;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23671b;

    public r(int i3, int i10) {
        this.f23670a = i3;
        this.f23671b = i10;
    }

    public final r a(r rVar) {
        int i3 = rVar.f23671b;
        int i10 = this.f23670a;
        int i11 = i10 * i3;
        int i12 = rVar.f23670a;
        int i13 = this.f23671b;
        return i11 <= i12 * i13 ? new r(i12, (i13 * i12) / i10) : new r((i10 * i3) / i13, i3);
    }

    public final r b(r rVar) {
        int i3 = rVar.f23671b;
        int i10 = this.f23670a;
        int i11 = i10 * i3;
        int i12 = rVar.f23670a;
        int i13 = this.f23671b;
        return i11 >= i12 * i13 ? new r(i12, (i13 * i12) / i10) : new r((i10 * i3) / i13, i3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        r rVar = (r) obj;
        int i3 = this.f23671b * this.f23670a;
        int i10 = rVar.f23671b * rVar.f23670a;
        if (i10 < i3) {
            return 1;
        }
        return i10 > i3 ? -1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f23670a == rVar.f23670a && this.f23671b == rVar.f23671b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f23670a * 31) + this.f23671b;
    }

    public final String toString() {
        return this.f23670a + "x" + this.f23671b;
    }
}
