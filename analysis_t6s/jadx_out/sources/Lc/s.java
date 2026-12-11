package Lc;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.O;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.S;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f3270b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S f3271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f3272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f3273f;

    public s(n workerScope, S givenSubstitutor) {
        kotlin.jvm.internal.h.g(workerScope, "workerScope");
        kotlin.jvm.internal.h.g(givenSubstitutor, "givenSubstitutor");
        this.f3270b = workerScope;
        this.c = kotlin.d.b(new Hc.d(givenSubstitutor, 3));
        P pF = givenSubstitutor.f();
        kotlin.jvm.internal.h.f(pF, "getSubstitution(...)");
        this.f3271d = new S(com.facebook.imagepipeline.nativecode.b.r0(pF));
        this.f3273f = kotlin.d.b(new Hc.d(this, 4));
    }

    @Override // Lc.p
    public final Collection a(f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return (Collection) this.f3273f.getValue();
    }

    @Override // Lc.n
    public final Set b() {
        return this.f3270b.b();
    }

    @Override // Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return h(this.f3270b.c(name, location));
    }

    @Override // Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        InterfaceC1966g interfaceC1966gD = this.f3270b.d(name, location);
        if (interfaceC1966gD != null) {
            return (InterfaceC1966g) i(interfaceC1966gD);
        }
        return null;
    }

    @Override // Lc.n
    public final Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return h(this.f3270b.e(name, location));
    }

    @Override // Lc.n
    public final Set f() {
        return this.f3270b.f();
    }

    @Override // Lc.n
    public final Set g() {
        return this.f3270b.g();
    }

    public final Collection h(Collection collection) {
        if (this.f3271d.f34843a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(i((InterfaceC1969j) it.next()));
        }
        return linkedHashSet;
    }

    public final InterfaceC1969j i(InterfaceC1969j interfaceC1969j) {
        S s10 = this.f3271d;
        if (s10.f34843a.e()) {
            return interfaceC1969j;
        }
        if (this.f3272e == null) {
            this.f3272e = new HashMap();
        }
        HashMap map = this.f3272e;
        kotlin.jvm.internal.h.d(map);
        Object objC = map.get(interfaceC1969j);
        if (objC == null) {
            if (!(interfaceC1969j instanceof O)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + interfaceC1969j).toString());
            }
            objC = ((O) interfaceC1969j).c(s10);
            if (objC == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + interfaceC1969j + " substitution fails");
            }
            map.put(interfaceC1969j, objC);
        }
        return (InterfaceC1969j) objC;
    }
}
