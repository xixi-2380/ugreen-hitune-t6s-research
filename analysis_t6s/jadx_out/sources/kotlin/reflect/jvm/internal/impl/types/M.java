package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.Q f34838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p273wc.a f34839b;

    public M(kotlin.reflect.jvm.internal.impl.descriptors.Q typeParameter, p273wc.a typeAttr) {
        kotlin.jvm.internal.h.g(typeParameter, "typeParameter");
        kotlin.jvm.internal.h.g(typeAttr, "typeAttr");
        this.f34838a = typeParameter;
        this.f34839b = typeAttr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof M)) {
            return false;
        }
        M m2 = (M) obj;
        return kotlin.jvm.internal.h.b(m2.f34838a, this.f34838a) && kotlin.jvm.internal.h.b(m2.f34839b, this.f34839b);
    }

    public final int hashCode() {
        int iHashCode = this.f34838a.hashCode();
        return this.f34839b.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.f34838a + ", typeAttr=" + this.f34839b + ')';
    }
}
