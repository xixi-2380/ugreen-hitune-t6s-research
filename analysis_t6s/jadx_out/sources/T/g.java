package T;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4787b;
    public static final long c = p195p6.a.c(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f4788d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4789a;

    static {
        float f10 = 0;
        f4787b = p195p6.a.c(f10, f10);
    }

    public static final float a(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("DpSize is unspecified");
    }

    public static final float b(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("DpSize is unspecified");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f4789a == ((g) obj).f4789a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4789a);
    }

    public final String toString() {
        long j = c;
        long j2 = this.f4789a;
        if (j2 == j) {
            return "DpSize.Unspecified";
        }
        return ((Object) e.b(b(j2))) + " x " + ((Object) e.b(a(j2)));
    }
}
