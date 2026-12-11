package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1988a implements InterfaceC1990c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j f34197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f34198b;
    public final Gc.o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f34199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f34200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f34201f;

    public C1988a(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jClass, Function1 function1) {
        kotlin.jvm.internal.h.g(jClass, "jClass");
        this.f34197a = jClass;
        this.f34198b = function1;
        Gc.o oVar = new Gc.o(this, 6);
        this.c = oVar;
        kotlin.sequences.h hVarT = kotlin.sequences.m.T(kotlin.collections.s.u0(jClass.e()), oVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.sequences.f fVar = new kotlin.sequences.f(hVarT);
        while (fVar.hasNext()) {
            Object next = fVar.next();
            kotlin.reflect.jvm.internal.impl.name.h hVarC = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) next).c();
            Object arrayList = linkedHashMap.get(hVarC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(hVarC, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.f34199d = linkedHashMap;
        kotlin.sequences.h hVarT2 = kotlin.sequences.m.T(kotlin.collections.s.u0(this.f34197a.c()), this.f34198b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        kotlin.sequences.f fVar2 = new kotlin.sequences.f(hVarT2);
        while (fVar2.hasNext()) {
            Object next2 = fVar2.next();
            linkedHashMap2.put(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) next2).c(), next2);
        }
        this.f34200e = linkedHashMap2;
        ArrayList arrayListG = this.f34197a.g();
        Function1 function2 = this.f34198b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListG) {
            if (((Boolean) function2.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iM = kotlin.collections.E.M(kotlin.collections.u.h0(arrayList2));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM < 16 ? 16 : iM);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v) obj2).c(), obj2);
        }
        this.f34201f = linkedHashMap3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC1990c
    public final Set a() {
        kotlin.sequences.h hVarT = kotlin.sequences.m.T(kotlin.collections.s.u0(this.f34197a.e()), this.c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        kotlin.sequences.f fVar = new kotlin.sequences.f(hVarT);
        while (fVar.hasNext()) {
            linkedHashSet.add(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) fVar.next()).c());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC1990c
    public final Set b() {
        return this.f34201f.keySet();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC1990c
    public final Set c() {
        kotlin.sequences.h hVarT = kotlin.sequences.m.T(kotlin.collections.s.u0(this.f34197a.c()), this.f34198b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        kotlin.sequences.f fVar = new kotlin.sequences.f(hVarT);
        while (fVar.hasNext()) {
            linkedHashSet.add(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) fVar.next()).c());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC1990c
    public final Collection d(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        List list = (List) this.f34199d.get(name);
        return list != null ? list : EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC1990c
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v e(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        return (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v) this.f34201f.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC1990c
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p f(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        return (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) this.f34200e.get(name);
    }
}
