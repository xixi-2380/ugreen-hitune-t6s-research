package Rc;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4593b;

    public a(Object obj, Object obj2) {
        this.f4592a = obj;
        this.f4593b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f4592a, aVar.f4592a) && h.b(this.f4593b, aVar.f4593b);
    }

    public final int hashCode() {
        Object obj = this.f4592a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f4593b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ApproximationBounds(lower=");
        sb2.append(this.f4592a);
        sb2.append(", upper=");
        return o.r(sb2, this.f4593b, ')');
    }
}
