package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1976q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1981w f34092a = new C1981w("InvalidModuleNotifier", 0);

    public static final p082g1.c a(kotlin.reflect.jvm.internal.impl.types.A a2, InterfaceC1967h interfaceC1967h, int i3) {
        if (interfaceC1967h == null || Oc.i.f(interfaceC1967h)) {
            return null;
        }
        int size = interfaceC1967h.n().size() + i3;
        if (interfaceC1967h.e()) {
            List listSubList = a2.p().subList(i3, size);
            InterfaceC1969j interfaceC1969jG = interfaceC1967h.g();
            return new p082g1.c(interfaceC1967h, listSubList, a(a2, interfaceC1969jG instanceof InterfaceC1967h ? (InterfaceC1967h) interfaceC1969jG : null, size));
        }
        if (size != a2.p().size()) {
            Gc.e.o(interfaceC1967h);
        }
        return new p082g1.c(interfaceC1967h, a2.p().subList(i3, a2.p().size()), (p082g1.c) null);
    }

    public static final void b(F f10, kotlin.reflect.jvm.internal.impl.name.c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.h.g(f10, "<this>");
        kotlin.jvm.internal.h.g(fqName, "fqName");
        f10.a(fqName, arrayList);
    }

    public static final List c(InterfaceC1967h interfaceC1967h) {
        List parameters;
        Object next;
        kotlin.reflect.jvm.internal.impl.types.K kX;
        List listN = interfaceC1967h.n();
        kotlin.jvm.internal.h.f(listN, "getDeclaredTypeParameters(...)");
        if (!interfaceC1967h.e() && !(interfaceC1967h.g() instanceof InterfaceC1961b)) {
            return listN;
        }
        int i3 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f34642a;
        kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.b bVar = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.b.f34640b;
        List listD0 = kotlin.sequences.m.d0(kotlin.sequences.m.W(kotlin.sequences.m.T(new kotlin.sequences.c(kotlin.sequences.m.S(kotlin.sequences.m.Z(bVar, interfaceC1967h), 1), C1975p.f34088d), C1975p.f34089e), C1975p.f34090f));
        Iterator it = kotlin.sequences.m.S(kotlin.sequences.m.Z(bVar, interfaceC1967h), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC1964e));
        InterfaceC1964e interfaceC1964e = (InterfaceC1964e) next;
        if (interfaceC1964e != null && (kX = interfaceC1964e.x()) != null) {
            parameters = kX.getParameters();
        }
        if (parameters == null) {
            parameters = EmptyList.INSTANCE;
        }
        if (listD0.isEmpty() && parameters.isEmpty()) {
            List listN2 = interfaceC1967h.n();
            kotlin.jvm.internal.h.f(listN2, "getDeclaredTypeParameters(...)");
            return listN2;
        }
        ArrayList<Q> arrayListP0 = kotlin.collections.s.P0(parameters, listD0);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(arrayListP0));
        for (Q q3 : arrayListP0) {
            kotlin.jvm.internal.h.d(q3);
            arrayList.add(new C1963d(q3, interfaceC1967h, listN.size()));
        }
        return kotlin.collections.s.P0(arrayList, listN);
    }

    public static final InterfaceC1964e d(InterfaceC1982x interfaceC1982x, kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.h.g(interfaceC1982x, "<this>");
        kotlin.jvm.internal.h.g(classId, "classId");
        InterfaceC1966g interfaceC1966gE = e(interfaceC1982x, classId);
        if (interfaceC1966gE instanceof InterfaceC1964e) {
            return (InterfaceC1964e) interfaceC1966gE;
        }
        return null;
    }

    public static final InterfaceC1966g e(InterfaceC1982x interfaceC1982x, kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.h.g(interfaceC1982x, "<this>");
        kotlin.jvm.internal.h.g(classId, "classId");
        if (interfaceC1982x.O0(Gc.p.f2345a) != null) {
            throw new ClassCastException();
        }
        G gS0 = interfaceC1982x.s0(classId.f34441a);
        List listE = classId.f34442b.f34443a.e();
        Lc.j jVar = ((p201pc.w) gS0).f37308h;
        Object objC0 = kotlin.collections.s.C0(listE);
        kotlin.jvm.internal.h.f(objC0, "first(...)");
        InterfaceC1966g interfaceC1966gD = jVar.d((kotlin.reflect.jvm.internal.impl.name.h) objC0, NoLookupLocation.FROM_DESERIALIZATION);
        if (interfaceC1966gD != null) {
            for (kotlin.reflect.jvm.internal.impl.name.h hVar : listE.subList(1, listE.size())) {
                if (interfaceC1966gD instanceof InterfaceC1964e) {
                    Lc.n nVarZ = ((InterfaceC1964e) interfaceC1966gD).Z();
                    kotlin.jvm.internal.h.d(hVar);
                    InterfaceC1966g interfaceC1966gD2 = nVarZ.d(hVar, NoLookupLocation.FROM_DESERIALIZATION);
                    interfaceC1966gD = interfaceC1966gD2 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gD2 : null;
                    if (interfaceC1966gD != null) {
                    }
                }
            }
            return interfaceC1966gD;
        }
        return null;
    }

    public static final InterfaceC1964e f(InterfaceC1982x interfaceC1982x, kotlin.reflect.jvm.internal.impl.name.b classId, D1.e notFoundClasses) {
        kotlin.jvm.internal.h.g(interfaceC1982x, "<this>");
        kotlin.jvm.internal.h.g(classId, "classId");
        kotlin.jvm.internal.h.g(notFoundClasses, "notFoundClasses");
        InterfaceC1964e interfaceC1964eD = d(interfaceC1982x, classId);
        return interfaceC1964eD != null ? interfaceC1964eD : notFoundClasses.C(classId, kotlin.sequences.m.d0(kotlin.sequences.m.a0(kotlin.sequences.m.Z(new PropertyReference1() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1
            @Override // kotlin.jvm.internal.PropertyReference1, kotlin.reflect.v
            public Object get(Object obj) {
                return ((kotlin.reflect.jvm.internal.impl.name.b) obj).e();
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC1943c
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.CallableReference
            public InterfaceC1946f getOwner() {
                return kotlin.jvm.internal.k.f33897a.b(kotlin.reflect.jvm.internal.impl.name.b.class);
            }

            @Override // kotlin.jvm.internal.CallableReference
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }, classId), C1975p.f34087b)));
    }

    public static final InterfaceC1966g g(InterfaceC1969j interfaceC1969j) {
        InterfaceC1969j interfaceC1969jG = interfaceC1969j.g();
        if (interfaceC1969jG == null || (interfaceC1969j instanceof C)) {
            return null;
        }
        if (!(interfaceC1969jG.g() instanceof C)) {
            return g(interfaceC1969jG);
        }
        if (interfaceC1969jG instanceof InterfaceC1966g) {
            return (InterfaceC1966g) interfaceC1969jG;
        }
        return null;
    }

    public static final boolean h(F f10, kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(f10, "<this>");
        kotlin.jvm.internal.h.g(fqName, "fqName");
        return f10.b(fqName);
    }

    public static final ArrayList i(F f10, kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(f10, "<this>");
        kotlin.jvm.internal.h.g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        b(f10, fqName, arrayList);
        return arrayList;
    }

    public static final InterfaceC1964e j(InterfaceC1982x interfaceC1982x, kotlin.reflect.jvm.internal.impl.name.c fqName, tc.b lookupLocation) {
        InterfaceC1966g interfaceC1966gD;
        Lc.n nVarZ;
        kotlin.jvm.internal.h.g(interfaceC1982x, "<this>");
        kotlin.jvm.internal.h.g(fqName, "fqName");
        kotlin.jvm.internal.h.g(lookupLocation, "lookupLocation");
        if (!fqName.d()) {
            Lc.j jVar = ((p201pc.w) interfaceC1982x.s0(fqName.e())).f37308h;
            kotlin.reflect.jvm.internal.impl.name.h hVarF = fqName.f();
            kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
            InterfaceC1966g interfaceC1966gD2 = jVar.d(hVarF, lookupLocation);
            InterfaceC1964e interfaceC1964e = interfaceC1966gD2 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gD2 : null;
            if (interfaceC1964e != null) {
                return interfaceC1964e;
            }
            InterfaceC1964e interfaceC1964eJ = j(interfaceC1982x, fqName.e(), lookupLocation);
            if (interfaceC1964eJ == null || (nVarZ = interfaceC1964eJ.Z()) == null) {
                interfaceC1966gD = null;
            } else {
                kotlin.reflect.jvm.internal.impl.name.h hVarF2 = fqName.f();
                kotlin.jvm.internal.h.f(hVarF2, "shortName(...)");
                interfaceC1966gD = nVarZ.d(hVarF2, lookupLocation);
            }
            if (interfaceC1966gD instanceof InterfaceC1964e) {
                return (InterfaceC1964e) interfaceC1966gD;
            }
        }
        return null;
    }
}
