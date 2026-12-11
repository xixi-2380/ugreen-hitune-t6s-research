package T;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n[] f4798b = {new n(0), new n(4294967296L), new n(8589934592L)};
    public static final long c = G2.a.F(Float.NaN, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4799a;

    public /* synthetic */ m(long j) {
        this.f4799a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return f4798b[(int) ((j & 1095216660480L) >>> 32)].f4800a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        long jB = b(j);
        if (n.a(jB, 0L)) {
            return "Unspecified";
        }
        if (n.a(jB, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!n.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f4799a == ((m) obj).f4799a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4799a);
    }

    public final String toString() {
        return d(this.f4799a);
    }
}
