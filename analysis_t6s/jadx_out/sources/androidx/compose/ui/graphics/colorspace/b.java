package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f11166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f11167b;
    public static final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f11168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f11169e = 0;

    static {
        long j = 3;
        long j2 = j << 32;
        f11166a = (((long) 0) & 4294967295L) | j2;
        f11167b = (((long) 1) & 4294967295L) | j2;
        c = j2 | (((long) 2) & 4294967295L);
        f11168d = (j & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        if (a(j, f11166a)) {
            return "Rgb";
        }
        if (a(j, f11167b)) {
            return "Xyz";
        }
        if (a(j, c)) {
            return "Lab";
        }
        return a(j, f11168d) ? "Cmyk" : "Unknown";
    }
}
