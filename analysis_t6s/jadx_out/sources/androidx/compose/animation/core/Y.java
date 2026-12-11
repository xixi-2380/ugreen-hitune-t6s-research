package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements InterfaceC0390s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8200b;
    public final InterfaceC0391t c;

    public Y(int i3, InterfaceC0391t interfaceC0391t, int i10) {
        this((i10 & 1) != 0 ? 300 : i3, 0, (i10 & 4) != 0 ? AbstractC0393v.f8273a : interfaceC0391t);
    }

    @Override // androidx.compose.animation.core.InterfaceC0379g
    public final c0 a(Z z10) {
        return new B4.r(this.f8199a, this.f8200b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Y) {
            Y y6 = (Y) obj;
            if (y6.f8199a == this.f8199a && y6.f8200b == this.f8200b && kotlin.jvm.internal.h.b(y6.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.f8199a * 31)) * 31) + this.f8200b;
    }

    @Override // androidx.compose.animation.core.InterfaceC0390s, androidx.compose.animation.core.InterfaceC0379g
    public final e0 a(Z z10) {
        return new B4.r(this.f8199a, this.f8200b, this.c);
    }

    public Y(int i3, int i10, InterfaceC0391t interfaceC0391t) {
        this.f8199a = i3;
        this.f8200b = i10;
        this.c = interfaceC0391t;
    }
}
