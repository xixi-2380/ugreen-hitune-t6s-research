package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.J;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1985a {
    public static final LinkedHashMap c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f34149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f34150b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String javaTarget = annotationQualifierApplicabilityType.getJavaTarget();
            if (linkedHashMap.get(javaTarget) == null) {
                linkedHashMap.put(javaTarget, annotationQualifierApplicabilityType);
            }
        }
        c = linkedHashMap;
    }

    public C1985a(r javaTypeEnhancementState) {
        kotlin.jvm.internal.h.g(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f34149a = javaTypeEnhancementState;
        this.f34150b = new ConcurrentHashMap();
    }

    public static ArrayList a(Object obj, boolean z10) {
        p177nc.b bVar = (p177nc.b) obj;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        Map mapA = bVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapA.entrySet()) {
            kotlin.collections.y.l0((!z10 || kotlin.jvm.internal.h.b((kotlin.reflect.jvm.internal.impl.name.h) entry.getKey(), v.f34300b)) ? j((kotlin.reflect.jvm.internal.impl.resolve.constants.g) entry.getValue()) : EmptyList.INSTANCE, arrayList);
        }
        return arrayList;
    }

    public static Object c(Object obj, kotlin.reflect.jvm.internal.impl.name.c cVar) {
        for (Object obj2 : e(obj)) {
            if (kotlin.jvm.internal.h.b(d(obj2), cVar)) {
                return obj2;
            }
        }
        return null;
    }

    public static kotlin.reflect.jvm.internal.impl.name.c d(Object obj) {
        p177nc.b bVar = (p177nc.b) obj;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        return bVar.c();
    }

    public static Iterable e(Object obj) {
        p177nc.g annotations;
        p177nc.b bVar = (p177nc.b) obj;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        InterfaceC1964e interfaceC1964eD = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.d(bVar);
        return (interfaceC1964eD == null || (annotations = interfaceC1964eD.getAnnotations()) == null) ? EmptyList.INSTANCE : annotations;
    }

    public static boolean f(Object obj, kotlin.reflect.jvm.internal.impl.name.c cVar) {
        Iterable iterableE = e(obj);
        if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
            return false;
        }
        Iterator it = iterableE.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.h.b(d(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    public static List j(kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar) {
        if (!(gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b)) {
            return gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.i ? kotlin.reflect.full.a.H(((kotlin.reflect.jvm.internal.impl.resolve.constants.i) gVar).c.c()) : EmptyList.INSTANCE;
        }
        Iterable iterable = (Iterable) ((kotlin.reflect.jvm.internal.impl.resolve.constants.b) gVar).f34629a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            kotlin.collections.y.l0(j((kotlin.reflect.jvm.internal.impl.resolve.constants.g) it.next()), arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.util.Map] */
    public final s b(s sVar, p177nc.g annotations) {
        boolean z10;
        l lVar;
        ReportLevel reportLevelH;
        l lVar2;
        Object objC;
        Object next;
        Pair pair;
        boolean z11;
        int i3;
        p307zc.f fVarA;
        kotlin.jvm.internal.h.g(annotations, "annotations");
        r rVar = this.f34149a;
        if (!rVar.c) {
            ArrayList<l> arrayList = new ArrayList();
            Iterator it = annotations.iterator();
            while (true) {
                z10 = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                l lVar3 = null;
                if (rVar.c || (lVar = (l) m.f34279e.get(d(next2))) == null) {
                    lVar2 = null;
                } else {
                    kotlin.reflect.jvm.internal.impl.name.c cVarD = d(next2);
                    if (cVarD == null || !m.c.containsKey(cVarD)) {
                        reportLevelH = h(next2);
                        if (reportLevelH == null) {
                            reportLevelH = rVar.f34290a.f34293a;
                        }
                    } else {
                        reportLevelH = (ReportLevel) rVar.f34291b.invoke(cVarD);
                    }
                    if (reportLevelH == ReportLevel.IGNORE) {
                        reportLevelH = null;
                    }
                    if (reportLevelH == null) {
                        lVar2 = null;
                    } else {
                        p307zc.f fVarA2 = p307zc.f.a(lVar.f34175a, null, reportLevelH.isWarning(), 1);
                        Collection qualifierApplicabilityTypes = lVar.f34176b;
                        boolean z12 = lVar.c;
                        kotlin.jvm.internal.h.g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
                        lVar2 = new l(fVarA2, qualifierApplicabilityTypes, z12);
                    }
                }
                if (lVar2 != null) {
                    lVar3 = lVar2;
                } else {
                    if (rVar.f34290a.f34296e || (objC = c(next2, w.f34317f)) == null) {
                        pair = null;
                    } else {
                        Iterator it2 = e(next2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (i(next) == null);
                        if (next == null) {
                            pair = null;
                        } else {
                            ArrayList arrayListA = a(objC, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = arrayListA.iterator();
                            while (it3.hasNext()) {
                                AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = (AnnotationQualifierApplicabilityType) c.get((String) it3.next());
                                if (annotationQualifierApplicabilityType != null) {
                                    linkedHashSet.add(annotationQualifierApplicabilityType);
                                }
                            }
                            if (linkedHashSet.contains(AnnotationQualifierApplicabilityType.TYPE_USE)) {
                                Set setU0 = kotlin.collections.p.U0(AnnotationQualifierApplicabilityType.values());
                                AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                                kotlin.jvm.internal.h.g(setU0, "<this>");
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet(E.M(setU0.size()));
                                boolean z13 = false;
                                for (Object obj : setU0) {
                                    if (z13 || !kotlin.jvm.internal.h.b(obj, annotationQualifierApplicabilityType2)) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                        z13 = true;
                                    }
                                    if (z11) {
                                        linkedHashSet2.add(obj);
                                    }
                                }
                                linkedHashSet = J.V(linkedHashSet2, linkedHashSet);
                            }
                            pair = new Pair(next, linkedHashSet);
                        }
                    }
                    if (pair != null) {
                        Object extractNullability = pair.component1();
                        Set set = (Set) pair.component2();
                        ReportLevel reportLevelH2 = h(next2);
                        if (reportLevelH2 == null && (reportLevelH2 = h(extractNullability)) == null) {
                            reportLevelH2 = rVar.f34290a.f34293a;
                        }
                        if (!reportLevelH2.isIgnore()) {
                            kotlin.jvm.internal.h.g(extractNullability, "$this$extractNullability");
                            p307zc.f fVarG = g(extractNullability, false);
                            if (fVarG != null) {
                                fVarA = fVarG;
                            } else {
                                Object objI = i(extractNullability);
                                if (objI != null) {
                                    ReportLevel reportLevelH3 = h(extractNullability);
                                    if (reportLevelH3 == null) {
                                        reportLevelH3 = rVar.f34290a.f34293a;
                                    }
                                    if (!reportLevelH3.isIgnore()) {
                                        p307zc.f fVarG2 = g(objI, false);
                                        if (fVarG2 != null) {
                                            i3 = 1;
                                            fVarA = p307zc.f.a(fVarG2, null, reportLevelH3.isWarning(), 1);
                                        } else {
                                            i3 = 1;
                                            fVarA = null;
                                        }
                                    }
                                    if (fVarA != null) {
                                        lVar3 = new l(p307zc.f.a(fVarA, null, reportLevelH2.isWarning(), i3), set);
                                    }
                                }
                                fVarA = null;
                            }
                            i3 = 1;
                            if (fVarA != null) {
                                lVar3 = new l(p307zc.f.a(fVarA, null, reportLevelH2.isWarning(), i3), set);
                            }
                        }
                    }
                }
                if (lVar3 != null) {
                    arrayList.add(lVar3);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(AnnotationQualifierApplicabilityType.class);
                for (l lVar4 : arrayList) {
                    for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 : lVar4.f34176b) {
                        enumMap.containsKey(annotationQualifierApplicabilityType3);
                        enumMap.put(annotationQualifierApplicabilityType3, lVar4);
                    }
                }
                EnumMap enumMap2 = sVar != null ? new EnumMap(sVar.f34292a) : new EnumMap(AnnotationQualifierApplicabilityType.class);
                for (Map.Entry entry : enumMap.entrySet()) {
                    AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType4 = (AnnotationQualifierApplicabilityType) entry.getKey();
                    l lVar5 = (l) entry.getValue();
                    if (lVar5 != null) {
                        enumMap2.put(annotationQualifierApplicabilityType4, lVar5);
                        z10 = true;
                    }
                }
                if (z10) {
                    return new s(enumMap2);
                }
            }
        }
        return sVar;
    }

    public final p307zc.f g(Object obj, boolean z10) {
        NullabilityQualifier nullabilityQualifier;
        kotlin.reflect.jvm.internal.impl.name.c cVarD = d(obj);
        if (cVarD == null) {
            return null;
        }
        ReportLevel reportLevel = (ReportLevel) this.f34149a.f34291b.invoke(cVarD);
        if (reportLevel.isIgnore()) {
            return null;
        }
        if (w.k.contains(cVarD)) {
            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        } else if (w.f34321l.contains(cVarD)) {
            nullabilityQualifier = NullabilityQualifier.NULLABLE;
        } else if (w.f34322m.contains(cVarD)) {
            nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
        } else {
            if (!cVarD.equals(w.f34318g)) {
                return null;
            }
            String str = (String) kotlin.collections.s.D0(a(obj, false));
            if (str != null) {
                switch (str) {
                    case "MAYBE":
                    case "NEVER":
                        if (!str.equals("MAYBE")) {
                            return null;
                        }
                        nullabilityQualifier = NullabilityQualifier.NULLABLE;
                        break;
                    case "UNKNOWN":
                        nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
                        break;
                    case "ALWAYS":
                        if (!str.equals("ALWAYS")) {
                            return null;
                        }
                        nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                        break;
                    default:
                        return null;
                }
            } else {
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
        }
        return new p307zc.f(nullabilityQualifier, reportLevel.isWarning() || z10);
    }

    public final ReportLevel h(Object obj) {
        String str;
        r rVar = this.f34149a;
        ReportLevel reportLevel = (ReportLevel) rVar.f34290a.c.get(d(obj));
        if (reportLevel != null) {
            return reportLevel;
        }
        Object objC = c(obj, w.f34326q);
        if (objC == null || (str = (String) kotlin.collections.s.D0(a(objC, false))) == null) {
            return null;
        }
        ReportLevel reportLevel2 = rVar.f34290a.f34294b;
        if (reportLevel2 != null) {
            return reportLevel2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return ReportLevel.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return ReportLevel.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return ReportLevel.WARN;
        }
        return null;
    }

    public final Object i(Object annotation) {
        Object objI;
        kotlin.jvm.internal.h.g(annotation, "annotation");
        if (!this.f34149a.f34290a.f34296e) {
            if (kotlin.collections.s.x0(d(annotation), w.j) || f(annotation, w.f34315d)) {
                return annotation;
            }
            if (f(annotation, w.f34316e)) {
                InterfaceC1964e interfaceC1964eD = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.d((p177nc.b) annotation);
                kotlin.jvm.internal.h.d(interfaceC1964eD);
                ConcurrentHashMap concurrentHashMap = this.f34150b;
                Object obj = concurrentHashMap.get(interfaceC1964eD);
                if (obj != null) {
                    return obj;
                }
                Iterator it = e(annotation).iterator();
                do {
                    if (!it.hasNext()) {
                        objI = null;
                        break;
                    }
                    objI = i(it.next());
                } while (objI == null);
                if (objI != null) {
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC1964eD, objI);
                    return objPutIfAbsent == null ? objI : objPutIfAbsent;
                }
            }
        }
        return null;
    }
}
