package F;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1565b = com.bumptech.glide.d.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
    public static final long c = com.bumptech.glide.d.a(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f1566d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1567a;

    public /* synthetic */ f(long j) {
        this.f1567a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final float b(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static final float c(long j) {
        return Math.min(Math.abs(d(j)), Math.abs(b(j)));
    }

    public static final float d(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static final boolean e(long j) {
        return d(j) <= CropImageView.DEFAULT_ASPECT_RATIO || b(j) <= CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public static String f(long j) {
        if (j == c) {
            return "Size.Unspecified";
        }
        return "Size(" + R5.a.X(d(j)) + ", " + R5.a.X(b(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f1567a == ((f) obj).f1567a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1567a);
    }

    public final String toString() {
        return f(this.f1567a);
    }
}
