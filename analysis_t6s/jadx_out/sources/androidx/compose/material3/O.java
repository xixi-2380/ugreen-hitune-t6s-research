package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9951b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9954f;

    public O(int i3, int i10, int i11, int i12, long j) {
        this.f9950a = i3;
        this.f9951b = i10;
        this.c = i11;
        this.f9952d = i12;
        this.f9953e = j;
        this.f9954f = ((((long) i11) * 86400000) + j) - 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        return this.f9950a == o3.f9950a && this.f9951b == o3.f9951b && this.c == o3.c && this.f9952d == o3.f9952d && this.f9953e == o3.f9953e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9953e) + androidx.compose.foundation.text.o.c(this.f9952d, androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f9951b, Integer.hashCode(this.f9950a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CalendarMonth(year=");
        sb2.append(this.f9950a);
        sb2.append(", month=");
        sb2.append(this.f9951b);
        sb2.append(", numberOfDays=");
        sb2.append(this.c);
        sb2.append(", daysFromStartOfWeekToFirstOfMonth=");
        sb2.append(this.f9952d);
        sb2.append(", startUtcTimeMillis=");
        return androidx.appcompat.widget.d1.s(sb2, this.f9953e, ')');
    }
}
