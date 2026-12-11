package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S0 implements T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10667a;

    public S0(Object obj) {
        this.f10667a = obj;
    }

    @Override // androidx.compose.runtime.T0
    public final Object a(InterfaceC0688l0 interfaceC0688l0) {
        return this.f10667a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof S0) && kotlin.jvm.internal.h.b(this.f10667a, ((S0) obj).f10667a);
    }

    public final int hashCode() {
        Object obj = this.f10667a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.r(new StringBuilder("StaticValueHolder(value="), this.f10667a, ')');
    }
}
