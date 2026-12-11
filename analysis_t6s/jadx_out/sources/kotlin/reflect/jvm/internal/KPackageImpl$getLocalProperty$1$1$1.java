package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class KPackageImpl$getLocalProperty$1$1$1 extends FunctionReference implements Function2 {
    public static final KPackageImpl$getLocalProperty$1$1$1 INSTANCE = new KPackageImpl$getLocalProperty$1$1$1();

    public KPackageImpl$getLocalProperty$1$1$1() {
        super(2);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC1943c
    public final String getName() {
        return "loadProperty";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1946f getOwner() {
        return kotlin.jvm.internal.k.f33897a.b(kotlin.reflect.jvm.internal.impl.serialization.deserialization.v.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
    }

    @Override // kotlin.jvm.functions.Function2
    public final kotlin.reflect.jvm.internal.impl.descriptors.J invoke(kotlin.reflect.jvm.internal.impl.serialization.deserialization.v p3, ProtoBuf$Property p10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        kotlin.jvm.internal.h.g(p10, "p1");
        return p3.f(p10);
    }
}
