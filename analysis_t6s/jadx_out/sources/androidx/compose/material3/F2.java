package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9868a;

    public final boolean equals(Object obj) {
        if (obj instanceof F2) {
            return this.f9868a == ((F2) obj).f9868a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9868a);
    }

    public final String toString() {
        return androidx.appcompat.widget.d1.o("Selection(value=", this.f9868a, ')');
    }
}
