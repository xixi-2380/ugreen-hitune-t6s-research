package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2041m extends com.facebook.imagepipeline.nativecode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.J f34918b;
    public final ProtoBuf$Property c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JvmProtoBuf$JvmPropertySignature f34919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Dc.f f34920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G1.d f34921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34922g;

    /* JADX WARN: Code duplicated, block: B:25:0x00e9  */
    public C2041m(kotlin.reflect.jvm.internal.impl.descriptors.J j, ProtoBuf$Property proto, JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature, Dc.f nameResolver, G1.d typeTable) {
        String string;
        String strU;
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(typeTable, "typeTable");
        this.f34918b = j;
        this.c = proto;
        this.f34919d = jvmProtoBuf$JvmPropertySignature;
        this.f34920e = nameResolver;
        this.f34921f = typeTable;
        if (jvmProtoBuf$JvmPropertySignature.hasGetter()) {
            strU = nameResolver.getString(jvmProtoBuf$JvmPropertySignature.getGetter().getName()).concat(nameResolver.getString(jvmProtoBuf$JvmPropertySignature.getGetter().getDesc()));
        } else {
            Fc.d dVarB = Fc.j.b(proto, nameResolver, typeTable, true);
            if (dVarB == null) {
                throw new KotlinReflectionInternalError("No field signature for property: " + j);
            }
            String str = dVarB.f2074d;
            String str2 = dVarB.f2075e;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(kotlin.reflect.jvm.internal.impl.load.java.u.a(str));
            InterfaceC1969j interfaceC1969jG = j.g();
            kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
            if (kotlin.jvm.internal.h.b(j.getVisibility(), AbstractC1973n.f34074d) && (interfaceC1969jG instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j)) {
                ProtoBuf$Class protoBuf$Class = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) interfaceC1969jG).f34684e;
                kotlin.reflect.jvm.internal.impl.protobuf.p classModuleName = Ec.e.f1419i;
                kotlin.jvm.internal.h.f(classModuleName, "classModuleName");
                Integer num = (Integer) Dc.i.a(protoBuf$Class, classModuleName);
                string = "$" + kotlin.reflect.jvm.internal.impl.name.i.f34454a.replace(num != null ? nameResolver.getString(num.intValue()) : "main", "_");
            } else if (kotlin.jvm.internal.h.b(j.getVisibility(), AbstractC1973n.f34072a) && (interfaceC1969jG instanceof kotlin.reflect.jvm.internal.impl.descriptors.C)) {
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k kVar = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r) j).f34723F;
                if (kVar instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.k) {
                    kotlin.reflect.jvm.internal.impl.load.kotlin.k kVar2 = (kotlin.reflect.jvm.internal.impl.load.kotlin.k) kVar;
                    if (kVar2.f34351b != null) {
                        StringBuilder sb3 = new StringBuilder("$");
                        String strD = kVar2.f34350a.d();
                        kotlin.jvm.internal.h.f(strD, "getInternalName(...)");
                        sb3.append(kotlin.reflect.jvm.internal.impl.name.h.e(kotlin.text.q.e1('/', strD, strD)).b());
                        string = sb3.toString();
                    } else {
                        string = "";
                    }
                } else {
                    string = "";
                }
            } else {
                string = "";
            }
            strU = androidx.compose.foundation.text.o.u(sb2, string, "()", str2);
        }
        this.f34922g = strU;
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final String h() {
        return this.f34922g;
    }
}
