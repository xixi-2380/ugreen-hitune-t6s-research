package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1991d implements Lc.n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34203f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U2.a f34204b;
    public final r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f34205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34206e;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34203f = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(C1991d.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    }

    public C1991d(U2.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t tVar, r rVar) {
        this.f34204b = aVar;
        this.c = rVar;
        this.f34205d = new w(aVar, tVar, rVar);
        kotlin.reflect.jvm.internal.impl.storage.n nVar = ((p266vc.a) aVar.f5075b).f37968a;
        Hc.d dVar = new Hc.d(this, 14);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.f34206e = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, dVar);
    }

    @Override // Lc.p
    public final Collection a(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        Lc.n[] nVarArrH = h();
        Collection collectionA = this.f34205d.a(kindFilter, function1);
        for (Lc.n nVar : nVarArrH) {
            collectionA = p095h3.d.n(collectionA, nVar.a(kindFilter, function1));
        }
        return collectionA == null ? EmptySet.INSTANCE : collectionA;
    }

    @Override // Lc.n
    public final Set b() {
        Lc.n[] nVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Lc.n nVar : nVarArrH) {
            kotlin.collections.y.l0(nVar.b(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f34205d.b());
        return linkedHashSet;
    }

    @Override // Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        i(name, location);
        Lc.n[] nVarArrH = h();
        Collection collectionC = this.f34205d.c(name, location);
        for (Lc.n nVar : nVarArrH) {
            collectionC = p095h3.d.n(collectionC, nVar.c(name, location));
        }
        return collectionC == null ? EmptySet.INSTANCE : collectionC;
    }

    @Override // Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        i(name, location);
        w wVar = this.f34205d;
        wVar.getClass();
        InterfaceC1966g interfaceC1966g = null;
        InterfaceC1964e interfaceC1964eV = wVar.v(name, null);
        if (interfaceC1964eV != null) {
            return interfaceC1964eV;
        }
        for (Lc.n nVar : h()) {
            InterfaceC1966g interfaceC1966gD = nVar.d(name, location);
            if (interfaceC1966gD != null) {
                if (!(interfaceC1966gD instanceof InterfaceC1967h) || !((InterfaceC1979u) interfaceC1966gD).r0()) {
                    return interfaceC1966gD;
                }
                if (interfaceC1966g == null) {
                    interfaceC1966g = interfaceC1966gD;
                }
            }
        }
        return interfaceC1966g;
    }

    @Override // Lc.n
    public final Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        i(name, location);
        Lc.n[] nVarArrH = h();
        Collection collectionE = this.f34205d.e(name, location);
        for (Lc.n nVar : nVarArrH) {
            collectionE = p095h3.d.n(collectionE, nVar.e(name, location));
        }
        return collectionE == null ? EmptySet.INSTANCE : collectionE;
    }

    @Override // Lc.n
    public final Set f() {
        HashSet hashSetT = com.ugreen.unisdk.h6magic.custom.ota.a.t(kotlin.collections.p.Z(h()));
        if (hashSetT == null) {
            return null;
        }
        hashSetT.addAll(this.f34205d.f());
        return hashSetT;
    }

    @Override // Lc.n
    public final Set g() {
        Lc.n[] nVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Lc.n nVar : nVarArrH) {
            kotlin.collections.y.l0(nVar.g(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f34205d.g());
        return linkedHashSet;
    }

    public final Lc.n[] h() {
        return (Lc.n[]) ve.a.G(this.f34206e, f34203f[0]);
    }

    public final void i(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        com.ugreen.unisdk.h6magic.custom.ota.a.Z(((p266vc.a) this.f34204b.f5075b).f37978n, location, this.c, name);
    }

    public final String toString() {
        return "scope for " + this.c;
    }
}
