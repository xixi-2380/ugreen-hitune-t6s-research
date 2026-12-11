package F;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1550b = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
    public static final long c = p000a.a.b(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f1551d = p000a.a.b(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1552e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1553a;

    public static long a(int i3, long j) {
        int i10 = i3 & 1;
        float fE = CropImageView.DEFAULT_ASPECT_RATIO;
        float fD = i10 != 0 ? d(j) : 0.0f;
        if ((i3 & 2) != 0) {
            fE = e(j);
        }
        return p000a.a.b(fD, fE);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static final float c(long j) {
        return (float) Math.sqrt((e(j) * e(j)) + (d(j) * d(j)));
    }

    public static final float d(long j) {
        if (j != f1551d) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Offset is unspecified");
    }

    public static final float e(long j) {
        if (j != f1551d) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Offset is unspecified");
    }

    public static final long f(long j, long j2) {
        return p000a.a.b(d(j) - d(j2), e(j) - e(j2));
    }

    public static final long g(long j, long j2) {
        return p000a.a.b(d(j2) + d(j), e(j2) + e(j));
    }

    public static final long h(float f10, long j) {
        return p000a.a.b(d(j) * f10, e(j) * f10);
    }

    public static String i(long j) {
        if (!p000a.a.Y(j)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + R5.a.X(d(j)) + ", " + R5.a.X(e(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f1553a == ((c) obj).f1553a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1553a);
    }

    public final String toString() {
        return i(this.f1553a);
    }
}
