package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Contract;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo$Result;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Gc.f {
    @Override // Gc.f
    public final ExternalOverridabilityCondition$Contract a() {
        return ExternalOverridabilityCondition$Contract.SUCCESS_ONLY;
    }

    @Override // Gc.f
    public final ExternalOverridabilityCondition$Result b(InterfaceC1961b superDescriptor, InterfaceC1961b subDescriptor, InterfaceC1964e interfaceC1964e) {
        kotlin.jvm.internal.h.g(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.h.g(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) {
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) subDescriptor;
            if (eVar.getTypeParameters().isEmpty()) {
                Gc.m mVarI = Gc.n.i(superDescriptor, subDescriptor);
                if ((mVarI != null ? mVarI.b() : null) != null) {
                    return ExternalOverridabilityCondition$Result.UNKNOWN;
                }
                List listN = eVar.N();
                kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                kotlin.sequences.q qVarA0 = kotlin.sequences.m.a0(kotlin.collections.s.u0(listN), C1987c.f34154e);
                AbstractC2037w abstractC2037w = eVar.f37283h;
                kotlin.jvm.internal.h.d(abstractC2037w);
                kotlin.sequences.i iVarX = kotlin.sequences.m.X(kotlin.collections.p.b0(new kotlin.sequences.j[]{qVarA0, kotlin.collections.p.b0(new Object[]{abstractC2037w})}));
                p201pc.u uVar = eVar.j;
                List elements = kotlin.collections.t.c0(uVar != null ? uVar.getType() : null);
                kotlin.jvm.internal.h.g(elements, "elements");
                kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.m.X(kotlin.collections.p.b0(new kotlin.sequences.j[]{iVarX, kotlin.collections.s.u0(elements)})));
                while (fVar.hasNext()) {
                    AbstractC2037w abstractC2037w2 = (AbstractC2037w) fVar.next();
                    if (!abstractC2037w2.p().isEmpty() && !(abstractC2037w2.w() instanceof p273wc.h)) {
                        return ExternalOverridabilityCondition$Result.UNKNOWN;
                    }
                }
                InterfaceC1961b interfaceC1961bBuild = (InterfaceC1961b) superDescriptor.c(new S(new p273wc.f()));
                if (interfaceC1961bBuild == null) {
                    return ExternalOverridabilityCondition$Result.UNKNOWN;
                }
                if (interfaceC1961bBuild instanceof L) {
                    InterfaceC1977s interfaceC1977s = (L) interfaceC1961bBuild;
                    if (!((p201pc.t) interfaceC1977s).getTypeParameters().isEmpty()) {
                        interfaceC1961bBuild = interfaceC1977s.M0().c(EmptyList.INSTANCE).build();
                        kotlin.jvm.internal.h.d(interfaceC1961bBuild);
                    }
                }
                OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultB = Gc.n.c.n(interfaceC1961bBuild, subDescriptor, false).b();
                kotlin.jvm.internal.h.f(overridingUtil$OverrideCompatibilityInfo$ResultB, "getResult(...)");
                return g.f34171a[overridingUtil$OverrideCompatibilityInfo$ResultB.ordinal()] == 1 ? ExternalOverridabilityCondition$Result.OVERRIDABLE : ExternalOverridabilityCondition$Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition$Result.UNKNOWN;
    }
}
