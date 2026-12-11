package Gc;

import androidx.appcompat.widget.y1;
import androidx.core.view.C0896t;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.ui.dialog.w;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.J;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.r;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C1988a;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.load.kotlin.u;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2022g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2021f;
import kotlin.reflect.jvm.internal.impl.types.C2036v;
import kotlin.reflect.jvm.internal.impl.types.G;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.W;
import p201pc.AbstractC2173f;
import p201pc.C2168a;
import p201pc.D;
import p201pc.P;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2344b;

    public /* synthetic */ o(Object obj, int i3) {
        this.f2343a = i3;
        this.f2344b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:177:0x0447  */
    /* JADX WARN: Code duplicated, block: B:297:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:300:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:303:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:352:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:358:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:429:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v43, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        boolean zEquals;
        Object next;
        boolean z11;
        boolean z12;
        boolean zIsEmpty;
        kotlin.reflect.jvm.internal.impl.name.c cVarD;
        Object next2;
        C c;
        Dc.a aVar;
        w wVarA;
        C c10;
        N nA;
        boolean z13;
        p307zc.a aVar2;
        AbstractC2032q abstractC2032qG;
        int i3 = this.f2343a;
        kotlin.m mVar = kotlin.m.f33901a;
        C2036v c2036v = null;
        int i10 = 1;
        Object obj2 = this.f2344b;
        switch (i3) {
            case 0:
                kotlin.jvm.internal.h.d(obj);
                ((Vc.h) obj2).add(obj);
                return mVar;
            case 1:
                com.ugreen.download.a aVar3 = com.ugreen.download.a.f28198a;
                com.ugreen.download.a.c(String.valueOf(((w9.b) obj2).f38208a), false);
                return mVar;
            case 2:
                Pair pair = (Pair) obj;
                kotlin.jvm.internal.h.g(pair, "<destruct>");
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                List listH = kotlin.reflect.full.a.H(p177nc.d.a(((kotlin.reflect.jvm.internal.impl.builtins.jvm.p) obj2).f34033a.f37315e, androidx.media3.common.d.i("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), str2 + "()", "HIDDEN"));
                return listH.isEmpty() ? p177nc.f.f36174a : new p177nc.h(listH, 0);
            case 3:
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j) obj2;
                Method method = (Method) obj;
                if (method.isSynthetic()) {
                    z10 = false;
                } else {
                    if (jVar.f34110a.isEnum()) {
                        String name = method.getName();
                        if (kotlin.jvm.internal.h.b(name, "values")) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            kotlin.jvm.internal.h.f(parameterTypes, "getParameterTypes(...)");
                            if (parameterTypes.length == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (kotlin.jvm.internal.h.b(name, "valueOf")) {
                            zEquals = Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
                        } else {
                            zEquals = false;
                        }
                        if (zEquals) {
                            z10 = false;
                        }
                    }
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 4:
                InterfaceC1962c it = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(kotlin.reflect.jvm.internal.impl.load.java.C.f34148i.containsKey(com.th3rdwave.safeareacontext.g.m((L) obj2)));
            case 5:
                kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                kotlin.jvm.internal.h.d(cVar);
                ?? r3 = ((z) obj2).f34331b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : r3.entrySet()) {
                    kotlin.reflect.jvm.internal.impl.name.c packageName = (kotlin.reflect.jvm.internal.impl.name.c) entry.getKey();
                    if (!cVar.equals(packageName)) {
                        kotlin.jvm.internal.h.g(packageName, "packageName");
                        if (kotlin.jvm.internal.h.b(cVar.d() ? null : cVar.e(), packageName)) {
                        }
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                if (linkedHashMap.isEmpty()) {
                    linkedHashMap = null;
                }
                if (linkedHashMap == null) {
                    return null;
                }
                Iterator it2 = linkedHashMap.entrySet().iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        int length = kotlin.reflect.jvm.internal.impl.name.g.i((kotlin.reflect.jvm.internal.impl.name.c) ((Map.Entry) next).getKey(), cVar).b().length();
                        do {
                            Object next3 = it2.next();
                            int length2 = kotlin.reflect.jvm.internal.impl.name.g.i((kotlin.reflect.jvm.internal.impl.name.c) ((Map.Entry) next3).getKey(), cVar).b().length();
                            if (length > length2) {
                                next = next3;
                                length = length2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry2 = (Map.Entry) next;
                if (entry2 != null) {
                    return entry2.getValue();
                }
                return null;
            case 6:
                s m2 = (s) obj;
                kotlin.jvm.internal.h.g(m2, "m");
                if (((Boolean) ((C1988a) obj2).f34198b.invoke(m2)).booleanValue()) {
                    Class<?> declaringClass = ((Method) m2.b()).getDeclaringClass();
                    kotlin.jvm.internal.h.f(declaringClass, "getDeclaringClass(...)");
                    if (declaringClass.isInterface()) {
                        String strB = m2.c().b();
                        int iHashCode = strB.hashCode();
                        if (iHashCode != -1776922004) {
                            if (iHashCode != -1295482945) {
                                if (iHashCode == 147696667 && strB.equals("hashCode")) {
                                    zIsEmpty = ((ArrayList) m2.g()).isEmpty();
                                }
                            } else if (strB.equals("equals")) {
                                y yVar = (y) kotlin.collections.s.V0(m2.g());
                                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w wVar = yVar != null ? yVar.f34124a : null;
                                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l lVar = wVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l) wVar : null;
                                if (lVar != null) {
                                    kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n nVar = lVar.f34113b;
                                    if ((nVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j) && (cVarD = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j) nVar).d()) != null && cVarD.b().equals("java.lang.Object")) {
                                        zIsEmpty = true;
                                    }
                                }
                            }
                            zIsEmpty = false;
                        } else if (strB.equals("toString")) {
                            zIsEmpty = ((ArrayList) m2.g()).isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if (zIsEmpty) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 7:
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j jVar2 = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j) obj2;
                kotlin.reflect.jvm.internal.impl.types.checker.g it3 = (kotlin.reflect.jvm.internal.impl.types.checker.g) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                return new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o(jVar2.j, jVar2, jVar2.f34221h, jVar2.f34222i != null, jVar2.f34228q);
            case 8:
                Lc.n it4 = (Lc.n) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                return it4.c((kotlin.reflect.jvm.internal.impl.name.h) obj2, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            case 9:
                p224rc.b kotlinClass = (p224rc.b) obj;
                kotlin.jvm.internal.h.g(kotlinClass, "kotlinClass");
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                z zVar = new z((kotlin.reflect.jvm.internal.impl.load.kotlin.g) obj2, map, map2);
                Class klass = kotlinClass.f37533a;
                kotlin.jvm.internal.h.g(klass, "klass");
                C0896t c0896tK = kotlin.jvm.internal.h.k(klass.getDeclaredMethods());
                while (c0896tK.hasNext()) {
                    Method method2 = (Method) c0896tK.next();
                    kotlin.reflect.jvm.internal.impl.name.h hVarE = kotlin.reflect.jvm.internal.impl.name.h.e(method2.getName());
                    StringBuilder sb2 = new StringBuilder("(");
                    C0896t c0896tK2 = kotlin.jvm.internal.h.k(method2.getParameterTypes());
                    while (c0896tK2.hasNext()) {
                        Class cls = (Class) c0896tK2.next();
                        kotlin.jvm.internal.h.d(cls);
                        sb2.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(cls));
                    }
                    sb2.append(")");
                    Class<?> returnType = method2.getReturnType();
                    kotlin.jvm.internal.h.f(returnType, "getReturnType(...)");
                    sb2.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(returnType));
                    String string = sb2.toString();
                    kotlin.jvm.internal.h.f(string, "toString(...)");
                    D1.e eVarS0 = zVar.s0(hVarE, string);
                    C0896t c0896tK3 = kotlin.jvm.internal.h.k(method2.getDeclaredAnnotations());
                    while (c0896tK3.hasNext()) {
                        Annotation annotation = (Annotation) c0896tK3.next();
                        kotlin.jvm.internal.h.d(annotation);
                        G2.a.J(eVarS0, annotation);
                    }
                    Annotation[][] parameterAnnotations = method2.getParameterAnnotations();
                    kotlin.jvm.internal.h.f(parameterAnnotations, "getParameterAnnotations(...)");
                    Annotation[][] annotationArr = parameterAnnotations;
                    int length3 = annotationArr.length;
                    for (int i11 = 0; i11 < length3; i11++) {
                        C0896t c0896tK4 = kotlin.jvm.internal.h.k(annotationArr[i11]);
                        while (c0896tK4.hasNext()) {
                            Annotation annotation2 = (Annotation) c0896tK4.next();
                            Class clsC = ve.a.C(ve.a.A(annotation2));
                            y1 y1VarU = eVarS0.U(i11, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(clsC), new p224rc.a(annotation2));
                            if (y1VarU != null) {
                                G2.a.K(y1VarU, annotation2, clsC);
                            }
                        }
                    }
                    eVarS0.visitEnd();
                }
                C0896t c0896tK5 = kotlin.jvm.internal.h.k(klass.getDeclaredConstructors());
                while (c0896tK5.hasNext()) {
                    Constructor constructor = (Constructor) c0896tK5.next();
                    kotlin.reflect.jvm.internal.impl.name.h hVar = kotlin.reflect.jvm.internal.impl.name.j.f34459e;
                    kotlin.jvm.internal.h.d(constructor);
                    StringBuilder sb3 = new StringBuilder("(");
                    C0896t c0896tK6 = kotlin.jvm.internal.h.k(constructor.getParameterTypes());
                    while (c0896tK6.hasNext()) {
                        Class cls2 = (Class) c0896tK6.next();
                        kotlin.jvm.internal.h.d(cls2);
                        sb3.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(cls2));
                    }
                    sb3.append(")V");
                    String string2 = sb3.toString();
                    kotlin.jvm.internal.h.f(string2, "toString(...)");
                    D1.e eVarS1 = zVar.s0(hVar, string2);
                    C0896t c0896tK7 = kotlin.jvm.internal.h.k(constructor.getDeclaredAnnotations());
                    while (c0896tK7.hasNext()) {
                        Annotation annotation3 = (Annotation) c0896tK7.next();
                        kotlin.jvm.internal.h.d(annotation3);
                        G2.a.J(eVarS1, annotation3);
                    }
                    Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
                    kotlin.jvm.internal.h.d(parameterAnnotations2);
                    if (parameterAnnotations2.length != 0) {
                        int length4 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                        int length5 = parameterAnnotations2.length;
                        for (int i12 = 0; i12 < length5; i12++) {
                            C0896t c0896tK8 = kotlin.jvm.internal.h.k(parameterAnnotations2[i12]);
                            while (c0896tK8.hasNext()) {
                                Annotation annotation4 = (Annotation) c0896tK8.next();
                                C0896t c0896t = c0896tK5;
                                Class clsC2 = ve.a.C(ve.a.A(annotation4));
                                Class cls3 = klass;
                                int i13 = length4;
                                Annotation[][] annotationArr2 = parameterAnnotations2;
                                y1 y1VarU2 = eVarS1.U(i12 + length4, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(clsC2), new p224rc.a(annotation4));
                                if (y1VarU2 != null) {
                                    G2.a.K(y1VarU2, annotation4, clsC2);
                                }
                                c0896tK5 = c0896t;
                                klass = cls3;
                                length4 = i13;
                                parameterAnnotations2 = annotationArr2;
                            }
                        }
                    }
                    C0896t c0896t2 = c0896tK5;
                    Class cls4 = klass;
                    eVarS1.visitEnd();
                    c0896tK5 = c0896t2;
                    klass = cls4;
                }
                C0896t c0896tK9 = kotlin.jvm.internal.h.k(klass.getDeclaredFields());
                while (c0896tK9.hasNext()) {
                    Field field = (Field) c0896tK9.next();
                    kotlin.reflect.jvm.internal.impl.name.h hVarE2 = kotlin.reflect.jvm.internal.impl.name.h.e(field.getName());
                    Class<?> type = field.getType();
                    kotlin.jvm.internal.h.f(type, "getType(...)");
                    String desc = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(type);
                    kotlin.jvm.internal.h.g(desc, "desc");
                    String strB2 = hVarE2.b();
                    kotlin.jvm.internal.h.f(strB2, "asString(...)");
                    u uVar = new u(androidx.compose.foundation.text.o.g('#', strB2, desc));
                    ArrayList arrayList = new ArrayList();
                    C0896t c0896tK10 = kotlin.jvm.internal.h.k(field.getDeclaredAnnotations());
                    while (c0896tK10.hasNext()) {
                        Annotation annotation5 = (Annotation) c0896tK10.next();
                        kotlin.jvm.internal.h.d(annotation5);
                        Class clsC3 = ve.a.C(ve.a.A(annotation5));
                        y1 y1VarF = ((kotlin.reflect.jvm.internal.impl.load.kotlin.g) zVar.f34331b).f(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(clsC3), new p224rc.a(annotation5), arrayList);
                        if (y1VarF != null) {
                            G2.a.K(y1VarF, annotation5, clsC3);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ((HashMap) zVar.c).put(uVar, arrayList);
                    }
                }
                return new kotlin.reflect.jvm.internal.impl.load.kotlin.f(map, map2, map3);
            case 10:
                InterfaceC1982x it5 = (InterfaceC1982x) obj;
                kotlin.jvm.internal.h.g(it5, "it");
                return it5.f().p((PrimitiveType) obj2);
            case 11:
                AbstractC2037w abstractC2037w = (AbstractC2037w) obj2;
                InterfaceC1982x it6 = (InterfaceC1982x) obj;
                kotlin.jvm.internal.h.g(it6, "it");
                return abstractC2037w;
            case 12:
                r rVar = (r) obj2;
                kotlin.reflect.jvm.internal.impl.name.c fqName = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                kotlin.jvm.internal.h.g(fqName, "fqName");
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c cVarC = rVar.c(fqName);
                if (cVarC == null) {
                    return null;
                }
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar2 = rVar.c;
                if (lVar2 != null) {
                    cVarC.H1(lVar2);
                    return cVarC;
                }
                kotlin.jvm.internal.h.n("components");
                throw null;
            case 13:
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.j jVar3 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.j) obj2;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.i key = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.i) obj;
                kotlin.jvm.internal.h.g(key, "key");
                kotlin.reflect.jvm.internal.impl.name.b bVar = key.f34744a;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar3 = jVar3.f34746a;
                Iterator it7 = lVar3.k.iterator();
                while (it7.hasNext()) {
                    InterfaceC1964e interfaceC1964eC = ((p187oc.c) it7.next()).c(bVar);
                    if (interfaceC1964eC != null) {
                        return interfaceC1964eC;
                    }
                }
                if (kotlin.reflect.jvm.internal.impl.serialization.deserialization.j.c.contains(bVar)) {
                    return null;
                }
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.g gVarS = key.f34745b;
                if (gVarS == null && (gVarS = lVar3.f34751d.s(bVar)) == null) {
                    return null;
                }
                Dc.f fVar = gVarS.f34741a;
                ProtoBuf$Class protoBuf$Class = gVarS.f34742b;
                Dc.a aVar4 = gVarS.c;
                M m3 = gVarS.f34743d;
                kotlin.reflect.jvm.internal.impl.name.b bVarE = bVar.e();
                if (bVarE != null) {
                    InterfaceC1964e interfaceC1964eA = jVar3.a(bVarE, null);
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar4 = interfaceC1964eA instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j ? (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) interfaceC1964eA : null;
                    if (jVar4 == null) {
                        return null;
                    }
                    if (!jVar4.p().m().contains(bVar.f())) {
                        return null;
                    }
                    wVarA = jVar4.f34689l;
                    aVar = aVar4;
                } else {
                    Iterator it8 = AbstractC1976q.i(lVar3.f34753f, bVar.f34441a).iterator();
                    do {
                        if (it8.hasNext()) {
                            next2 = it8.next();
                            c10 = (C) next2;
                            if (c10 instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) {
                            }
                        } else {
                            next2 = null;
                        }
                        c = (C) next2;
                        if (c == null) {
                            return null;
                        }
                        ProtoBuf$TypeTable typeTable = protoBuf$Class.getTypeTable();
                        kotlin.jvm.internal.h.f(typeTable, "getTypeTable(...)");
                        G1.d dVar = new G1.d(typeTable);
                        Dc.k kVar = Dc.k.f1097b;
                        ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Class.getVersionRequirementTable();
                        kotlin.jvm.internal.h.f(versionRequirementTable, "getVersionRequirementTable(...)");
                        aVar = aVar4;
                        wVarA = lVar3.a(c, fVar, dVar, F0.a.r(versionRequirementTable), aVar, null);
                        fVar = fVar;
                    } while (!((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) c10).M()).m().contains(bVar.f()));
                    c = (C) next2;
                    if (c == null) {
                        return null;
                    }
                    ProtoBuf$TypeTable typeTable2 = protoBuf$Class.getTypeTable();
                    kotlin.jvm.internal.h.f(typeTable2, "getTypeTable(...)");
                    G1.d dVar2 = new G1.d(typeTable2);
                    Dc.k kVar2 = Dc.k.f1097b;
                    ProtoBuf$VersionRequirementTable versionRequirementTable2 = protoBuf$Class.getVersionRequirementTable();
                    kotlin.jvm.internal.h.f(versionRequirementTable2, "getVersionRequirementTable(...)");
                    aVar = aVar4;
                    wVarA = lVar3.a(c, fVar, dVar2, F0.a.r(versionRequirementTable2), aVar, null);
                    fVar = fVar;
                }
                return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j(wVarA, protoBuf$Class, fVar, aVar, m3);
            case 14:
                AbstractC2022g abstractC2022g = (AbstractC2022g) obj2;
                C2021f supertypes = (C2021f) obj;
                kotlin.jvm.internal.h.g(supertypes, "supertypes");
                kotlin.reflect.jvm.internal.impl.descriptors.N nE = abstractC2022g.e();
                Collection superTypes = supertypes.f34877a;
                nE.getClass();
                kotlin.jvm.internal.h.g(superTypes, "superTypes");
                if (superTypes.isEmpty()) {
                    AbstractC2037w abstractC2037wD = abstractC2022g.d();
                    List listH2 = abstractC2037wD != null ? kotlin.reflect.full.a.H(abstractC2037wD) : null;
                    if (listH2 == null) {
                        listH2 = EmptyList.INSTANCE;
                    }
                    superTypes = listH2;
                }
                List listE1 = superTypes instanceof List ? (List) superTypes : null;
                if (listE1 == null) {
                    listE1 = kotlin.collections.s.e1(superTypes);
                }
                List listI = abstractC2022g.i(listE1);
                kotlin.jvm.internal.h.g(listI, "<set-?>");
                supertypes.f34878b = listI;
                return mVar;
            case 15:
                AbstractC2037w abstractC2037w2 = (AbstractC2037w) obj;
                kotlin.jvm.internal.h.d(abstractC2037w2);
                return ((Function1) obj2).invoke(abstractC2037w2).toString();
            case 16:
                C2036v c2036v2 = (C2036v) obj2;
                kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner = (kotlin.reflect.jvm.internal.impl.types.checker.g) obj;
                kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                LinkedHashSet linkedHashSet = c2036v2.f34898b;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(linkedHashSet));
                Iterator it9 = linkedHashSet.iterator();
                boolean z14 = false;
                while (it9.hasNext()) {
                    arrayList2.add(((AbstractC2037w) it9.next()).A(kotlinTypeRefiner));
                    z14 = true;
                }
                if (z14) {
                    AbstractC2037w abstractC2037w3 = c2036v2.f34897a;
                    AbstractC2037w abstractC2037wU = abstractC2037w3 != null ? abstractC2037w3.A(kotlinTypeRefiner) : null;
                    arrayList2.isEmpty();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
                    linkedHashSet2.hashCode();
                    C2036v c2036v3 = new C2036v(linkedHashSet2);
                    c2036v3.f34897a = abstractC2037wU;
                    c2036v = c2036v3;
                }
                if (c2036v != null) {
                    c2036v2 = c2036v;
                }
                return c2036v2.c();
            case 17:
                z zVar2 = (z) obj2;
                kotlin.reflect.jvm.internal.impl.types.M m10 = (kotlin.reflect.jvm.internal.impl.types.M) obj;
                Q q3 = m10.f34838a;
                p273wc.a aVar5 = m10.f34839b;
                Set set = aVar5.f38257f;
                if (set != null && set.contains(q3.a())) {
                    return zVar2.Y(aVar5);
                }
                A aL = q3.l();
                kotlin.jvm.internal.h.f(aL, "getDefaultType(...)");
                LinkedHashSet<Q> linkedHashSet3 = new LinkedHashSet();
                kotlin.reflect.full.a.s(aL, aL, linkedHashSet3, set);
                int iM = E.M(kotlin.collections.u.h0(linkedHashSet3));
                if (iM < 16) {
                    iM = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM);
                for (Q q6 : linkedHashSet3) {
                    if (set == null || !set.contains(q6)) {
                        Set set2 = aVar5.f38257f;
                        nA = p273wc.e.a(q6, aVar5, zVar2, zVar2.a0(q6, p273wc.a.a(aVar5, null, false, set2 != null ? J.W(set2, q3) : ve.a.S(q3), null, 47)));
                    } else {
                        nA = U.k(q6, aVar5);
                    }
                    Pair pair2 = new Pair(q6.x(), nA);
                    linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                }
                S s10 = new S(new G(linkedHashMap2, i10));
                List upperBounds = q3.getUpperBounds();
                kotlin.jvm.internal.h.f(upperBounds, "getUpperBounds(...)");
                Set setO0 = zVar2.o0(s10, upperBounds, aVar5);
                if (setO0.isEmpty()) {
                    return zVar2.Y(aVar5);
                }
                if (setO0.size() == 1) {
                    return (AbstractC2037w) kotlin.collections.s.S0(setO0);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
            case 18:
                ((kotlin.reflect.jvm.internal.impl.types.checker.g) obj).getClass();
                return (A) ((C2168a) obj2).f37225b.f37227b.invoke();
            case 19:
                AbstractC2173f abstractC2173f = (AbstractC2173f) obj2;
                W w = (W) obj;
                kotlin.jvm.internal.h.d(w);
                if (AbstractC2018c.j(w)) {
                    z13 = false;
                } else {
                    InterfaceC1966g interfaceC1966gA = w.s().a();
                    if (!(interfaceC1966gA instanceof Q) || kotlin.jvm.internal.h.b(((Q) interfaceC1966gA).g(), abstractC2173f)) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                }
                return Boolean.valueOf(z13);
            case 20:
                p201pc.z zVar3 = (p201pc.z) obj2;
                kotlin.reflect.jvm.internal.impl.name.c fqName2 = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                kotlin.jvm.internal.h.g(fqName2, "fqName");
                p201pc.E e10 = zVar3.f37317g;
                kotlin.reflect.jvm.internal.impl.storage.k storageManager = zVar3.f37314d;
                ((D) e10).getClass();
                kotlin.jvm.internal.h.g(storageManager, "storageManager");
                return new p201pc.w(zVar3, fqName2, storageManager);
            case 21:
                InterfaceC1962c interfaceC1962c = (InterfaceC1962c) obj;
                if (interfaceC1962c == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
                }
                ((uc.a) obj2).c.b(interfaceC1962c);
                return mVar;
            case 22:
                p266vc.c cVar2 = (p266vc.c) obj2;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e annotation6 = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e) obj;
                kotlin.jvm.internal.h.g(annotation6, "annotation");
                kotlin.reflect.jvm.internal.impl.name.h hVar2 = uc.c.f37845a;
                return uc.c.b(cVar2.f37989a, annotation6, cVar2.c);
            case 23:
                Y6.a aVar6 = (Y6.a) obj2;
                x typeParameter = (x) obj;
                kotlin.jvm.internal.h.g(typeParameter, "typeParameter");
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) aVar6.f6288d;
                InterfaceC1970k interfaceC1970k = (InterfaceC1970k) aVar6.c;
                Integer num = (Integer) linkedHashMap3.get(typeParameter);
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                U2.a aVar7 = (U2.a) aVar6.f6287b;
                kotlin.jvm.internal.h.g(aVar7, "<this>");
                return new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.G(com.bumptech.glide.e.m(new U2.a((p266vc.a) aVar7.f5075b, aVar6, aVar7.f5076d), interfaceC1970k.getAnnotations()), typeParameter, aVar6.f6286a + iIntValue, interfaceC1970k);
            case 24:
                p222ra.c cVar3 = (p222ra.c) obj2;
                p307zc.a it10 = (p307zc.a) obj;
                kotlin.jvm.internal.h.g(it10, "it");
                kotlin.reflect.jvm.internal.impl.load.java.s sVar = it10.f39611b;
                Pc.b receiver = it10.f39610a;
                if (cVar3.f37528b && receiver != null) {
                    kotlin.jvm.internal.h.g(receiver, "$receiver");
                    if (!(receiver instanceof AbstractC2037w)) {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(receiver);
                        sb4.append(", ");
                        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb4).toString());
                    }
                    if (receiver instanceof p273wc.h) {
                        return null;
                    }
                }
                if (receiver == null) {
                    return null;
                }
                A aH = kotlin.reflect.jvm.internal.impl.types.checker.h.h(receiver);
                if (aH == null && ((abstractC2032qG = kotlin.reflect.jvm.internal.impl.types.checker.h.g(receiver)) == null || (aH = kotlin.reflect.jvm.internal.impl.types.checker.h.N(abstractC2032qG)) == null)) {
                    aH = kotlin.reflect.jvm.internal.impl.types.checker.h.h(receiver);
                    kotlin.jvm.internal.h.d(aH);
                }
                K kW = kotlin.reflect.jvm.internal.impl.types.checker.h.W(aH);
                if (kW == null) {
                    return null;
                }
                if (!(kW instanceof K)) {
                    StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb5.append(kW);
                    sb5.append(", ");
                    throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, kW.getClass(), sb5).toString());
                }
                List parameters = kW.getParameters();
                kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
                kotlin.jvm.internal.h.g(receiver, "$receiver");
                if (!(receiver instanceof AbstractC2037w)) {
                    StringBuilder sb6 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb6.append(receiver);
                    sb6.append(", ");
                    throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb6).toString());
                }
                List listP = ((AbstractC2037w) receiver).p();
                Iterator it11 = parameters.iterator();
                Iterator it12 = listP.iterator();
                ArrayList arrayList3 = new ArrayList(Math.min(kotlin.collections.u.h0(parameters), kotlin.collections.u.h0(listP)));
                while (it11.hasNext() && it12.hasNext()) {
                    Object next4 = it11.next();
                    Pc.e eVar = (Pc.e) it12.next();
                    Q q10 = (Q) next4;
                    if (kotlin.reflect.jvm.internal.impl.types.checker.h.K(eVar)) {
                        aVar2 = new p307zc.a(null, sVar, q10);
                    } else {
                        W wR = kotlin.reflect.jvm.internal.impl.types.checker.h.r(eVar);
                        aVar2 = new p307zc.a(wR, ((p266vc.a) ((U2.a) cVar3.f37529d).f5075b).f37981q.b(sVar, wR.getAnnotations()), q10);
                    }
                    arrayList3.add(aVar2);
                }
                return arrayList3;
            default:
                InterfaceC1962c it13 = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(it13, "it");
                AbstractC2037w type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it13.N().get(((P) ((kotlin.reflect.jvm.internal.impl.descriptors.U) obj2)).f37219g))).getType();
                kotlin.jvm.internal.h.f(type2, "getType(...)");
                return type2;
        }
    }
}
