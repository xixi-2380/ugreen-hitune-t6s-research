package p201pc;

import Lc.f;
import Lc.o;
import Vc.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.name.c;
import ve.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class K extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1982x f37211b;
    public final c c;

    public K(InterfaceC1982x moduleDescriptor, c fqName) {
        h.g(moduleDescriptor, "moduleDescriptor");
        h.g(fqName, "fqName");
        this.f37211b = moduleDescriptor;
        this.c = fqName;
    }

    @Override // Lc.o, Lc.p
    public final Collection a(f kindFilter, Function1 function1) {
        h.g(kindFilter, "kindFilter");
        if (!kindFilter.a(f.f3240h)) {
            return EmptyList.INSTANCE;
        }
        c cVar = this.c;
        if (cVar.d() && kindFilter.f3250a.contains(Lc.c.f3233a)) {
            return EmptyList.INSTANCE;
        }
        InterfaceC1982x interfaceC1982x = this.f37211b;
        Collection collectionI = interfaceC1982x.i(cVar, function1);
        ArrayList arrayList = new ArrayList(collectionI.size());
        Iterator it = collectionI.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.name.h hVarF = ((c) it.next()).f();
            h.f(hVarF, "shortName(...)");
            if (((Boolean) function1.invoke(hVarF)).booleanValue()) {
                w wVar = null;
                if (!hVarF.f34453b) {
                    w wVar2 = (w) interfaceC1982x.s0(cVar.c(hVarF));
                    if (!((Boolean) a.G(wVar2.f37307g, w.f37303i[1])).booleanValue()) {
                        wVar = wVar2;
                    }
                }
                k.b(arrayList, wVar);
            }
        }
        return arrayList;
    }

    @Override // Lc.o, Lc.n
    public final Set f() {
        return EmptySet.INSTANCE;
    }

    public final String toString() {
        return "subpackages of " + this.c + " from " + this.f37211b;
    }
}
