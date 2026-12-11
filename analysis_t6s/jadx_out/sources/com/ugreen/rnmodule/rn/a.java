package com.ugreen.rnmodule.rn;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29628b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f29627a, aVar.f29627a) && kotlin.jvm.internal.h.b(this.f29628b, aVar.f29628b);
    }

    public final int hashCode() {
        int iHashCode = this.f29627a.hashCode() * 31;
        String str = this.f29628b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.media3.common.d.h("componentName: ", this.f29627a, ", bundleFilePath: ", this.f29628b);
    }
}
