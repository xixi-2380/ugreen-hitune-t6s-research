package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9978a;

    public final boolean equals(Object obj) {
        if (obj instanceof P0) {
            return this.f9978a == ((P0) obj).f9978a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9978a);
    }

    public final String toString() {
        int i3 = this.f9978a;
        if (i3 == 0) {
            return "Picker";
        }
        return i3 == 1 ? "Input" : "Unknown";
    }
}
