package Lc;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.y;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3230b;
    public final n[] c;

    public a(String str, n[] nVarArr) {
        this.f3230b = str;
        this.c = nVarArr;
    }

    @Override // Lc.p
    public final Collection a(f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        n[] nVarArr = this.c;
        int length = nVarArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return nVarArr[0].a(kindFilter, function1);
        }
        Collection collectionN = null;
        for (n nVar : nVarArr) {
            collectionN = p095h3.d.n(collectionN, nVar.a(kindFilter, function1));
        }
        return collectionN == null ? EmptySet.INSTANCE : collectionN;
    }

    @Override // Lc.n
    public final Set b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (n nVar : this.c) {
            y.l0(nVar.b(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        n[] nVarArr = this.c;
        int length = nVarArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return nVarArr[0].c(name, location);
        }
        Collection collectionN = null;
        for (n nVar : nVarArr) {
            collectionN = p095h3.d.n(collectionN, nVar.c(name, location));
        }
        return collectionN == null ? EmptySet.INSTANCE : collectionN;
    }

    @Override // Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        InterfaceC1966g interfaceC1966g = null;
        for (n nVar : this.c) {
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
        n[] nVarArr = this.c;
        int length = nVarArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return nVarArr[0].e(name, location);
        }
        Collection collectionN = null;
        for (n nVar : nVarArr) {
            collectionN = p095h3.d.n(collectionN, nVar.e(name, location));
        }
        return collectionN == null ? EmptySet.INSTANCE : collectionN;
    }

    @Override // Lc.n
    public final Set f() {
        return com.ugreen.unisdk.h6magic.custom.ota.a.t(kotlin.collections.p.Z(this.c));
    }

    @Override // Lc.n
    public final Set g() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (n nVar : this.c) {
            y.l0(nVar.g(), linkedHashSet);
        }
        return linkedHashSet;
    }

    public final String toString() {
        return this.f3230b;
    }
}
