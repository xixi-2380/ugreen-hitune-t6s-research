package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f10650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10651b;

    public N(Integer num, Object obj) {
        this.f10650a = num;
        this.f10651b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n6 = (N) obj;
        return this.f10650a.equals(n6.f10650a) && kotlin.jvm.internal.h.b(this.f10651b, n6.f10651b);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.f10650a.hashCode() * 31;
        Object obj = this.f10651b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JoinedKey(left=");
        sb2.append(this.f10650a);
        sb2.append(", right=");
        return androidx.compose.foundation.text.o.r(sb2, this.f10651b, ')');
    }
}
