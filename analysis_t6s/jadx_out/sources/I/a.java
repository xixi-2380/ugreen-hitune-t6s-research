package I;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2557a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f2557a == ((a) obj).f2557a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2557a);
    }

    public final String toString() {
        int i3 = this.f2557a;
        if (i3 == 1) {
            return "Touch";
        }
        return i3 == 2 ? "Keyboard" : "Error";
    }
}
