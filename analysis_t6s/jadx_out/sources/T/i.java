package T;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4791b = ve.a.k(0, 0);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4792a;

    public /* synthetic */ i(long j) {
        this.f4792a = j;
    }

    public static long a(int i3, int i10, int i11, long j) {
        if ((i11 & 1) != 0) {
            i3 = (int) (j >> 32);
        }
        if ((i11 & 2) != 0) {
            i10 = (int) (4294967295L & j);
        }
        return ve.a.k(i3, i10);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static String c(long j) {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append((int) (j >> 32));
        sb2.append(", ");
        return D0.c.m(sb2, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f4792a == ((i) obj).f4792a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4792a);
    }

    public final String toString() {
        return c(this.f4792a);
    }
}
