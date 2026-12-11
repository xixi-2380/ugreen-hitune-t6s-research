package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E extends N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f34822a;

    public E(p152lc.i kotlinBuiltIns) {
        kotlin.jvm.internal.h.g(kotlinBuiltIns, "kotlinBuiltIns");
        A aN = kotlinBuiltIns.n();
        kotlin.jvm.internal.h.f(aN, "getNullableAnyType(...)");
        this.f34822a = aN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final Variance a() {
        return Variance.OUT_VARIANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final AbstractC2037w b() {
        return this.f34822a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final boolean c() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final N d(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
