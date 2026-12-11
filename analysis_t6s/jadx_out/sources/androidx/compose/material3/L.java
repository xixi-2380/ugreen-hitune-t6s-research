package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9931b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9932d;

    public L(int i3, int i10, int i11, long j) {
        this.f9930a = i3;
        this.f9931b = i10;
        this.c = i11;
        this.f9932d = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f9932d;
        long j2 = ((L) obj).f9932d;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l3 = (L) obj;
        return this.f9930a == l3.f9930a && this.f9931b == l3.f9931b && this.c == l3.c && this.f9932d == l3.f9932d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9932d) + androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f9931b, Integer.hashCode(this.f9930a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CalendarDate(year=");
        sb2.append(this.f9930a);
        sb2.append(", month=");
        sb2.append(this.f9931b);
        sb2.append(", dayOfMonth=");
        sb2.append(this.c);
        sb2.append(", utcTimeMillis=");
        return androidx.appcompat.widget.d1.s(sb2, this.f9932d, ')');
    }
}
