package coil.p039size;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p000a.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14444e;

    public a(int i3) {
        this.f14444e = i3;
        if (i3 <= 0) {
            throw new IllegalArgumentException("px must be > 0.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f14444e == ((a) obj).f14444e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f14444e;
    }

    public final String toString() {
        return String.valueOf(this.f14444e);
    }
}
