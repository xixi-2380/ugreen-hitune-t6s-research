package coil.fetch;

import coil.decode.DataSource;
import coil.decode.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f14308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14309b;
    public final DataSource c;

    public l(v vVar, String str, DataSource dataSource) {
        this.f14308a = vVar;
        this.f14309b = str;
        this.c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.h.b(this.f14308a, lVar.f14308a) && kotlin.jvm.internal.h.b(this.f14309b, lVar.f14309b) && this.c == lVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.f14308a.hashCode() * 31;
        String str = this.f14309b;
        return this.c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
