package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends AbstractC2032q implements InterfaceC2026k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(A lowerBound, A upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.h.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.h.g(upperBound, "upperBound");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A type = this.f34890b;
        kotlin.jvm.internal.h.g(type, "type");
        A type2 = this.c;
        kotlin.jvm.internal.h.g(type2, "type");
        return new r(type, type2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return AbstractC2018c.e(this.f34890b.B(newAttributes), this.c.B(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final A C() {
        return this.f34890b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final String G(kotlin.reflect.jvm.internal.impl.renderer.i iVar, kotlin.reflect.jvm.internal.impl.renderer.i iVar2) {
        boolean zN = iVar2.f34575a.n();
        A a2 = this.c;
        A a10 = this.f34890b;
        if (!zN) {
            return iVar.E(iVar.X(a10), iVar.X(a2), kotlin.reflect.full.a.u(this));
        }
        return "(" + iVar.X(a10) + ".." + iVar.X(a2) + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC2026k
    public final W j(AbstractC2037w replacement) {
        W wE;
        kotlin.jvm.internal.h.g(replacement, "replacement");
        W w = replacement.w();
        if (w instanceof AbstractC2032q) {
            wE = w;
        } else {
            if (!(w instanceof A)) {
                throw new NoWhenBranchMatchedException();
            }
            A a2 = (A) w;
            wE = AbstractC2018c.e(a2, a2.y(true));
        }
        return AbstractC2018c.h(wE, w);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC2026k
    public final boolean k() {
        A a2 = this.f34890b;
        return (a2.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q) && kotlin.jvm.internal.h.b(a2.s(), this.c.s());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final String toString() {
        return "(" + this.f34890b + ".." + this.c + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: u */
    public final AbstractC2037w A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A type = this.f34890b;
        kotlin.jvm.internal.h.g(type, "type");
        A type2 = this.c;
        kotlin.jvm.internal.h.g(type2, "type");
        return new r(type, type2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W y(boolean z10) {
        return AbstractC2018c.e(this.f34890b.y(z10), this.c.y(z10));
    }
}
