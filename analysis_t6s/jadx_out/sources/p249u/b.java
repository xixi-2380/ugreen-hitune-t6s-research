package p249u;

import T.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f37762a;

    public b(float f10) {
        this.f37762a = f10;
    }

    @Override // p249u.a
    public final float a(T.b bVar, long j) {
        return bVar.k0(this.f37762a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && e.a(this.f37762a, ((b) obj).f37762a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f37762a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f37762a + ".dp)";
    }
}
