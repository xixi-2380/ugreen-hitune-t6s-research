package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Set;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f34344b = ve.a.S(KotlinClassHeader$Kind.CLASS);
    public static final Set c = kotlin.collections.p.U0(new KotlinClassHeader$Kind[]{KotlinClassHeader$Kind.FILE_FACADE, KotlinClassHeader$Kind.MULTIFILE_CLASS_PART});

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Fc.f f34345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Fc.f f34346e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.reflect.jvm.internal.impl.serialization.deserialization.l f34347a;

    static {
        new Fc.f(new int[]{1, 1, 2}, false);
        f34345d = new Fc.f(new int[]{1, 1, 11}, false);
        f34346e = new Fc.f(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q a(C c10, p224rc.b kotlinClass) {
        Pair pairH;
        kotlin.jvm.internal.h.g(kotlinClass, "kotlinClass");
        Ac.b bVar = kotlinClass.f37534b;
        String[] strArr = bVar.c;
        if (strArr == null) {
            strArr = bVar.f153d;
        }
        if (strArr != null) {
            if (!c.contains(bVar.f151a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            Fc.f fVar = bVar.f152b;
            String[] strArr2 = bVar.f154e;
            if (strArr2 != null) {
                try {
                    try {
                        pairH = Fc.j.h(strArr, strArr2);
                    } catch (InvalidProtocolBufferException e10) {
                        throw new IllegalStateException("Could not read data from " + kotlinClass.a(), e10);
                    }
                } catch (Throwable th) {
                    c().c.getClass();
                    kotlin.jvm.internal.h.g(c().c, "<this>");
                    if (fVar.b(Fc.f.f2078g)) {
                        throw th;
                    }
                    pairH = null;
                }
                if (pairH != null) {
                    Fc.g gVar = (Fc.g) pairH.component1();
                    ProtoBuf$Package protoBuf$Package = (ProtoBuf$Package) pairH.component2();
                    d(kotlinClass);
                    e(kotlinClass);
                    k kVar = new k(kotlinClass, protoBuf$Package, gVar, b(kotlinClass));
                    return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q(c10, protoBuf$Package, gVar, fVar, kVar, c(), "scope for " + kVar + " in " + c10, h.f34342a);
                }
            }
        }
        return null;
    }

    public final DeserializedContainerAbiStability b(p224rc.b bVar) {
        c().c.getClass();
        int i3 = bVar.f37534b.f156g;
        return ((i3 & 16) == 0 || (i3 & 32) != 0) ? DeserializedContainerAbiStability.STABLE : DeserializedContainerAbiStability.UNSTABLE;
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.l c() {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = this.f34347a;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.h.n("components");
        throw null;
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.q d(p224rc.b bVar) {
        c().c.getClass();
        Fc.f fVar = bVar.f37534b.f152b;
        kotlin.jvm.internal.h.g(c().c, "<this>");
        Fc.f fVar2 = Fc.f.f2078g;
        if (fVar.b(fVar2)) {
            return null;
        }
        Fc.f fVar3 = bVar.f37534b.f152b;
        kotlin.jvm.internal.h.g(c().c, "<this>");
        kotlin.jvm.internal.h.g(c().c, "<this>");
        boolean z10 = fVar3.f2080f;
        fVar2.getClass();
        Fc.f fVar4 = z10 ? fVar2 : Fc.f.f2079h;
        int i3 = fVar4.f1053b;
        int i10 = fVar2.f1053b;
        return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.q(fVar3, fVar2, fVar2, (i3 <= i10 && (i3 < i10 || fVar4.c <= fVar2.c)) ? fVar2 : fVar4, bVar.a(), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(bVar.f37533a));
    }

    public final boolean e(p224rc.b bVar) {
        c().c.getClass();
        c().c.getClass();
        Ac.b bVar2 = bVar.f37534b;
        return (bVar2.f156g & 2) != 0 && bVar2.f152b.equals(f34345d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.g f(p224rc.b bVar) {
        Pair pairF;
        Ac.b bVar2 = bVar.f37534b;
        String[] strArr = bVar2.c;
        if (strArr == null) {
            strArr = bVar2.f153d;
        }
        if (strArr != null) {
            if (!f34344b.contains(bVar2.f151a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            Fc.f fVar = bVar2.f152b;
            String[] strArr2 = bVar2.f154e;
            try {
                if (strArr2 != null) {
                    try {
                        pairF = Fc.j.f(strArr, strArr2);
                        if (pairF != null) {
                            Fc.g gVar = (Fc.g) pairF.component1();
                            ProtoBuf$Class protoBuf$Class = (ProtoBuf$Class) pairF.component2();
                            d(bVar);
                            e(bVar);
                            return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.g(gVar, protoBuf$Class, fVar, new t(bVar, b(bVar)));
                        }
                    } catch (InvalidProtocolBufferException e10) {
                        throw new IllegalStateException("Could not read data from " + bVar.a(), e10);
                    }
                }
            } catch (Throwable th) {
                c().c.getClass();
                kotlin.jvm.internal.h.g(c().c, "<this>");
                if (fVar.b(Fc.f.f2078g)) {
                    throw th;
                }
                pairF = null;
            }
        }
        return null;
    }
}
