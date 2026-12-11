package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11410a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        return "PointerId(value=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f11410a == ((n) obj).f11410a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11410a);
    }

    public final String toString() {
        return b(this.f11410a);
    }
}
