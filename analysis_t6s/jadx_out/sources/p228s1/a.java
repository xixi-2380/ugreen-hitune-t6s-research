package p228s1;

import B5.b;
import coil.decode.DataSource;
import coil.request.k;
import coil.request.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37572b;

    public a(int i3) {
        this.f37572b = i3;
        if (i3 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // p228s1.d
    public final e a(p205q1.a aVar, k kVar) {
        if (!(kVar instanceof p)) {
            return new c(aVar, kVar);
        }
        if (((p) kVar).c == DataSource.MEMORY_CACHE) {
            return new c(aVar, kVar);
        }
        b bVar = new b();
        bVar.f320b = aVar;
        bVar.c = kVar;
        int i3 = this.f37572b;
        bVar.f319a = i3;
        if (i3 > 0) {
            return bVar;
        }
        throw new IllegalArgumentException("durationMillis must be > 0.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f37572b == ((a) obj).f37572b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f37572b * 31);
    }
}
