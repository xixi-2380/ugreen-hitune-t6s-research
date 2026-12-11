package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final u a(ProtoBuf$Property protoBuf$Property, Dc.f nameResolver, G1.d dVar, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.reflect.jvm.internal.impl.protobuf.p propertySignature = Ec.e.f1414d;
        kotlin.jvm.internal.h.f(propertySignature, "propertySignature");
        JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = (JvmProtoBuf$JvmPropertySignature) Dc.i.a(protoBuf$Property, propertySignature);
        if (jvmProtoBuf$JvmPropertySignature == null) {
            return null;
        }
        if (z10) {
            C2002h c2002h = Fc.j.f2085a;
            Fc.d dVarB = Fc.j.b(protoBuf$Property, nameResolver, dVar, z12);
            if (dVarB == null) {
                return null;
            }
            return com.bumptech.glide.e.v(dVarB);
        }
        if (!z11 || !jvmProtoBuf$JvmPropertySignature.hasSyntheticMethod()) {
            return null;
        }
        JvmProtoBuf$JvmMethodSignature syntheticMethod = jvmProtoBuf$JvmPropertySignature.getSyntheticMethod();
        kotlin.jvm.internal.h.f(syntheticMethod, "getSyntheticMethod(...)");
        return new u(nameResolver.getString(syntheticMethod.getName()).concat(nameResolver.getString(syntheticMethod.getDesc())));
    }
}
