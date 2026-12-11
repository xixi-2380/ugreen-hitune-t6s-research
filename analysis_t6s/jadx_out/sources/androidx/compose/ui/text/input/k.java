package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12319a;

    public static String a(int i3) {
        if (i3 == 0) {
            return "None";
        }
        if (i3 == 1) {
            return "Default";
        }
        if (i3 == 2) {
            return "Go";
        }
        if (i3 == 3) {
            return "Search";
        }
        if (i3 == 4) {
            return "Send";
        }
        if (i3 == 5) {
            return "Previous";
        }
        if (i3 == 6) {
            return "Next";
        }
        return i3 == 7 ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f12319a == ((k) obj).f12319a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12319a);
    }

    public final String toString() {
        return a(this.f12319a);
    }
}
