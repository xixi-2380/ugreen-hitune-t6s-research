package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0662b0 f10636a;

    public I(InterfaceC0662b0 interfaceC0662b0) {
        this.f10636a = interfaceC0662b0;
    }

    @Override // androidx.compose.runtime.T0
    public final Object a(InterfaceC0688l0 interfaceC0688l0) {
        return this.f10636a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I) && kotlin.jvm.internal.h.b(this.f10636a, ((I) obj).f10636a);
    }

    public final int hashCode() {
        return this.f10636a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f10636a + ')';
    }
}
