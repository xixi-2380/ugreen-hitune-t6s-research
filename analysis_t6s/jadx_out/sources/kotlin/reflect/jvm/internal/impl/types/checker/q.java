package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2020e;
import kotlin.reflect.jvm.internal.impl.types.C2023h;
import kotlin.reflect.jvm.internal.impl.types.C2036v;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.W;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f34873a = new q();

    public static ArrayList a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList<A> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.h.f(it, "iterator(...)");
        while (it.hasNext()) {
            A a2 = (A) it.next();
            if (!arrayList.isEmpty()) {
                for (A a10 : arrayList) {
                    if (a10 != a2) {
                        kotlin.jvm.internal.h.d(a10);
                        kotlin.jvm.internal.h.d(a2);
                        if (((Boolean) function2.invoke(a10, a2)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.reflect.jvm.internal.impl.types.H] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [Sc.d, java.lang.Object, kotlin.reflect.jvm.internal.impl.types.H] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final A b(ArrayList arrayList) {
        A aC;
        arrayList.size();
        ArrayList<A> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A a2 = (A) it.next();
            if (a2.s() instanceof C2036v) {
                Collection collectionR = a2.s().r();
                kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
                Collection<AbstractC2037w> collection = collectionR;
                ArrayList arrayList3 = new ArrayList(u.h0(collection));
                for (AbstractC2037w abstractC2037w : collection) {
                    kotlin.jvm.internal.h.d(abstractC2037w);
                    A aD = AbstractC2018c.D(abstractC2037w);
                    if (a2.t()) {
                        aD = aD.y(true);
                    }
                    arrayList3.add(aD);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(a2);
            }
        }
        TypeIntersector$ResultNullability typeIntersector$ResultNullabilityCombine = TypeIntersector$ResultNullability.START;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            typeIntersector$ResultNullabilityCombine = typeIntersector$ResultNullabilityCombine.combine((W) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (A aY : arrayList2) {
            if (typeIntersector$ResultNullabilityCombine == TypeIntersector$ResultNullability.NOT_NULL) {
                if (aY instanceof i) {
                    i iVar = (i) aY;
                    aY = new i(iVar.f34855b, iVar.c, iVar.f34856d, iVar.f34857e, iVar.f34858f, true);
                }
                kotlin.jvm.internal.h.g(aY, "<this>");
                A aO = C2020e.o(aY, false);
                aY = (aO == null && (aO = AbstractC2018c.n(aY)) == null) ? aY.y(false) : aO;
            }
            linkedHashSet.add(aY);
        }
        ArrayList arrayList4 = new ArrayList(u.h0(arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((A) it3.next()).r());
        }
        Iterator it4 = arrayList4.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            H other = (H) it4.next();
            next = (H) next;
            next.getClass();
            z zVar = H.f34826b;
            kotlin.jvm.internal.h.g(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) zVar.f34331b).values();
                kotlin.jvm.internal.h.f(collectionValues, "<get-values>(...)");
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    C2023h c2023h = (C2023h) next.f4713a.get(iIntValue);
                    C2023h c2023h2 = (C2023h) other.f4713a.get(iIntValue);
                    C2023h c2023h3 = null;
                    if (c2023h != null) {
                        if (!kotlin.jvm.internal.h.b(c2023h2, c2023h)) {
                            c2023h = null;
                        }
                        c2023h3 = c2023h;
                    } else if (c2023h2 != null) {
                        if (!kotlin.jvm.internal.h.b(c2023h, c2023h2)) {
                            c2023h2 = null;
                        }
                        c2023h3 = c2023h2;
                    }
                    Vc.k.b(arrayList5, c2023h3);
                }
                next = z.R(arrayList5);
            }
        }
        H h10 = (H) next;
        if (linkedHashSet.size() == 1) {
            aC = (A) s.S0(linkedHashSet);
        } else {
            ArrayList arrayListA = a(linkedHashSet, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1(this));
            arrayListA.isEmpty();
            A a10 = kotlin.reflect.jvm.internal.impl.resolve.constants.o.a(arrayListA);
            if (a10 != null) {
                aC = a10;
            } else {
                m.f34868b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes$1(l.f34867b));
                arrayListA2.isEmpty();
                aC = arrayListA2.size() < 2 ? (A) s.S0(arrayListA2) : new C2036v(linkedHashSet).c();
            }
        }
        return aC.B(h10);
    }
}
