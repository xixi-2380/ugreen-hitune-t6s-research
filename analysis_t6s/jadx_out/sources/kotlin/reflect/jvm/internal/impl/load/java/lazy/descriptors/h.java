package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2017b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p201pc.AbstractC2169b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends AbstractC2017b {
    public final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC2169b f34219e;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(j jVar) {
        this.f34219e = jVar;
        U2.a aVar = jVar.j;
        super(((p266vc.a) aVar.f5075b).f37968a);
        kotlin.reflect.jvm.internal.impl.storage.n nVar = ((p266vc.a) aVar.f5075b).f37968a;
        C1994g c1994g = new C1994g(jVar, 2);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.f34218d = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, c1994g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2017b, kotlin.reflect.jvm.internal.impl.types.K
    public final InterfaceC1966g a() {
        switch (this.c) {
            case 0:
                return (j) this.f34219e;
            default:
                return (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) this.f34219e;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        switch (this.c) {
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:109:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x030f  */
    /* JADX WARN: Code duplicated, block: B:125:0x032e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0347 A[LOOP:5: B:126:0x0341->B:128:0x0347, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0367  */
    /* JADX WARN: Code duplicated, block: B:133:0x036c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final Collection c() {
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l> collection;
        String str;
        kotlin.reflect.jvm.internal.impl.name.c cVar;
        kotlin.reflect.jvm.internal.impl.name.c cVar2;
        ArrayList arrayList;
        kotlin.reflect.jvm.internal.impl.types.A aS;
        ArrayList arrayList2;
        AbstractC2037w abstractC2037wL;
        AbstractC2037w abstractC2037wB;
        K kS;
        K kS2;
        String strB;
        kotlin.reflect.jvm.internal.impl.name.c cVarA;
        int i3 = this.c;
        AbstractC2169b abstractC2169b = this.f34219e;
        switch (i3) {
            case 0:
                j jVar = (j) abstractC2169b;
                U2.a aVar = jVar.j;
                Class cls = jVar.f34221h.f34110a;
                if (kotlin.jvm.internal.h.b(cls, Object.class)) {
                    collection = EmptyList.INSTANCE;
                } else {
                    p016b2.b bVar = new p016b2.b(2);
                    Type genericSuperclass = cls.getGenericSuperclass();
                    bVar.b(genericSuperclass != null ? genericSuperclass : Object.class);
                    bVar.c(cls.getGenericInterfaces());
                    ArrayList arrayList3 = bVar.f13791a;
                    List listB0 = kotlin.collections.t.b0(arrayList3.toArray(new Type[arrayList3.size()]));
                    ArrayList arrayList4 = new ArrayList(kotlin.collections.u.h0(listB0));
                    Iterator it = listB0.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l((Type) it.next()));
                    }
                    collection = arrayList4;
                }
                ArrayList arrayList5 = new ArrayList(collection.size());
                ArrayList<yc.d> arrayList6 = new ArrayList(0);
                p266vc.c cVar3 = jVar.f34232u;
                kotlin.reflect.jvm.internal.impl.name.c PURELY_IMPLEMENTS_ANNOTATION = kotlin.reflect.jvm.internal.impl.load.java.v.f34309n;
                kotlin.jvm.internal.h.f(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
                p177nc.b bVarC = cVar3.c(PURELY_IMPLEMENTS_ANNOTATION);
                if (bVarC == null) {
                    cVar = null;
                } else {
                    Object objU0 = kotlin.collections.s.U0(bVarC.a().values());
                    kotlin.reflect.jvm.internal.impl.resolve.constants.y yVar = objU0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.y ? (kotlin.reflect.jvm.internal.impl.resolve.constants.y) objU0 : null;
                    if (yVar == null || (str = (String) yVar.f34629a) == null || !kotlin.reflect.jvm.internal.impl.name.g.h(str)) {
                        cVar = null;
                    } else {
                        cVar = new kotlin.reflect.jvm.internal.impl.name.c(str);
                    }
                }
                if (cVar == null || cVar.d() || !cVar.h(p152lc.o.k)) {
                    cVar = null;
                }
                if (cVar == null) {
                    LinkedHashMap linkedHashMap = kotlin.reflect.jvm.internal.impl.load.java.i.f34172a;
                    cVar2 = (kotlin.reflect.jvm.internal.impl.name.c) kotlin.reflect.jvm.internal.impl.load.java.i.f34173b.get(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(jVar));
                    if (cVar2 == null) {
                        aS = null;
                    }
                    for (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l lVar : collection) {
                        abstractC2037wL = ((p082g1.c) aVar.f5078f).l(lVar, G2.a.R(TypeUsage.SUPERTYPE, false, null, 7));
                        p307zc.c cVar4 = ((p266vc.a) aVar.f5075b).f37982r;
                        cVar4.getClass();
                        abstractC2037wB = cVar4.b(new p222ra.c(null, false, aVar, AnnotationQualifierApplicabilityType.TYPE_USE, true), abstractC2037wL, EmptyList.INSTANCE, null, false);
                        if (abstractC2037wB == null) {
                            abstractC2037wB = abstractC2037wL;
                        }
                        if (abstractC2037wB.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.B) {
                            arrayList6.add(lVar);
                        }
                        kS = abstractC2037wB.s();
                        if (aS != null) {
                            kS2 = aS.s();
                        } else {
                            kS2 = null;
                        }
                        if (!kotlin.jvm.internal.h.b(kS, kS2) && !p152lc.i.w(abstractC2037wB)) {
                            arrayList5.add(abstractC2037wB);
                        }
                    }
                    InterfaceC1964e interfaceC1964e = jVar.f34222i;
                    Vc.k.b(arrayList5, interfaceC1964e != null ? new S(p078fc.b.u(interfaceC1964e, jVar)).i(interfaceC1964e.l(), Variance.INVARIANT) : null);
                    Vc.k.b(arrayList5, aS);
                    if (!arrayList6.isEmpty()) {
                        kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = ((p266vc.a) aVar.f5075b).f37972f;
                        arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList6));
                        for (yc.d dVar : arrayList6) {
                            kotlin.jvm.internal.h.e(dVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                            arrayList2.add(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l) dVar).f34112a.toString());
                        }
                        oVar.a(jVar, arrayList2);
                    }
                    return !arrayList5.isEmpty() ? kotlin.collections.s.e1(arrayList5) : kotlin.reflect.full.a.H(((p266vc.a) aVar.f5075b).f37979o.f().e());
                }
                cVar2 = cVar;
                InterfaceC1982x interfaceC1982x = ((p266vc.a) aVar.f5075b).f37979o;
                NoLookupLocation location = NoLookupLocation.FROM_JAVA_LOADER;
                int i10 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f34642a;
                kotlin.jvm.internal.h.g(interfaceC1982x, "<this>");
                kotlin.jvm.internal.h.g(location, "location");
                cVar2.d();
                Lc.j jVar2 = ((p201pc.w) interfaceC1982x.s0(cVar2.e())).f37308h;
                kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar2.f();
                kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
                InterfaceC1966g interfaceC1966gD = jVar2.d(hVarF, location);
                InterfaceC1964e interfaceC1964e2 = interfaceC1966gD instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gD : null;
                if (interfaceC1964e2 == null) {
                    aS = null;
                } else {
                    int size = interfaceC1964e2.x().getParameters().size();
                    List parameters = jVar.f34227p.getParameters();
                    kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
                    int size2 = parameters.size();
                    if (size2 == size) {
                        arrayList = new ArrayList(kotlin.collections.u.h0(parameters));
                        Iterator it2 = parameters.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new kotlin.reflect.jvm.internal.impl.types.F(((Q) it2.next()).l(), Variance.INVARIANT));
                        }
                    } else if (size2 == 1 && size > 1 && cVar == null) {
                        kotlin.reflect.jvm.internal.impl.types.F f10 = new kotlin.reflect.jvm.internal.impl.types.F(((Q) kotlin.collections.s.T0(parameters)).l(), Variance.INVARIANT);
                        p119ic.i iVar = new p119ic.i(1, size, 1);
                        arrayList = new ArrayList(kotlin.collections.u.h0(iVar));
                        Iterator it3 = iVar.iterator();
                        while (((p119ic.h) it3).c) {
                            ((kotlin.collections.C) it3).nextInt();
                            arrayList.add(f10);
                        }
                    } else {
                        aS = null;
                    }
                    H.f34826b.getClass();
                    aS = AbstractC2018c.s(H.c, interfaceC1964e2, arrayList);
                }
                while (r1.hasNext()) {
                    abstractC2037wL = ((p082g1.c) aVar.f5078f).l(lVar, G2.a.R(TypeUsage.SUPERTYPE, false, null, 7));
                    p307zc.c cVar5 = ((p266vc.a) aVar.f5075b).f37982r;
                    cVar5.getClass();
                    abstractC2037wB = cVar5.b(new p222ra.c(null, false, aVar, AnnotationQualifierApplicabilityType.TYPE_USE, true), abstractC2037wL, EmptyList.INSTANCE, null, false);
                    if (abstractC2037wB == null) {
                        abstractC2037wB = abstractC2037wL;
                    }
                    if (abstractC2037wB.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.B) {
                        arrayList6.add(lVar);
                    }
                    kS = abstractC2037wB.s();
                    if (aS != null) {
                        kS2 = aS.s();
                    } else {
                        kS2 = null;
                    }
                    if (!kotlin.jvm.internal.h.b(kS, kS2)) {
                        arrayList5.add(abstractC2037wB);
                    }
                }
                InterfaceC1964e interfaceC1964e3 = jVar.f34222i;
                Vc.k.b(arrayList5, interfaceC1964e3 != null ? new S(p078fc.b.u(interfaceC1964e3, jVar)).i(interfaceC1964e3.l(), Variance.INVARIANT) : null);
                Vc.k.b(arrayList5, aS);
                if (!arrayList6.isEmpty()) {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar2 = ((p266vc.a) aVar.f5075b).f37972f;
                    arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList6));
                    while (r4.hasNext()) {
                        kotlin.jvm.internal.h.e(dVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                        arrayList2.add(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l) dVar).f34112a.toString());
                    }
                    oVar2.a(jVar, arrayList2);
                }
                if (!arrayList5.isEmpty()) {
                }
            default:
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar3 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) abstractC2169b;
                ProtoBuf$Class protoBuf$Class = jVar3.f34684e;
                com.ugreen.iot.ui.dialog.w wVar = jVar3.f34689l;
                G1.d dVar2 = (G1.d) wVar.f28656d;
                kotlin.jvm.internal.h.g(protoBuf$Class, "<this>");
                List<ProtoBuf$Type> supertypeList = protoBuf$Class.getSupertypeList();
                boolean zIsEmpty = supertypeList.isEmpty();
                ?? arrayList7 = supertypeList;
                if (zIsEmpty) {
                    arrayList7 = 0;
                }
                if (arrayList7 == 0) {
                    List<Integer> supertypeIdList = protoBuf$Class.getSupertypeIdList();
                    kotlin.jvm.internal.h.f(supertypeIdList, "getSupertypeIdList(...)");
                    arrayList7 = new ArrayList(kotlin.collections.u.h0(supertypeIdList));
                    for (Integer num : supertypeIdList) {
                        kotlin.jvm.internal.h.d(num);
                        arrayList7.add(dVar2.k(num.intValue()));
                    }
                }
                ArrayList arrayList8 = new ArrayList(kotlin.collections.u.h0(arrayList7));
                Iterator it4 = arrayList7.iterator();
                while (it4.hasNext()) {
                    arrayList8.add(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.E) wVar.f28660h).g((ProtoBuf$Type) it4.next()));
                }
                ArrayList arrayListP0 = kotlin.collections.s.P0(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34759n.d(jVar3), arrayList8);
                ArrayList<kotlin.reflect.jvm.internal.impl.descriptors.B> arrayList9 = new ArrayList();
                Iterator it5 = arrayListP0.iterator();
                while (it5.hasNext()) {
                    InterfaceC1966g interfaceC1966gA = ((AbstractC2037w) it5.next()).s().a();
                    kotlin.reflect.jvm.internal.impl.descriptors.B b10 = interfaceC1966gA instanceof kotlin.reflect.jvm.internal.impl.descriptors.B ? (kotlin.reflect.jvm.internal.impl.descriptors.B) interfaceC1966gA : null;
                    if (b10 != null) {
                        arrayList9.add(b10);
                    }
                }
                if (!arrayList9.isEmpty()) {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar3 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34755h;
                    ArrayList arrayList10 = new ArrayList(kotlin.collections.u.h0(arrayList9));
                    for (kotlin.reflect.jvm.internal.impl.descriptors.B b11 : arrayList9) {
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(b11);
                        if (bVarF == null || (cVarA = bVarF.a()) == null) {
                            strB = b11.getName().b();
                            kotlin.jvm.internal.h.f(strB, "asString(...)");
                        } else {
                            strB = cVarA.b();
                        }
                        arrayList10.add(strB);
                    }
                    oVar3.a(jVar3, arrayList10);
                }
                return kotlin.collections.s.e1(arrayListP0);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final N e() {
        switch (this.c) {
            case 0:
                return ((p266vc.a) ((j) this.f34219e).j.f5075b).f37977m;
            default:
                return N.c;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        switch (this.c) {
            case 0:
                break;
        }
        return (List) this.f34218d.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2017b
    /* JADX INFO: renamed from: k */
    public final InterfaceC1964e a() {
        switch (this.c) {
            case 0:
                return (j) this.f34219e;
            default:
                return (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) this.f34219e;
        }
    }

    public final String toString() {
        switch (this.c) {
            case 0:
                String strB = ((j) this.f34219e).getName().b();
                kotlin.jvm.internal.h.f(strB, "asString(...)");
                return strB;
            default:
                String str = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) this.f34219e).getName().f34452a;
                kotlin.jvm.internal.h.f(str, "toString(...)");
                return str;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar) {
        this.f34219e = jVar;
        com.ugreen.iot.ui.dialog.w wVar = jVar.f34689l;
        super(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34749a);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34749a;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d dVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d(jVar, 6);
        kVar.getClass();
        this.f34218d = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, dVar);
    }
}
