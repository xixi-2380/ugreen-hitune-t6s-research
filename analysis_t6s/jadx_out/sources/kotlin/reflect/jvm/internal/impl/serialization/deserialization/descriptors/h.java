package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.ugreen.iot.ui.dialog.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.types.checker.g f34678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34680i;
    public final /* synthetic */ j j;

    public h(j jVar, kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        this.j = jVar;
        w wVar = jVar.f34689l;
        ProtoBuf$Class protoBuf$Class = jVar.f34684e;
        List<ProtoBuf$Function> functionList = protoBuf$Class.getFunctionList();
        kotlin.jvm.internal.h.f(functionList, "getFunctionList(...)");
        List<ProtoBuf$Property> propertyList = protoBuf$Class.getPropertyList();
        kotlin.jvm.internal.h.f(propertyList, "getPropertyList(...)");
        List<ProtoBuf$TypeAlias> typeAliasList = protoBuf$Class.getTypeAliasList();
        kotlin.jvm.internal.h.f(typeAliasList, "getTypeAliasList(...)");
        List<Integer> nestedClassNameList = protoBuf$Class.getNestedClassNameList();
        kotlin.jvm.internal.h.f(nestedClassNameList, "getNestedClassNameList(...)");
        Dc.f fVar = (Dc.f) jVar.f34689l.f28655b;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(nestedClassNameList));
        Iterator<T> it = nestedClassNameList.iterator();
        while (it.hasNext()) {
            arrayList.add(p095h3.d.y(fVar, ((Number) it.next()).intValue()));
        }
        super(wVar, functionList, propertyList, typeAliasList, new e(arrayList, 0));
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a;
        this.f34678g = gVar;
        kotlin.reflect.jvm.internal.impl.storage.k kVar = lVar.f34749a;
        f fVar2 = new f(this, 0);
        kVar.getClass();
        this.f34679h = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, fVar2);
        kotlin.reflect.jvm.internal.impl.storage.k kVar2 = lVar.f34749a;
        f fVar3 = new f(this, 1);
        kVar2.getClass();
        this.f34680i = new kotlin.reflect.jvm.internal.impl.storage.i(kVar2, fVar3);
    }

    @Override // Lc.o, Lc.p
    public final Collection a(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return (Collection) this.f34679h.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p, Lc.o, Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        s(name, location);
        return super.c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p, Lc.o, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        InterfaceC1964e interfaceC1964e;
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        s(name, location);
        i iVar = this.j.f34693p;
        return (iVar == null || (interfaceC1964e = (InterfaceC1964e) ((kotlin.reflect.jvm.internal.impl.storage.j) iVar.f34682b).invoke(name)) == null) ? super.d(name, location) : interfaceC1964e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p, Lc.o, Lc.n
    public final Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        s(name, location);
        return super.e(name, location);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final void h(ArrayList arrayList, Function1 function1) {
        ?? arrayList2;
        i iVar = this.j.f34693p;
        if (iVar != null) {
            Set<kotlin.reflect.jvm.internal.impl.name.h> setKeySet = ((LinkedHashMap) iVar.f34681a).keySet();
            arrayList2 = new ArrayList();
            for (kotlin.reflect.jvm.internal.impl.name.h name : setKeySet) {
                kotlin.jvm.internal.h.g(name, "name");
                InterfaceC1964e interfaceC1964e = (InterfaceC1964e) ((kotlin.reflect.jvm.internal.impl.storage.j) iVar.f34682b).invoke(name);
                if (interfaceC1964e != null) {
                    arrayList2.add(interfaceC1964e);
                }
            }
        } else {
            arrayList2 = 0;
        }
        if (arrayList2 == 0) {
            arrayList2 = EmptyList.INSTANCE;
        }
        arrayList.addAll(arrayList2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final void j(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f34680i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC2037w) it.next()).M().e(name, NoLookupLocation.FOR_ALREADY_TRACKED));
        }
        w wVar = this.f34713b;
        arrayList.addAll(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34759n.a(name, this.j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((kotlin.reflect.jvm.internal.impl.types.checker.n) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34762q).f34869d.h(name, arrayList2, arrayList3, this.j, new g(arrayList, 0));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final void k(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f34680i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC2037w) it.next()).M().c(name, NoLookupLocation.FOR_ALREADY_TRACKED));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((kotlin.reflect.jvm.internal.impl.types.checker.n) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).f34762q).f34869d.h(name, arrayList2, arrayList3, this.j, new g(arrayList, 0));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final kotlin.reflect.jvm.internal.impl.name.b l(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        return this.j.f34687h.d(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final Set n() {
        List listR = this.j.f34691n.r();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            Set setF = ((AbstractC2037w) it.next()).M().f();
            if (setF == null) {
                return null;
            }
            y.l0(setF, linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final Set o() {
        j jVar = this.j;
        List listR = jVar.f34691n.r();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            y.l0(((AbstractC2037w) it.next()).M().b(), linkedHashSet);
        }
        linkedHashSet.addAll(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).f34759n.e(jVar));
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final Set p() {
        List listR = this.j.f34691n.r();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            y.l0(((AbstractC2037w) it.next()).M().g(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final boolean r(s sVar) {
        return ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).f34760o.b(this.j, sVar);
    }

    public final void s(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        com.ugreen.unisdk.h6magic.custom.ota.a.Y(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).f34756i, location, this.j, name);
    }
}
