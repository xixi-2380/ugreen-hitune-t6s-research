package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11112a;

    public final boolean equals(Object obj) {
        if (obj instanceof G) {
            return this.f11112a == ((G) obj).f11112a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11112a);
    }

    public final String toString() {
        int i3 = this.f11112a;
        if (i3 == 0) {
            return "Argb8888";
        }
        if (i3 == 1) {
            return "Alpha8";
        }
        if (i3 == 2) {
            return "Rgb565";
        }
        if (i3 == 3) {
            return "F16";
        }
        return i3 == 4 ? "Gpu" : "Unknown";
    }
}
