package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2033s extends AbstractC2032q implements V {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2032q f34891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC2037w f34892e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2033s(AbstractC2032q origin, AbstractC2037w enhancement) {
        super(origin.f34890b, origin.c);
        kotlin.jvm.internal.h.g(origin, "origin");
        kotlin.jvm.internal.h.g(enhancement, "enhancement");
        this.f34891d = origin;
        this.f34892e = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC2032q type = this.f34891d;
        kotlin.jvm.internal.h.g(type, "type");
        AbstractC2037w type2 = this.f34892e;
        kotlin.jvm.internal.h.g(type2, "type");
        return new C2033s(type, type2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return AbstractC2018c.F(this.f34891d.B(newAttributes), this.f34892e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final A C() {
        return this.f34891d.C();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final String G(kotlin.reflect.jvm.internal.impl.renderer.i iVar, kotlin.reflect.jvm.internal.impl.renderer.i iVar2) {
        kotlin.reflect.jvm.internal.impl.renderer.l lVar = iVar2.f34575a;
        return ((Boolean) lVar.f34610m.getValue(lVar, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[11])).booleanValue() ? iVar.X(this.f34892e) : this.f34891d.G(iVar, iVar2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.V
    public final AbstractC2037w d() {
        return this.f34892e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.V
    public final W m() {
        return this.f34891d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f34892e + ")] " + this.f34891d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: u */
    public final AbstractC2037w A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC2032q type = this.f34891d;
        kotlin.jvm.internal.h.g(type, "type");
        AbstractC2037w type2 = this.f34892e;
        kotlin.jvm.internal.h.g(type2, "type");
        return new C2033s(type, type2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W y(boolean z10) {
        return AbstractC2018c.F(this.f34891d.y(z10), this.f34892e.w().y(z10));
    }
}
