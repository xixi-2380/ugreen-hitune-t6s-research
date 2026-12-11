package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends g {
    public u(kotlin.reflect.jvm.internal.impl.name.b bVar, int i3) {
        super(new s(new f(bVar, i3)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final AbstractC2037w a(InterfaceC1982x module) {
        AbstractC2037w abstractC2037wC;
        kotlin.jvm.internal.h.g(module, "module");
        H.f34826b.getClass();
        H h10 = H.c;
        p152lc.i iVarF = module.f();
        iVarF.getClass();
        InterfaceC1964e interfaceC1964eI = iVarF.i(p152lc.n.f35715Q.g());
        if (interfaceC1964eI == null) {
            p152lc.i.a(21);
            throw null;
        }
        Object obj = this.f34629a;
        t tVar = (t) obj;
        if (tVar instanceof r) {
            abstractC2037wC = ((r) obj).f34636a;
        } else {
            if (!(tVar instanceof s)) {
                throw new NoWhenBranchMatchedException();
            }
            f fVar = ((s) obj).f34637a;
            kotlin.reflect.jvm.internal.impl.name.b bVar = fVar.f34627a;
            int i3 = fVar.f34628b;
            InterfaceC1964e interfaceC1964eD = AbstractC1976q.d(module, bVar);
            if (interfaceC1964eD == null) {
                abstractC2037wC = Oc.i.c(ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, bVar.toString(), String.valueOf(i3));
            } else {
                kotlin.reflect.jvm.internal.impl.types.A aL = interfaceC1964eD.l();
                kotlin.jvm.internal.h.f(aL, "getDefaultType(...)");
                W wT = kotlin.reflect.full.a.T(aL);
                for (int i10 = 0; i10 < i3; i10++) {
                    wT = module.f().h(Variance.INVARIANT, wT);
                }
                abstractC2037wC = wT;
            }
        }
        return AbstractC2018c.s(h10, interfaceC1964eI, kotlin.reflect.full.a.H(new F(abstractC2037wC)));
    }
}
