package p165mc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptySet;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.text.q;
import kotlin.text.x;
import p187oc.c;
import p201pc.w;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f35946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1982x f35947b;

    public a(k kVar, z module) {
        h.g(module, "module");
        this.f35946a = kVar;
        this.f35947b = module;
    }

    @Override // p187oc.c
    public final Collection a(kotlin.reflect.jvm.internal.impl.name.c packageFqName) {
        h.g(packageFqName, "packageFqName");
        return EmptySet.INSTANCE;
    }

    @Override // p187oc.c
    public final boolean b(kotlin.reflect.jvm.internal.impl.name.c packageFqName, kotlin.reflect.jvm.internal.impl.name.h name) {
        h.g(packageFqName, "packageFqName");
        h.g(name, "name");
        String strB = name.b();
        h.f(strB, "asString(...)");
        return (x.v0(strB, "Function", false) || x.v0(strB, "KFunction", false) || x.v0(strB, "SuspendFunction", false) || x.v0(strB, "KSuspendFunction", false)) && m.c.a(strB, packageFqName) != null;
    }

    @Override // p187oc.c
    public final InterfaceC1964e c(b classId) {
        kotlin.reflect.jvm.internal.impl.name.c cVar;
        l lVarA;
        h.g(classId, "classId");
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = classId.f34442b;
        if (classId.c || !cVar2.e().d()) {
            return null;
        }
        String strB = cVar2.b();
        if (!q.z0(strB, "Function", false) || (lVarA = m.c.a(strB, (cVar = classId.f34441a))) == null) {
            return null;
        }
        k kVar = lVarA.f35957a;
        int i3 = lVarA.f35958b;
        List list = (List) ve.a.G(((w) this.f35947b.s0(cVar)).f37306f, w.f37303i[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (s.E0(arrayList2) == null) {
            return new c(this.f35946a, (kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) s.C0(arrayList), kVar, i3);
        }
        throw new ClassCastException();
    }
}
