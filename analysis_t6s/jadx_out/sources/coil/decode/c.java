package coil.decode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExifOrientationPolicy f14209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.sync.g f14210b;

    public c(int i3, ExifOrientationPolicy exifOrientationPolicy) {
        this.f14209a = exifOrientationPolicy;
        int i10 = kotlinx.coroutines.sync.h.f35404a;
        this.f14210b = new kotlinx.coroutines.sync.g(i3);
    }

    @Override // coil.decode.h
    public final i a(coil.fetch.l lVar, coil.request.m mVar, coil.i iVar) {
        return new d(lVar.f14308a, mVar, this.f14210b, this.f14209a);
    }

    public final boolean equals(Object obj) {
        return obj instanceof c;
    }

    public final int hashCode() {
        return c.class.hashCode();
    }
}
