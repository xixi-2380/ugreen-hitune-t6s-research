package Lc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f3255b;

    public i(n workerScope) {
        kotlin.jvm.internal.h.g(workerScope, "workerScope");
        this.f3255b = workerScope;
    }

    @Override // Lc.o, Lc.p
    public final Collection a(f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        int i3 = f.f3242l & kindFilter.f3251b;
        f fVar = i3 == 0 ? null : new f(i3, kindFilter.f3250a);
        if (fVar == null) {
            return EmptyList.INSTANCE;
        }
        Collection collectionA = this.f3255b.a(fVar, function1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionA) {
            if (obj instanceof InterfaceC1967h) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // Lc.o, Lc.n
    public final Set b() {
        return this.f3255b.b();
    }

    @Override // Lc.o, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        InterfaceC1966g interfaceC1966gD = this.f3255b.d(name, location);
        if (interfaceC1966gD != null) {
            InterfaceC1964e interfaceC1964e = interfaceC1966gD instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gD : null;
            if (interfaceC1964e != null) {
                return interfaceC1964e;
            }
            if (interfaceC1966gD instanceof P) {
                return (P) interfaceC1966gD;
            }
        }
        return null;
    }

    @Override // Lc.o, Lc.n
    public final Set f() {
        return this.f3255b.f();
    }

    @Override // Lc.o, Lc.n
    public final Set g() {
        return this.f3255b.g();
    }

    public final String toString() {
        return "Classes from " + this.f3255b;
    }
}
