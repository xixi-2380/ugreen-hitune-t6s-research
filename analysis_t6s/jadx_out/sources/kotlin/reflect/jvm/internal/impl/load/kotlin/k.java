package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jc.b f34350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Jc.b f34351b;
    public final p224rc.b c;

    public k(p224rc.b kotlinClass, ProtoBuf$Package packageProto, Fc.g nameResolver, DeserializedContainerAbiStability abiStability) {
        kotlin.jvm.internal.h.g(kotlinClass, "kotlinClass");
        kotlin.jvm.internal.h.g(packageProto, "packageProto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(abiStability, "abiStability");
        Jc.b bVar = new Jc.b(Jc.b.e(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(kotlinClass.f37533a)));
        Ac.b bVar2 = kotlinClass.f37534b;
        Jc.b bVarC = null;
        String str = bVar2.f151a != KotlinClassHeader$Kind.MULTIFILE_CLASS_PART ? null : bVar2.f155f;
        if (str != null && str.length() > 0) {
            bVarC = Jc.b.c(str);
        }
        this.f34350a = bVar;
        this.f34351b = bVarC;
        this.c = kotlinClass;
        kotlin.reflect.jvm.internal.impl.protobuf.p packageModuleName = Ec.e.f1421m;
        kotlin.jvm.internal.h.f(packageModuleName, "packageModuleName");
        Integer num = (Integer) Dc.i.a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    public final kotlin.reflect.jvm.internal.impl.name.b a() {
        kotlin.reflect.jvm.internal.impl.name.c cVar;
        Jc.b bVar = this.f34350a;
        String str = bVar.f2994a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            cVar = kotlin.reflect.jvm.internal.impl.name.c.c;
            if (cVar == null) {
                Jc.b.a(9);
                throw null;
            }
        } else {
            cVar = new kotlin.reflect.jvm.internal.impl.name.c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String strD = bVar.d();
        kotlin.jvm.internal.h.f(strD, "getInternalName(...)");
        return new kotlin.reflect.jvm.internal.impl.name.b(cVar, kotlin.reflect.jvm.internal.impl.name.h.e(kotlin.text.q.e1('/', strD, strD)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k
    public final String b() {
        return "Class '" + a().a().b() + '\'';
    }

    public final String toString() {
        return k.class.getSimpleName() + ": " + this.f34350a;
    }
}
