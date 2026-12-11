package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static p224rc.b a(L5.a container, boolean z10, boolean z11, Boolean bool, boolean z12, p082g1.a aVar, Fc.f jvmMetadataVersion) {
        k kVar;
        p224rc.b bVar;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.w wVar;
        ProtoBuf$Class.Kind kind;
        kotlin.jvm.internal.h.g(container, "container");
        M m2 = (M) container.f3201d;
        kotlin.jvm.internal.h.g(jvmMetadataVersion, "jvmMetadataVersion");
        if (z10) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.w) {
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.w wVar2 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.w) container;
                if (wVar2.f34795h == ProtoBuf$Class.Kind.INTERFACE) {
                    return com.bumptech.glide.d.A(aVar, wVar2.f34794g.d(kotlin.reflect.jvm.internal.impl.name.h.e("DefaultImpls")), jvmMetadataVersion);
                }
            }
            if (bool.booleanValue() && (container instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.x)) {
                k kVar2 = m2 instanceof k ? (k) m2 : null;
                Jc.b bVar2 = kVar2 != null ? kVar2.f34351b : null;
                if (bVar2 != null) {
                    String strD = bVar2.d();
                    kotlin.jvm.internal.h.f(strD, "getInternalName(...)");
                    kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(kotlin.text.x.r0('/', strD, '.'));
                    kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar.e();
                    kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar.f();
                    kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
                    return com.bumptech.glide.d.A(aVar, new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), jvmMetadataVersion);
                }
            }
        }
        if (z11 && (container instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.w)) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.w wVar3 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.w) container;
            if (wVar3.f34795h == ProtoBuf$Class.Kind.COMPANION_OBJECT && (wVar = wVar3.f34793f) != null && ((kind = wVar.f34795h) == ProtoBuf$Class.Kind.CLASS || kind == ProtoBuf$Class.Kind.ENUM_CLASS || (z12 && (kind == ProtoBuf$Class.Kind.INTERFACE || kind == ProtoBuf$Class.Kind.ANNOTATION_CLASS)))) {
                M m3 = (M) wVar.f3201d;
                t tVar = m3 instanceof t ? (t) m3 : null;
                if (tVar != null) {
                    return tVar.f34363a;
                }
            } else if (container instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.x) {
                kVar = (k) m2;
                bVar = kVar.c;
                if (bVar == null) {
                    return com.bumptech.glide.d.A(aVar, kVar.a(), jvmMetadataVersion);
                }
                return bVar;
            }
        } else if ((container instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.x) && (m2 instanceof k)) {
            kVar = (k) m2;
            bVar = kVar.c;
            if (bVar == null) {
                return com.bumptech.glide.d.A(aVar, kVar.a(), jvmMetadataVersion);
            }
            return bVar;
        }
        return null;
    }
}
