package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f10014b = R2.g(Float.NaN, Float.NaN);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10015a;

    public /* synthetic */ T2(long j) {
        this.f10015a = j;
    }

    public static final float a(long j) {
        if (j != f10014b) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("SliderRange is unspecified");
    }

    public static final float b(long j) {
        if (j != f10014b) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("SliderRange is unspecified");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof T2) {
            return this.f10015a == ((T2) obj).f10015a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f10015a);
    }

    public final String toString() {
        float f10 = R2.f10000b;
        long j = f10014b;
        long j2 = this.f10015a;
        if (j2 == j) {
            return "FloatRange.Unspecified";
        }
        return b(j2) + ".." + a(j2);
    }
}
