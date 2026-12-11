package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2031p extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f34889b;
    public final P c;

    public C2031p(P p3, P p10) {
        this.f34889b = p3;
        this.c = p10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final boolean a() {
        return this.f34889b.a() || this.c.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final boolean b() {
        return this.f34889b.b() || this.c.b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final p177nc.g c(p177nc.g annotations) {
        kotlin.jvm.internal.h.g(annotations, "annotations");
        return this.c.c(this.f34889b.c(annotations));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final N d(AbstractC2037w abstractC2037w) {
        N nD = this.f34889b.d(abstractC2037w);
        return nD == null ? this.c.d(abstractC2037w) : nD;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final AbstractC2037w f(AbstractC2037w topLevelType, Variance position) {
        kotlin.jvm.internal.h.g(topLevelType, "topLevelType");
        kotlin.jvm.internal.h.g(position, "position");
        return this.c.f(this.f34889b.f(topLevelType, position), position);
    }
}
