package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.d f11126e;

    public K(F.d dVar) {
        this.f11126e = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof K) {
            return kotlin.jvm.internal.h.b(this.f11126e, ((K) obj).f11126e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11126e.hashCode();
    }
}
