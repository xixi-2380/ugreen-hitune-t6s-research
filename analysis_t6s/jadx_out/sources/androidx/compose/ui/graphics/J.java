package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0726i f11125e;

    public J(C0726i c0726i) {
        this.f11125e = c0726i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J) {
            return this.f11125e.equals(((J) obj).f11125e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11125e.hashCode();
    }
}
