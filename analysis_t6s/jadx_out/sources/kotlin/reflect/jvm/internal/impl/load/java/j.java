package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Contract;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements Gc.f {
    @Override // Gc.f
    public final ExternalOverridabilityCondition$Contract a() {
        return ExternalOverridabilityCondition$Contract.BOTH;
    }

    @Override // Gc.f
    public final ExternalOverridabilityCondition$Result b(InterfaceC1961b superDescriptor, InterfaceC1961b subDescriptor, InterfaceC1964e interfaceC1964e) {
        kotlin.jvm.internal.h.g(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.h.g(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof J) || !(superDescriptor instanceof J)) {
            return ExternalOverridabilityCondition$Result.UNKNOWN;
        }
        J j = (J) subDescriptor;
        J j2 = (J) superDescriptor;
        if (!kotlin.jvm.internal.h.b(j.getName(), j2.getName())) {
            return ExternalOverridabilityCondition$Result.UNKNOWN;
        }
        if (p000a.a.R(j) && p000a.a.R(j2)) {
            return ExternalOverridabilityCondition$Result.OVERRIDABLE;
        }
        return (p000a.a.R(j) || p000a.a.R(j2)) ? ExternalOverridabilityCondition$Result.INCOMPATIBLE : ExternalOverridabilityCondition$Result.UNKNOWN;
    }
}
