package Q2;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final c c = new c("UNKNOWN", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4188b;

    public c(String str, String str2) {
        this.f4187a = str;
        this.f4188b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return h.b(this.f4187a, cVar.f4187a) && h.b(this.f4188b, cVar.f4188b);
    }

    public final int hashCode() {
        int iHashCode = this.f4187a.hashCode() * 31;
        String str = this.f4188b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return this.f4187a;
    }
}
