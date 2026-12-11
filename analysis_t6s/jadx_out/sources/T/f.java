package T;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4784b;
    public static final long c = p195p6.a.b(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f4785d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4786a;

    static {
        float f10 = 0;
        f4784b = p195p6.a.b(f10, f10);
    }

    public /* synthetic */ f(long j) {
        this.f4786a = j;
    }

    public static final float a(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("DpOffset is unspecified");
    }

    public static final float b(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("DpOffset is unspecified");
    }

    public static String c(long j) {
        if (j == c) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) e.b(a(j))) + ", " + ((Object) e.b(b(j))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f4786a == ((f) obj).f4786a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4786a);
    }

    public final String toString() {
        return c(this.f4786a);
    }
}
