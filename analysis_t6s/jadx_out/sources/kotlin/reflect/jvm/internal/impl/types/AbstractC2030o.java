package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2030o extends AbstractC2029n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f34888b;

    public AbstractC2030o(A a2) {
        this.f34888b = a2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        return z10 == t() ? this : this.f34888b.y(z10).B(r());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return newAttributes != r() ? new C(this, newAttributes) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final A J() {
        return this.f34888b;
    }
}
