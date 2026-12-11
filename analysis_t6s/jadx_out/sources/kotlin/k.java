package kotlin;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33899a;

    public /* synthetic */ k(long j) {
        this.f33899a = j;
    }

    public static String a(long j) {
        if (j >= 0) {
            F0.a.l(10);
            String string = Long.toString(j, 10);
            kotlin.jvm.internal.h.f(string, "toString(...)");
            return string;
        }
        long j2 = 10;
        long j3 = ((j >>> 1) / j2) << 1;
        long j9 = j - (j3 * j2);
        if (j9 >= j2) {
            j9 -= j2;
            j3++;
        }
        F0.a.l(10);
        String string2 = Long.toString(j3, 10);
        kotlin.jvm.internal.h.f(string2, "toString(...)");
        F0.a.l(10);
        String string3 = Long.toString(j9, 10);
        kotlin.jvm.internal.h.f(string3, "toString(...)");
        return string2.concat(string3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((k) obj).f33899a;
        long j2 = this.f33899a ^ Long.MIN_VALUE;
        long j3 = j ^ Long.MIN_VALUE;
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f33899a == ((k) obj).f33899a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33899a);
    }

    public final String toString() {
        return a(this.f33899a);
    }
}
