package kotlin.reflect.jvm.internal.impl.types;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p201pc.AbstractC2180m;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2018c {
    public static S A(List list, P p3, InterfaceC1969j interfaceC1969j, List list2, boolean[] zArr) {
        if (p3 == null) {
            a(6);
            throw null;
        }
        if (interfaceC1969j == null) {
            a(7);
            throw null;
        }
        if (list2 == null) {
            a(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.Q q3 = (kotlin.reflect.jvm.internal.impl.descriptors.Q) it.next();
            p201pc.N nI1 = p201pc.N.I1(interfaceC1969j, q3.getAnnotations(), q3.D(), q3.F(), q3.getName(), i3, q3.S());
            map.put(q3.x(), new F(nI1.l()));
            map2.put(q3, nI1);
            list2.add(nI1);
            i3++;
        }
        G g3 = new G(map, 1);
        S sE = S.e(p3, g3);
        S sE2 = S.e(new Hc.e(p3, 1), g3);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.Q q6 = (kotlin.reflect.jvm.internal.impl.descriptors.Q) it2.next();
            p201pc.N n6 = (p201pc.N) map2.get(q6);
            for (AbstractC2037w abstractC2037w : q6.getUpperBounds()) {
                InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
                AbstractC2037w abstractC2037wI = (((interfaceC1966gA instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q) && kotlin.reflect.full.a.E((kotlin.reflect.jvm.internal.impl.descriptors.Q) interfaceC1966gA, null, 6)) ? sE : sE2).i(abstractC2037w, Variance.OUT_VARIANCE);
                if (abstractC2037wI == null) {
                    return null;
                }
                if (abstractC2037wI != abstractC2037w && zArr != null) {
                    zArr[0] = true;
                }
                if (n6.f37217m) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + n6.K1());
                }
                if (!j(abstractC2037wI)) {
                    n6.f37216l.add(abstractC2037wI);
                }
            }
            if (n6.f37217m) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + n6.K1());
            }
            n6.f37217m = true;
        }
        return sE;
    }

    public static final H B(p177nc.g gVar) {
        kotlin.jvm.internal.h.g(gVar, "<this>");
        if (gVar.isEmpty()) {
            H.f34826b.getClass();
            return H.c;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = H.f34826b;
        List listH = kotlin.reflect.full.a.H(new C2023h(gVar));
        zVar.getClass();
        return kotlin.reflect.jvm.internal.impl.load.java.z.R(listH);
    }

    public static final A D(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        W w = abstractC2037w.w();
        if (w instanceof AbstractC2032q) {
            return ((AbstractC2032q) w).c;
        }
        if (w instanceof A) {
            return (A) w;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final A E(A a2, A abbreviatedType) {
        kotlin.jvm.internal.h.g(a2, "<this>");
        kotlin.jvm.internal.h.g(abbreviatedType, "abbreviatedType");
        return j(a2) ? a2 : new C2016a(a2, abbreviatedType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final W F(W w, AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(w, "<this>");
        if (w instanceof V) {
            return F(((V) w).m(), abstractC2037w);
        }
        if (abstractC2037w == null || abstractC2037w.equals(w)) {
            return w;
        }
        if (w instanceof A) {
            return new D((A) w, abstractC2037w);
        }
        if (w instanceof AbstractC2032q) {
            return new C2033s((AbstractC2032q) w, abstractC2037w);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void a(int i3) {
        String str = i3 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 4 ? 3 : 2];
        switch (i3) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i3 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i3 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i3 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static final A b(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        W w = abstractC2037w.w();
        A a2 = w instanceof A ? (A) w : null;
        if (a2 != null) {
            return a2;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC2037w).toString());
    }

    public static final AbstractC2037w c(ArrayList arrayList, List list, p152lc.i iVar) {
        AbstractC2037w abstractC2037wI = new S(new G(arrayList, 0)).i((AbstractC2037w) kotlin.collections.s.C0(list), Variance.OUT_VARIANCE);
        return abstractC2037wI == null ? iVar.n() : abstractC2037wI;
    }

    public static final Pc.b d(Pc.b receiver, HashSet hashSet) {
        Pc.b bVarD;
        kotlin.reflect.jvm.internal.impl.types.checker.o oVar = kotlin.reflect.jvm.internal.impl.types.checker.o.f34870a;
        K kN = oVar.N(receiver);
        if (!hashSet.add(kN)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.Q qS = kotlin.reflect.jvm.internal.impl.types.checker.h.s(kN);
        if (qS != null) {
            Pc.b bVarA = kotlin.reflect.full.a.A(qS);
            Pc.b bVarD2 = d(bVarA, hashSet);
            if (bVarD2 == null) {
                return null;
            }
            boolean z10 = kotlin.reflect.jvm.internal.impl.types.checker.h.C(oVar.N(bVarA)) || ((bVarA instanceof Pc.c) && kotlin.reflect.jvm.internal.impl.types.checker.h.I((Pc.c) bVarA));
            if ((bVarD2 instanceof Pc.c) && kotlin.reflect.jvm.internal.impl.types.checker.h.I((Pc.c) bVarD2) && kotlin.reflect.jvm.internal.impl.types.checker.h.H(receiver) && z10) {
                return oVar.g(bVarA);
            }
            return (!kotlin.reflect.jvm.internal.impl.types.checker.h.H(bVarD2) && (receiver instanceof Pc.c) && kotlin.reflect.jvm.internal.impl.types.checker.h.F((Pc.c) receiver)) ? oVar.g(bVarD2) : bVarD2;
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.h.C(kN)) {
            kotlin.jvm.internal.h.g(receiver, "$receiver");
            if (!(receiver instanceof AbstractC2037w)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
            }
            A aI = Gc.g.i((AbstractC2037w) receiver);
            if (aI == null || (bVarD = d(aI, hashSet)) == null) {
                return null;
            }
            if (!kotlin.reflect.jvm.internal.impl.types.checker.h.H(receiver)) {
                return bVarD;
            }
            if (!kotlin.reflect.jvm.internal.impl.types.checker.h.H(bVarD) && (!(bVarD instanceof Pc.c) || !kotlin.reflect.jvm.internal.impl.types.checker.h.I((Pc.c) bVarD))) {
                return oVar.g(bVarD);
            }
        }
        return receiver;
    }

    public static final W e(A lowerBound, A upperBound) {
        kotlin.jvm.internal.h.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.h.g(upperBound, "upperBound");
        return lowerBound.equals(upperBound) ? lowerBound : new r(lowerBound, upperBound);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC2037w f(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        if (abstractC2037w instanceof V) {
            return ((V) abstractC2037w).d();
        }
        return null;
    }

    public static boolean g(J j, Pc.c type, AbstractC2018c abstractC2018c) {
        I i3 = I.c;
        kotlin.jvm.internal.h.g(type, "type");
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = j.c;
        if ((bVar.u(type) && !bVar.h(type)) || bVar.m(type)) {
            return true;
        }
        j.b();
        ArrayDeque arrayDeque = j.f34835g;
        kotlin.jvm.internal.h.d(arrayDeque);
        Vc.h hVar = j.f34836h;
        kotlin.jvm.internal.h.d(hVar);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            if (hVar.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + kotlin.collections.s.I0(hVar, null, null, null, null, 63)).toString());
            }
            Pc.c cVar = (Pc.c) arrayDeque.pop();
            kotlin.jvm.internal.h.d(cVar);
            if (hVar.add(cVar)) {
                AbstractC2018c abstractC2018c2 = bVar.h(cVar) ? i3 : abstractC2018c;
                if (abstractC2018c2.equals(i3)) {
                    abstractC2018c2 = null;
                }
                if (abstractC2018c2 == null) {
                    continue;
                } else {
                    Iterator it = bVar.Z(bVar.r(cVar)).iterator();
                    while (it.hasNext()) {
                        Pc.c cVarC = abstractC2018c2.C(j, (Pc.b) it.next());
                        if ((bVar.u(cVarC) && !bVar.h(cVarC)) || bVar.m(cVarC)) {
                            j.a();
                            return true;
                        }
                        arrayDeque.add(cVarC);
                    }
                }
            }
        }
        j.a();
        return false;
    }

    public static final W h(W w, AbstractC2037w origin) {
        kotlin.jvm.internal.h.g(w, "<this>");
        kotlin.jvm.internal.h.g(origin, "origin");
        return F(w, f(origin));
    }

    public static boolean i(J j, Pc.c cVar, Pc.f fVar) {
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = j.c;
        if (bVar.F(cVar)) {
            return true;
        }
        if (bVar.h(cVar)) {
            return false;
        }
        if (j.f34831b) {
            bVar.e(cVar);
        }
        return bVar.a(bVar.r(cVar), fVar);
    }

    public static final boolean j(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        W w = abstractC2037w.w();
        if (w instanceof Oc.g) {
            return true;
        }
        return (w instanceof AbstractC2032q) && (((AbstractC2032q) w).C() instanceof Oc.g);
    }

    public static final boolean k(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        return abstractC2037w.w() instanceof AbstractC2032q;
    }

    public static final A l(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        W w = abstractC2037w.w();
        if (w instanceof AbstractC2032q) {
            return ((AbstractC2032q) w).f34890b;
        }
        if (w instanceof A) {
            return (A) w;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final W m(W w, boolean z10) {
        kotlin.jvm.internal.h.g(w, "<this>");
        C2028m c2028mO = C2020e.o(w, z10);
        if (c2028mO != null) {
            return c2028mO;
        }
        A aN = n(w);
        return aN != null ? aN : w.y(false);
    }

    public static final A n(W w) {
        C2036v c2036v;
        K kS = w.s();
        C2036v c2036v2 = kS instanceof C2036v ? (C2036v) kS : null;
        if (c2036v2 != null) {
            LinkedHashSet<AbstractC2037w> linkedHashSet = c2036v2.f34898b;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(linkedHashSet));
            boolean z10 = false;
            for (AbstractC2037w abstractC2037wM : linkedHashSet) {
                if (U.e(abstractC2037wM)) {
                    abstractC2037wM = m(abstractC2037wM.w(), false);
                    z10 = true;
                }
                arrayList.add(abstractC2037wM);
            }
            if (z10) {
                AbstractC2037w abstractC2037wM2 = c2036v2.f34897a;
                if (abstractC2037wM2 == null) {
                    abstractC2037wM2 = null;
                } else if (U.e(abstractC2037wM2)) {
                    abstractC2037wM2 = m(abstractC2037wM2.w(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                c2036v = new C2036v(linkedHashSet2);
                c2036v.f34897a = abstractC2037wM2;
            } else {
                c2036v = null;
            }
            if (c2036v != null) {
                return c2036v.c();
            }
        }
        return null;
    }

    public static final A o(A a2, List newArguments, H newAttributes) {
        kotlin.jvm.internal.h.g(a2, "<this>");
        kotlin.jvm.internal.h.g(newArguments, "newArguments");
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == a2.r()) {
            return a2;
        }
        if (newArguments.isEmpty()) {
            return a2.B(newAttributes);
        }
        if (!(a2 instanceof Oc.g)) {
            return t(newArguments, newAttributes, a2.s(), a2.t());
        }
        Oc.g gVar = (Oc.g) a2;
        K k = gVar.f3927b;
        Oc.f fVar = gVar.c;
        ErrorTypeKind errorTypeKind = gVar.f3928d;
        boolean z10 = gVar.f3930f;
        String[] strArr = gVar.f3931g;
        return new Oc.g(k, fVar, errorTypeKind, newArguments, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static AbstractC2037w p(AbstractC2037w abstractC2037w, List list, p177nc.g gVar, int i3) {
        if ((i3 & 2) != 0) {
            gVar = abstractC2037w.getAnnotations();
        }
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        if ((list.isEmpty() || list == abstractC2037w.p()) && gVar == abstractC2037w.getAnnotations()) {
            return abstractC2037w;
        }
        H hR = abstractC2037w.r();
        if ((gVar instanceof p177nc.k) && ((p177nc.k) gVar).isEmpty()) {
            gVar = p177nc.f.f36174a;
        }
        H hR2 = r(hR, gVar);
        W w = abstractC2037w.w();
        if (w instanceof AbstractC2032q) {
            AbstractC2032q abstractC2032q = (AbstractC2032q) w;
            return e(o(abstractC2032q.f34890b, list, hR2), o(abstractC2032q.c, list, hR2));
        }
        if (w instanceof A) {
            return o((A) w, list, hR2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ A q(A a2, List list, H h10, int i3) {
        if ((i3 & 1) != 0) {
            list = a2.p();
        }
        if ((i3 & 2) != 0) {
            h10 = a2.r();
        }
        return o(a2, list, h10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    public static final H r(H h10, p177nc.g gVar) {
        H hR;
        kotlin.jvm.internal.h.g(h10, "<this>");
        if (AbstractC2024i.a(h10) == gVar) {
            return h10;
        }
        C2023h c2023h = (C2023h) AbstractC2024i.f34883b.getValue(h10, AbstractC2024i.f34882a[0]);
        if (c2023h != null) {
            if (h10.isEmpty()) {
                hR = h10;
            } else {
                Sc.a aVar = h10.f4713a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : aVar) {
                    if (!kotlin.jvm.internal.h.b((C2023h) obj, c2023h)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == h10.f4713a.a()) {
                    hR = h10;
                } else {
                    H.f34826b.getClass();
                    hR = kotlin.reflect.jvm.internal.impl.load.java.z.R(arrayList);
                }
            }
            if (hR != null) {
                h10 = hR;
            }
        }
        if (gVar.iterator().hasNext() || !gVar.isEmpty()) {
            C2023h c2023h2 = new C2023h(gVar);
            kotlin.reflect.jvm.internal.impl.load.java.z zVar = H.f34826b;
            InterfaceC1944d interfaceC1944dB = kotlin.jvm.internal.k.f33897a.b(C2023h.class);
            zVar.getClass();
            String strV = interfaceC1944dB.v();
            kotlin.jvm.internal.h.d(strV);
            if (h10.f4713a.get(zVar.c0(strV)) == null) {
                return h10.isEmpty() ? new H(kotlin.reflect.full.a.H(c2023h2)) : kotlin.reflect.jvm.internal.impl.load.java.z.R(kotlin.collections.s.R0(kotlin.collections.s.e1(h10), c2023h2));
            }
        }
        return h10;
    }

    public static final A s(H attributes, InterfaceC1964e descriptor, List arguments) {
        kotlin.jvm.internal.h.g(attributes, "attributes");
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        K kX = descriptor.x();
        kotlin.jvm.internal.h.f(kX, "getTypeConstructor(...)");
        return t(arguments, attributes, kX, false);
    }

    public static A t(List arguments, H attributes, K constructor, boolean z10) {
        Lc.n nVarT;
        p201pc.y yVar;
        Lc.n nVarD;
        Lc.n nVar;
        Lc.n nVarJ;
        kotlin.jvm.internal.h.g(attributes, "attributes");
        kotlin.jvm.internal.h.g(constructor, "constructor");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z10 && constructor.a() != null) {
            InterfaceC1966g interfaceC1966gA = constructor.a();
            kotlin.jvm.internal.h.d(interfaceC1966gA);
            A aL = interfaceC1966gA.l();
            kotlin.jvm.internal.h.f(aL, "getDefaultType(...)");
            return aL;
        }
        InterfaceC1969j interfaceC1969jA = constructor.a();
        if (interfaceC1969jA instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q) {
            nVarT = ((kotlin.reflect.jvm.internal.impl.descriptors.Q) interfaceC1969jA).l().M();
        } else {
            if (interfaceC1969jA instanceof InterfaceC1964e) {
                kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.i(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(interfaceC1969jA));
                boolean zIsEmpty = arguments.isEmpty();
                kotlin.reflect.jvm.internal.impl.types.checker.f fVar = kotlin.reflect.jvm.internal.impl.types.checker.f.f34853a;
                if (zIsEmpty) {
                    InterfaceC1964e interfaceC1964e = (InterfaceC1964e) interfaceC1969jA;
                    yVar = interfaceC1964e instanceof p201pc.y ? (p201pc.y) interfaceC1964e : null;
                    if (yVar == null || (nVarJ = yVar.j(fVar)) == null) {
                        nVarT = interfaceC1964e.b0();
                        kotlin.jvm.internal.h.f(nVarT, "getUnsubstitutedMemberScope(...)");
                    } else {
                        nVar = nVarJ;
                    }
                } else {
                    InterfaceC1964e interfaceC1964e2 = (InterfaceC1964e) interfaceC1969jA;
                    P pF = L.f34837b.f(constructor, arguments);
                    yVar = interfaceC1964e2 instanceof p201pc.y ? (p201pc.y) interfaceC1964e2 : null;
                    if (yVar == null || (nVarD = yVar.d(pF, fVar)) == null) {
                        nVarT = interfaceC1964e2.x0(pF);
                        kotlin.jvm.internal.h.f(nVarT, "getMemberScope(...)");
                    } else {
                        nVar = nVarD;
                    }
                }
                return v(attributes, constructor, arguments, z10, nVar, new x(arguments, attributes, constructor, z10));
            }
            if (interfaceC1969jA instanceof kotlin.reflect.jvm.internal.impl.descriptors.P) {
                nVarT = Oc.i.a(ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE, true, ((AbstractC2180m) ((kotlin.reflect.jvm.internal.impl.descriptors.P) interfaceC1969jA)).getName().f34452a);
            } else {
                if (!(constructor instanceof C2036v)) {
                    throw new IllegalStateException("Unsupported classifier: " + interfaceC1969jA + " for constructor: " + constructor);
                }
                nVarT = p078fc.b.t(((C2036v) constructor).f34898b, "member scope for intersection type");
            }
        }
        nVar = nVarT;
        return v(attributes, constructor, arguments, z10, nVar, new x(arguments, attributes, constructor, z10));
    }

    public static final A u(Lc.n memberScope, List arguments, H attributes, K constructor, boolean z10) {
        kotlin.jvm.internal.h.g(attributes, "attributes");
        kotlin.jvm.internal.h.g(constructor, "constructor");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        kotlin.jvm.internal.h.g(memberScope, "memberScope");
        B b10 = new B(constructor, arguments, z10, memberScope, new x(memberScope, arguments, attributes, constructor, z10));
        return attributes.isEmpty() ? b10 : new C(b10, attributes);
    }

    public static final A v(H attributes, K constructor, List arguments, boolean z10, Lc.n memberScope, Function1 function1) {
        kotlin.jvm.internal.h.g(attributes, "attributes");
        kotlin.jvm.internal.h.g(constructor, "constructor");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        kotlin.jvm.internal.h.g(memberScope, "memberScope");
        B b10 = new B(constructor, arguments, z10, memberScope, function1);
        return attributes.isEmpty() ? b10 : new C(b10, attributes);
    }

    public static final AbstractC2037w w(kotlin.reflect.jvm.internal.impl.descriptors.Q q3) {
        kotlin.jvm.internal.h.g(q3, "<this>");
        InterfaceC1969j interfaceC1969jG = q3.g();
        kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
        if (interfaceC1969jG instanceof InterfaceC1967h) {
            List parameters = ((InterfaceC1967h) interfaceC1969jG).x().getParameters();
            kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(parameters));
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                K kX = ((kotlin.reflect.jvm.internal.impl.descriptors.Q) it.next()).x();
                kotlin.jvm.internal.h.f(kX, "getTypeConstructor(...)");
                arrayList.add(kX);
            }
            List upperBounds = q3.getUpperBounds();
            kotlin.jvm.internal.h.f(upperBounds, "getUpperBounds(...)");
            return c(arrayList, upperBounds, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(q3));
        }
        if (!(interfaceC1969jG instanceof InterfaceC1977s)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((InterfaceC1977s) interfaceC1969jG).getTypeParameters();
        kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(typeParameters));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            K kX2 = ((kotlin.reflect.jvm.internal.impl.descriptors.Q) it2.next()).x();
            kotlin.jvm.internal.h.f(kX2, "getTypeConstructor(...)");
            arrayList2.add(kX2);
        }
        List upperBounds2 = q3.getUpperBounds();
        kotlin.jvm.internal.h.f(upperBounds2, "getUpperBounds(...)");
        return c(arrayList2, upperBounds2, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(q3));
    }

    public static boolean x(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, Pc.c cVar, Pc.c cVar2) {
        if (bVar.t(cVar) == bVar.t(cVar2) && bVar.h(cVar) == bVar.h(cVar2)) {
            if ((bVar.s0(cVar) == null) == (bVar.s0(cVar2) == null) && bVar.a(bVar.r(cVar), bVar.r(cVar2))) {
                if (!bVar.D(cVar, cVar2)) {
                    int iT = bVar.t(cVar);
                    for (int i3 = 0; i3 < iT; i3++) {
                        Pc.e eVarV = bVar.V(cVar, i3);
                        Pc.e eVarV2 = bVar.V(cVar2, i3);
                        if (bVar.n0(eVarV) == bVar.n0(eVarV2) && (bVar.n0(eVarV) || (bVar.q(eVarV) == bVar.q(eVarV2) && y(bVar, bVar.S(eVarV), bVar.S(eVarV2))))) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean y(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, Pc.b bVar2, Pc.b bVar3) {
        if (bVar2 == bVar3) {
            return true;
        }
        A aZ = bVar.z(bVar2);
        A aZ2 = bVar.z(bVar3);
        if (aZ != null && aZ2 != null) {
            return x(bVar, aZ, aZ2);
        }
        AbstractC2032q abstractC2032qK0 = bVar.k0(bVar2);
        AbstractC2032q abstractC2032qK1 = bVar.k0(bVar3);
        return abstractC2032qK0 != null && abstractC2032qK1 != null && x(bVar, bVar.o0(abstractC2032qK0), bVar.o0(abstractC2032qK1)) && x(bVar, bVar.a0(abstractC2032qK0), bVar.a0(abstractC2032qK1));
    }

    public static S z(List list, P p3, InterfaceC1969j interfaceC1969j, ArrayList arrayList) {
        if (p3 == null) {
            a(1);
            throw null;
        }
        if (interfaceC1969j == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        S sA = A(list, p3, interfaceC1969j, arrayList, null);
        if (sA != null) {
            return sA;
        }
        throw new AssertionError("Substitution failed");
    }

    public abstract Pc.c C(J j, Pc.b bVar);
}
