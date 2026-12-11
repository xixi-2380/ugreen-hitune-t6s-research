package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f11162b = C.h(0.5f, 0.5f);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11163a;

    public static String a(long j) {
        return "TransformOrigin(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            return this.f11163a == ((c0) obj).f11163a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11163a);
    }

    public final String toString() {
        return a(this.f11163a);
    }
}
