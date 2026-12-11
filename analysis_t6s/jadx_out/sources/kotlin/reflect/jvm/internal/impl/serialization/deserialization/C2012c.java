package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2012c extends Ac.c implements InterfaceC2011b {
    public final C2014e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2012c(InterfaceC1982x module, D1.e eVar, Nc.a protocol) {
        super(protocol);
        kotlin.jvm.internal.h.g(module, "module");
        kotlin.jvm.internal.h.g(protocol, "protocol");
        this.c = new C2014e(module, eVar);
    }

    public final p177nc.c E1(ProtoBuf$Annotation proto, Dc.f nameResolver) {
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        return this.c.a(proto, nameResolver);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2011b
    public final Object G0(L5.a aVar, ProtoBuf$Property protoBuf$Property, AbstractC2037w abstractC2037w) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2011b
    public final Object e0(L5.a aVar, ProtoBuf$Property protoBuf$Property, AbstractC2037w abstractC2037w) {
        ProtoBuf$Annotation.Argument.Value value = (ProtoBuf$Annotation.Argument.Value) Dc.i.a(protoBuf$Property, ((Nc.a) this.f158b).f3846i);
        if (value == null) {
            return null;
        }
        return this.c.c(abstractC2037w, value, (Dc.f) aVar.f3200b);
    }
}
