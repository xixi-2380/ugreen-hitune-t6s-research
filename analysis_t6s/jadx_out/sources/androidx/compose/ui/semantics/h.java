package androidx.compose.ui.semantics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12103a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f12103a == ((h) obj).f12103a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12103a);
    }

    public final String toString() {
        int i3 = this.f12103a;
        if (i3 == 0) {
            return "Button";
        }
        if (i3 == 1) {
            return "Checkbox";
        }
        if (i3 == 2) {
            return "Switch";
        }
        if (i3 == 3) {
            return "RadioButton";
        }
        if (i3 == 4) {
            return "Tab";
        }
        if (i3 == 5) {
            return "Image";
        }
        return i3 == 6 ? "DropdownList" : "Unknown";
    }
}
