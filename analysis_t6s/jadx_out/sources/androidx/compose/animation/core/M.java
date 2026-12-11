package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M implements InterfaceC0390s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8157a;

    public M(int i3) {
        this.f8157a = i3;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof M) && ((M) obj).f8157a == this.f8157a;
    }

    public final int hashCode() {
        return this.f8157a;
    }

    @Override // androidx.compose.animation.core.InterfaceC0379g
    public final e0 a(Z z10) {
        return new A3.e(this.f8157a, 7);
    }
}
