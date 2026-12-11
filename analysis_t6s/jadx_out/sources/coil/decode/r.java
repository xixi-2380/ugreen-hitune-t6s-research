package coil.decode;

import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements h {
    @Override // coil.decode.h
    public final i a(coil.fetch.l lVar, coil.request.m mVar, coil.i iVar) {
        BufferedSource bufferedSourceL = lVar.f14308a.l();
        if (bufferedSourceL.rangeEquals(0L, q.f14233b) || bufferedSourceL.rangeEquals(0L, q.f14232a)) {
            return new s(lVar.f14308a, mVar);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        return obj instanceof r;
    }

    public final int hashCode() {
        return r.class.hashCode();
    }
}
