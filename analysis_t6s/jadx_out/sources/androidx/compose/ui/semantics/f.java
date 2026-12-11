package androidx.compose.ui.semantics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12099a;

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f12099a == ((f) obj).f12099a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12099a);
    }

    public final String toString() {
        int i3 = this.f12099a;
        if (i3 == 0) {
            return "Polite";
        }
        return i3 == 1 ? "Assertive" : "Unknown";
    }
}
