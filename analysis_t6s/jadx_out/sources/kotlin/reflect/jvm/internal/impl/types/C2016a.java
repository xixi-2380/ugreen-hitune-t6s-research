package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2016a extends AbstractC2029n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f34848b;
    public final A c;

    public C2016a(A delegate, A abbreviation) {
        kotlin.jvm.internal.h.g(delegate, "delegate");
        kotlin.jvm.internal.h.g(abbreviation, "abbreviation");
        this.f34848b = delegate;
        this.c = abbreviation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return new C2016a(this.f34848b.B(newAttributes), this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final A J() {
        return this.f34848b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final AbstractC2029n X(A a2) {
        return new C2016a(a2, this.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.W
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final C2016a y(boolean z10) {
        return new C2016a(this.f34848b.y(z10), this.c.y(z10));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C2016a u(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A type = this.f34848b;
        kotlin.jvm.internal.h.g(type, "type");
        A type2 = this.c;
        kotlin.jvm.internal.h.g(type2, "type");
        return new C2016a(type, type2);
    }
}
