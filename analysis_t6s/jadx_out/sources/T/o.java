package T;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4801b = J.c.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4802a;

    public /* synthetic */ o(long j) {
        this.f4802a = j;
    }

    public static long a(long j, int i3, float f10, float f11) {
        if ((i3 & 1) != 0) {
            f10 = b(j);
        }
        if ((i3 & 2) != 0) {
            f11 = c(j);
        }
        return J.c.a(f10, f11);
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long d(long j, long j2) {
        return J.c.a(b(j) - b(j2), c(j) - c(j2));
    }

    public static final long e(long j, long j2) {
        return J.c.a(b(j2) + b(j), c(j2) + c(j));
    }

    public static String f(long j) {
        return "(" + b(j) + ", " + c(j) + ") px/sec";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f4802a == ((o) obj).f4802a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4802a);
    }

    public final String toString() {
        return f(this.f4802a);
    }
}
