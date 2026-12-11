package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f8147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0391t f8148b;

    public F(Float f10, InterfaceC0391t interfaceC0391t) {
        this.f8147a = f10;
        this.f8148b = interfaceC0391t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return f10.f8147a.equals(this.f8147a) && kotlin.jvm.internal.h.b(f10.f8148b, this.f8148b);
    }

    public final int hashCode() {
        return this.f8148b.hashCode() + (this.f8147a.hashCode() * 31);
    }
}
