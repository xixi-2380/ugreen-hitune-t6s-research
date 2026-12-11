package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import p129jc.C1905b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends F {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t f34265n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final r f34266o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.h f34267p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34268q;

    public w(U2.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t tVar, r rVar) {
        super(aVar, null);
        this.f34265n = tVar;
        this.f34266o = rVar;
        kotlin.reflect.jvm.internal.impl.storage.n nVar = ((p266vc.a) aVar.f5075b).f37968a;
        C1905b c1905b = new C1905b(7, aVar, this);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.f34267p = new kotlin.reflect.jvm.internal.impl.storage.h(kVar, c1905b);
        this.f34268q = ((kotlin.reflect.jvm.internal.impl.storage.k) nVar).d(new Gc.k(4, this, aVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B, Lc.o, Lc.p
    public final Collection a(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        if (!kindFilter.a(Lc.f.f3242l | Lc.f.f3237e)) {
            return EmptyList.INSTANCE;
        }
        Iterable iterable = (Iterable) this.f34182d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC1969j interfaceC1969j = (InterfaceC1969j) obj;
            if (interfaceC1969j instanceof InterfaceC1964e) {
                kotlin.reflect.jvm.internal.impl.name.h name = ((InterfaceC1964e) interfaceC1969j).getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B, Lc.o, Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return EmptyList.INSTANCE;
    }

    @Override // Lc.o, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return v(name, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set h(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        if (!kindFilter.a(Lc.f.f3237e)) {
            return EmptySet.INSTANCE;
        }
        Set set = (Set) this.f34267p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(kotlin.reflect.jvm.internal.impl.name.h.e((String) it.next()));
            }
            return hashSet;
        }
        this.f34265n.getClass();
        EmptyList<kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j> emptyList = EmptyList.INSTANCE;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar : emptyList) {
            jVar.getClass();
            kotlin.reflect.jvm.internal.impl.name.h hVarF = LightClassOriginKind.SOURCE == null ? null : jVar.f();
            if (hVarF != null) {
                linkedHashSet.add(hVarF);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set i(Lc.f kindFilter, Lc.k kVar) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final InterfaceC1990c k() {
        return C1989b.f34202a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final void m(LinkedHashSet linkedHashSet, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set o(Lc.f kindFilter) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final InterfaceC1969j q() {
        return this.f34266o;
    }

    public final InterfaceC1964e v(kotlin.reflect.jvm.internal.impl.name.h name, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar) {
        kotlin.reflect.jvm.internal.impl.name.h hVar = kotlin.reflect.jvm.internal.impl.name.j.f34456a;
        kotlin.jvm.internal.h.g(name, "name");
        String strB = name.b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        if (strB.length() <= 0 || name.f34453b) {
            return null;
        }
        Set set = (Set) this.f34267p.invoke();
        if (jVar == null && set != null && !set.contains(name.b())) {
            return null;
        }
        return (InterfaceC1964e) this.f34268q.invoke(new s(name, jVar));
    }

    public final Fc.f w() {
        kotlin.jvm.internal.h.g(((p266vc.a) this.f34181b.f5075b).f37970d.c().c, "<this>");
        return Fc.f.f2078g;
    }
}
