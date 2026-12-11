package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1995a;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o {
    public static final /* synthetic */ y[] j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f34704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f34705b;
    public final LinkedHashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f34711i;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        j = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(o.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), lVar.h(new PropertyReference1Impl(lVar.b(o.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};
    }

    public o(p pVar, List list, List list2, List list3) {
        this.f34711i = pVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            kotlin.reflect.jvm.internal.impl.name.h hVarY = p095h3.d.y((Dc.f) pVar.f34713b.f28655b, ((ProtoBuf$Function) ((kotlin.reflect.jvm.internal.impl.protobuf.y) obj)).getName());
            Object arrayList = linkedHashMap.get(hVarY);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(hVarY, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f34704a = c(linkedHashMap);
        p pVar2 = this.f34711i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : list2) {
            kotlin.reflect.jvm.internal.impl.name.h hVarY2 = p095h3.d.y((Dc.f) pVar2.f34713b.f28655b, ((ProtoBuf$Property) ((kotlin.reflect.jvm.internal.impl.protobuf.y) obj2)).getName());
            Object arrayList2 = linkedHashMap2.get(hVarY2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(hVarY2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        this.f34705b = c(linkedHashMap2);
        ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34711i.f34713b.f28654a).c.getClass();
        p pVar3 = this.f34711i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj3 : list3) {
            kotlin.reflect.jvm.internal.impl.name.h hVarY3 = p095h3.d.y((Dc.f) pVar3.f34713b.f28655b, ((ProtoBuf$TypeAlias) ((kotlin.reflect.jvm.internal.impl.protobuf.y) obj3)).getName());
            Object arrayList3 = linkedHashMap3.get(hVarY3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap3.put(hVarY3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        this.c = c(linkedHashMap3);
        this.f34706d = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34711i.f34713b.f28654a).f34749a.c(new m(this, 0));
        this.f34707e = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34711i.f34713b.f28654a).f34749a.c(new m(this, 1));
        this.f34708f = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34711i.f34713b.f28654a).f34749a.d(new m(this, 2));
        p pVar4 = this.f34711i;
        kotlin.reflect.jvm.internal.impl.storage.k kVar = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) pVar4.f34713b.f28654a).f34749a;
        n nVar = new n(this, pVar4, 0);
        kVar.getClass();
        this.f34709g = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, nVar);
        p pVar5 = this.f34711i;
        kotlin.reflect.jvm.internal.impl.storage.k kVar2 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) pVar5.f34713b.f28654a).f34749a;
        n nVar2 = new n(this, pVar5, 1);
        kVar2.getClass();
        this.f34710h = new kotlin.reflect.jvm.internal.impl.storage.i(kVar2, nVar2);
    }

    public static LinkedHashMap c(LinkedHashMap linkedHashMap) throws IOException {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(E.M(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ((AbstractC1995a) it.next()).writeDelimitedTo(byteArrayOutputStream);
                arrayList.add(kotlin.m.f33901a);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }

    public final Collection a(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return !((Set) ve.a.G(this.f34709g, j[0])).contains(name) ? EmptyList.INSTANCE : (Collection) this.f34706d.invoke(name);
    }

    public final Collection b(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return !((Set) ve.a.G(this.f34710h, j[1])).contains(name) ? EmptyList.INSTANCE : (Collection) this.f34707e.invoke(name);
    }
}
