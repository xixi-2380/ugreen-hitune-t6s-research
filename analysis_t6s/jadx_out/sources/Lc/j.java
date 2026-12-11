package Lc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3256b = 1;
    public final Object c;

    public j(n nVar) {
        this.c = nVar;
    }

    @Override // Lc.p
    public Collection a(f kindFilter, Function1 function1) {
        switch (this.f3256b) {
            case 1:
                kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
                Collection collectionI = i(kindFilter, function1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionI) {
                    if (((InterfaceC1969j) obj) instanceof InterfaceC1961b) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                Pair pair = new Pair(arrayList, arrayList2);
                List list = (List) pair.component1();
                List list2 = (List) pair.component2();
                kotlin.jvm.internal.h.e(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
                return kotlin.collections.s.P0(list2, Gc.p.o(list, k.f3259e));
            default:
                return i(kindFilter, function1);
        }
    }

    @Override // Lc.n
    public final Set b() {
        return l().b();
    }

    @Override // Lc.n
    public Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        switch (this.f3256b) {
            case 1:
                kotlin.jvm.internal.h.g(name, "name");
                kotlin.jvm.internal.h.g(location, "location");
                return Gc.p.o(k(name, location), k.f3258d);
            default:
                return k(name, location);
        }
    }

    @Override // Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return l().d(name, location);
    }

    @Override // Lc.n
    public Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        switch (this.f3256b) {
            case 1:
                kotlin.jvm.internal.h.g(name, "name");
                kotlin.jvm.internal.h.g(location, "location");
                return Gc.p.o(j(name, location), k.c);
            default:
                return j(name, location);
        }
    }

    @Override // Lc.n
    public final Set f() {
        return l().f();
    }

    @Override // Lc.n
    public final Set g() {
        return l().g();
    }

    public final n h() {
        if (!(l() instanceof j)) {
            return l();
        }
        n nVarL = l();
        kotlin.jvm.internal.h.e(nVarL, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((j) nVarL).h();
    }

    public final Collection i(f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return l().a(kindFilter, function1);
    }

    public final Collection j(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return l().e(name, location);
    }

    public final Collection k(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return l().c(name, location);
    }

    public final n l() {
        switch (this.f3256b) {
            case 0:
                return (n) ((kotlin.reflect.jvm.internal.impl.storage.i) this.c).invoke();
            default:
                return (n) this.c;
        }
    }

    public j(kotlin.reflect.jvm.internal.impl.storage.n storageManager, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.c = new kotlin.reflect.jvm.internal.impl.storage.i((kotlin.reflect.jvm.internal.impl.storage.k) storageManager, new Hc.d(aVar, 2));
    }
}
