package p164mb;

import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f35943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35944b;

    public a(Exception exc, boolean z10) {
        this.f35943a = exc;
        this.f35944b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f35943a, aVar.f35943a) && this.f35944b == aVar.f35944b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.f35943a.hashCode() * 31;
        boolean z10 = this.f35944b;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode + r3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Failure(cause=");
        sb2.append(this.f35943a);
        sb2.append(", isSuspended=");
        return d1.u(sb2, this.f35944b, ')');
    }
}
