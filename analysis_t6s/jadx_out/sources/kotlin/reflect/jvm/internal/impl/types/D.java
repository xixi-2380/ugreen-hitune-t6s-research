package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class D extends AbstractC2029n implements V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f34821b;
    public final AbstractC2037w c;

    public D(A delegate, AbstractC2037w enhancement) {
        kotlin.jvm.internal.h.g(delegate, "delegate");
        kotlin.jvm.internal.h.g(enhancement, "enhancement");
        this.f34821b = delegate;
        this.c = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        W wF = AbstractC2018c.F(this.f34821b.y(z10), this.c.w().y(z10));
        kotlin.jvm.internal.h.e(wF, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (A) wF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        W wF = AbstractC2018c.F(this.f34821b.B(newAttributes), this.c);
        kotlin.jvm.internal.h.e(wF, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (A) wF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final A J() {
        return this.f34821b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final AbstractC2029n X(A a2) {
        return new D(a2, this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.V
    public final AbstractC2037w d() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final D A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A type = this.f34821b;
        kotlin.jvm.internal.h.g(type, "type");
        AbstractC2037w type2 = this.c;
        kotlin.jvm.internal.h.g(type2, "type");
        return new D(type, type2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.V
    public final W m() {
        return this.f34821b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.c + ")] " + this.f34821b;
    }
}
