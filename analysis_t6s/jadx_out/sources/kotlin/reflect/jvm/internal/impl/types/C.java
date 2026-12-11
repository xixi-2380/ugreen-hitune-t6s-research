package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C extends AbstractC2030o {
    public final H c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(A a2, H attributes) {
        super(a2);
        kotlin.jvm.internal.h.g(attributes, "attributes");
        this.c = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final AbstractC2029n X(A a2) {
        return new C(a2, this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final H r() {
        return this.c;
    }
}
