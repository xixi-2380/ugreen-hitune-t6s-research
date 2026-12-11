package androidx.compose.ui.text.font;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12264a;

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f12264a == ((q) obj).f12264a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12264a);
    }

    public final String toString() {
        int i3 = this.f12264a;
        if (i3 == 0) {
            return "None";
        }
        if (i3 == 1) {
            return "All";
        }
        if (i3 == 2) {
            return "Weight";
        }
        return i3 == 3 ? "Style" : "Invalid";
    }
}
