package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.ugreen.iot.ui.dialog.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p extends Lc.o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f34712f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f34713b;
    public final o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.h f34715e;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34712f = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(p.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), lVar.h(new PropertyReference1Impl(lVar.b(p.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};
    }

    public p(w c, List list, List list2, List list3, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(c, "c");
        this.f34713b = c;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) c.f28654a;
        lVar.c.getClass();
        this.c = new o(this, list, list2, list3);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = lVar.f34749a;
        e eVar = new e(aVar, 2);
        kVar.getClass();
        this.f34714d = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, eVar);
        e eVar2 = new e(this, 3);
        kVar.getClass();
        this.f34715e = new kotlin.reflect.jvm.internal.impl.storage.h(kVar, eVar2);
    }

    @Override // Lc.o, Lc.n
    public final Set b() {
        return (Set) ve.a.G(this.c.f34709g, o.j[0]);
    }

    @Override // Lc.o, Lc.n
    public Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return this.c.b(name, location);
    }

    @Override // Lc.o, Lc.p
    public InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        if (q(name)) {
            return ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).b(l(name));
        }
        o oVar = this.c;
        if (!oVar.c.keySet().contains(name)) {
            return null;
        }
        oVar.getClass();
        return (P) oVar.f34708f.invoke(name);
    }

    @Override // Lc.o, Lc.n
    public Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return this.c.a(name, location);
    }

    @Override // Lc.o, Lc.n
    public final Set f() {
        y p3 = f34712f[1];
        kotlin.reflect.jvm.internal.impl.storage.h hVar = this.f34715e;
        kotlin.jvm.internal.h.g(hVar, "<this>");
        kotlin.jvm.internal.h.g(p3, "p");
        return (Set) hVar.invoke();
    }

    @Override // Lc.o, Lc.n
    public final Set g() {
        return (Set) ve.a.G(this.c.f34710h, o.j[1]);
    }

    public abstract void h(ArrayList arrayList, Function1 function1);

    public final List i(Lc.f kindFilter, Function1 function1, NoLookupLocation location) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.h.g(location, "location");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.a(Lc.f.f3238f)) {
            h(arrayList, function1);
        }
        o oVar = this.c;
        oVar.getClass();
        boolean zA = kindFilter.a(Lc.f.j);
        Gc.h hVar = Gc.h.f2329b;
        if (zA) {
            Set<kotlin.reflect.jvm.internal.impl.name.h> set = (Set) ve.a.G(oVar.f34710h, o.j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (kotlin.reflect.jvm.internal.impl.name.h hVar2 : set) {
                if (((Boolean) function1.invoke(hVar2)).booleanValue()) {
                    arrayList2.addAll(oVar.b(hVar2, location));
                }
            }
            x.k0(arrayList2, hVar);
            arrayList.addAll(arrayList2);
        }
        if (kindFilter.a(Lc.f.f3241i)) {
            Set<kotlin.reflect.jvm.internal.impl.name.h> set2 = (Set) ve.a.G(oVar.f34709g, o.j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (kotlin.reflect.jvm.internal.impl.name.h hVar3 : set2) {
                if (((Boolean) function1.invoke(hVar3)).booleanValue()) {
                    arrayList3.addAll(oVar.a(hVar3, location));
                }
            }
            x.k0(arrayList3, hVar);
            arrayList.addAll(arrayList3);
        }
        if (kindFilter.a(Lc.f.f3242l)) {
            for (kotlin.reflect.jvm.internal.impl.name.h hVar4 : m()) {
                if (((Boolean) function1.invoke(hVar4)).booleanValue()) {
                    Vc.k.b(arrayList, ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).b(l(hVar4)));
                }
            }
        }
        if (kindFilter.a(Lc.f.f3239g)) {
            for (Object name : oVar.c.keySet()) {
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    oVar.getClass();
                    kotlin.jvm.internal.h.g(name, "name");
                    Vc.k.b(arrayList, (P) oVar.f34708f.invoke(name));
                }
            }
        }
        return Vc.k.e(arrayList);
    }

    public void j(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
    }

    public void k(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
    }

    public abstract kotlin.reflect.jvm.internal.impl.name.b l(kotlin.reflect.jvm.internal.impl.name.h hVar);

    public final Set m() {
        return (Set) ve.a.G(this.f34714d, f34712f[0]);
    }

    public abstract Set n();

    public abstract Set o();

    public abstract Set p();

    public boolean q(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        return m().contains(name);
    }

    public boolean r(s sVar) {
        return true;
    }
}
