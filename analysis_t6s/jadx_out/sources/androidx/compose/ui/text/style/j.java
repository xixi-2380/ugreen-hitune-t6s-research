package androidx.compose.ui.text.style;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12417a;

    public static String a(int i3) {
        if (i3 == 1) {
            return "Ltr";
        }
        if (i3 == 2) {
            return "Rtl";
        }
        if (i3 == 3) {
            return "Content";
        }
        if (i3 == 4) {
            return "ContentOrLtr";
        }
        if (i3 == 5) {
            return "ContentOrRtl";
        }
        return i3 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f12417a == ((j) obj).f12417a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12417a);
    }

    public final String toString() {
        return a(this.f12417a);
    }
}
