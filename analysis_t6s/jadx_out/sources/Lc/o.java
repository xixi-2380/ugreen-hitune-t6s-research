package Lc;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import p201pc.AbstractC2180m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o implements n {
    @Override // Lc.p
    public Collection a(f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return EmptyList.INSTANCE;
    }

    @Override // Lc.n
    public Set b() {
        Collection collectionA = a(f.f3246p, Vc.c.f5385a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionA) {
            if (obj instanceof L) {
                kotlin.reflect.jvm.internal.impl.name.h name = ((AbstractC2180m) ((L) obj)).getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Lc.n
    public Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return EmptyList.INSTANCE;
    }

    @Override // Lc.p
    public InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return null;
    }

    @Override // Lc.n
    public Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return EmptyList.INSTANCE;
    }

    @Override // Lc.n
    public Set f() {
        return null;
    }

    @Override // Lc.n
    public Set g() {
        Collection collectionA = a(f.f3247q, Vc.c.f5385a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionA) {
            if (obj instanceof L) {
                kotlin.reflect.jvm.internal.impl.name.h name = ((AbstractC2180m) ((L) obj)).getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
