package kotlin.collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33827b;

    public A(int i3, Object obj) {
        this.f33826a = i3;
        this.f33827b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return this.f33826a == a2.f33826a && kotlin.jvm.internal.h.b(this.f33827b, a2.f33827b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f33826a) * 31;
        Object obj = this.f33827b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IndexedValue(index=");
        sb2.append(this.f33826a);
        sb2.append(", value=");
        return androidx.compose.foundation.text.o.r(sb2, this.f33827b, ')');
    }
}
