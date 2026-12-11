package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2028m extends AbstractC2029n implements InterfaceC2026k, Pc.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f34887b;
    public final boolean c;

    public C2028m(A a2, boolean z10) {
        this.f34887b = a2;
        this.c = z10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        return z10 ? this.f34887b.y(z10) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return new C2028m(this.f34887b.B(newAttributes), this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final A J() {
        return this.f34887b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final AbstractC2029n X(A a2) {
        return new C2028m(a2, this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC2026k
    public final W j(AbstractC2037w replacement) {
        kotlin.jvm.internal.h.g(replacement, "replacement");
        return AbstractC2018c.m(replacement.w(), this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC2026k
    public final boolean k() {
        A a2 = this.f34887b;
        a2.s();
        return a2.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    public final String toString() {
        return this.f34887b + " & Any";
    }
}
