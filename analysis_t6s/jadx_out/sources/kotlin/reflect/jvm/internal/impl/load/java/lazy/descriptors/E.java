package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E extends F {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f34192p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j f34193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f34194o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(U2.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jClass, j jVar) {
        super(aVar, null);
        kotlin.jvm.internal.h.g(jClass, "jClass");
        this.f34193n = jClass;
        this.f34194o = jVar;
    }

    public static J v(J j) {
        if (j.getKind().isReal()) {
            return j;
        }
        Collection collectionH = j.h();
        kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
        Collection<J> collection = collectionH;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(collection));
        for (J j2 : collection) {
            kotlin.jvm.internal.h.d(j2);
            arrayList.add(v(j2));
        }
        return (J) kotlin.collections.s.T0(kotlin.collections.s.y0(arrayList));
    }

    @Override // Lc.o, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set h(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set i(Lc.f kindFilter, Lc.k kVar) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        Set setI1 = kotlin.collections.s.i1(((InterfaceC1990c) this.f34183e.invoke()).a());
        j jVar = this.f34194o;
        E eX = R5.a.x(jVar);
        Set setB = eX != null ? eX.b() : null;
        if (setB == null) {
            setB = EmptySet.INSTANCE;
        }
        setI1.addAll(setB);
        if (this.f34193n.f34110a.isEnum()) {
            setI1.addAll(kotlin.collections.t.b0(p152lc.o.c, p152lc.o.f35749a));
        }
        U2.a aVar = this.f34181b;
        setI1.addAll(((Jc.a) ((p266vc.a) aVar.f5075b).x).g(jVar, aVar));
        return setI1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final void j(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        U2.a aVar = this.f34181b;
        ((Jc.a) ((p266vc.a) aVar.f5075b).x).d(this.f34194o, name, arrayList, aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final InterfaceC1990c k() {
        return new C1988a(this.f34193n, m.f34239d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final void m(LinkedHashSet linkedHashSet, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        j jVar = this.f34194o;
        E eX = R5.a.x(jVar);
        Collection collectionJ1 = eX == null ? EmptySet.INSTANCE : kotlin.collections.s.j1(eX.e(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        p266vc.a aVar = (p266vc.a) this.f34181b.f5075b;
        linkedHashSet.addAll(p000a.a.n0(name, collectionJ1, linkedHashSet, this.f34194o, aVar.f37972f, ((kotlin.reflect.jvm.internal.impl.types.checker.n) aVar.f37985u).f34869d));
        if (this.f34193n.f34110a.isEnum()) {
            if (name.equals(p152lc.o.c)) {
                linkedHashSet.add(Gc.p.i(jVar));
            } else if (name.equals(p152lc.o.f35749a)) {
                linkedHashSet.add(Gc.p.j(jVar));
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.F, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final void n(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Gc.o oVar = new Gc.o(name, 8);
        j jVar = this.f34194o;
        Vc.k.g(kotlin.reflect.full.a.H(jVar), C.f34189a, new D(jVar, linkedHashSet, oVar));
        boolean zIsEmpty = arrayList.isEmpty();
        U2.a aVar = this.f34181b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                J jV = v((J) obj);
                Object arrayList2 = linkedHashMap.get(jV);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(jV, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
                kotlin.collections.y.l0(p000a.a.n0(name, collection, arrayList, this.f34194o, aVar2.f37972f, ((kotlin.reflect.jvm.internal.impl.types.checker.n) aVar2.f37985u).f34869d), arrayList3);
            }
            arrayList.addAll(arrayList3);
        } else {
            p266vc.a aVar3 = (p266vc.a) aVar.f5075b;
            arrayList.addAll(p000a.a.n0(name, linkedHashSet, arrayList, this.f34194o, aVar3.f37972f, ((kotlin.reflect.jvm.internal.impl.types.checker.n) aVar3.f37985u).f34869d));
        }
        if (this.f34193n.f34110a.isEnum() && name.equals(p152lc.o.f35750b)) {
            Vc.k.b(arrayList, Gc.p.h(jVar));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set o(Lc.f kindFilter) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        Set setI1 = kotlin.collections.s.i1(((InterfaceC1990c) this.f34183e.invoke()).c());
        m mVar = m.f34240e;
        j jVar = this.f34194o;
        Vc.k.g(kotlin.reflect.full.a.H(jVar), C.f34189a, new D(jVar, setI1, mVar));
        if (this.f34193n.f34110a.isEnum()) {
            setI1.add(p152lc.o.f35750b);
        }
        return setI1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final InterfaceC1969j q() {
        return this.f34194o;
    }
}
