package androidx.compose.ui.text.style;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12406a;

    public static String a(int i3) {
        if (i3 == 1) {
            return "Hyphens.None";
        }
        if (i3 == 2) {
            return "Hyphens.Auto";
        }
        return i3 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f12406a == ((d) obj).f12406a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12406a);
    }

    public final String toString() {
        return a(this.f12406a);
    }
}
