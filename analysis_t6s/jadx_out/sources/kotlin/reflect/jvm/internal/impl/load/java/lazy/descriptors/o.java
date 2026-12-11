package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractC1986b;
import kotlin.reflect.jvm.internal.impl.load.java.C1987c;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo$Result;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.W;
import p201pc.AbstractC2180m;
import p201pc.AbstractC2181n;
import p201pc.H;
import p201pc.I;
import p201pc.J;
import p201pc.P;
import p201pc.Q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends B {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f34245v = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1964e f34246n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j f34247o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f34248p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34249q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34250r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34251s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34252t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34253u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(U2.a c, InterfaceC1964e interfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jClass, boolean z10, o oVar) {
        super(c, oVar);
        kotlin.jvm.internal.h.g(c, "c");
        kotlin.jvm.internal.h.g(jClass, "jClass");
        this.f34246n = interfaceC1964e;
        this.f34247o = jClass;
        this.f34248p = z10;
        kotlin.reflect.jvm.internal.impl.storage.n nVar = ((p266vc.a) c.f5075b).f37968a;
        k kVar = new k(this, c);
        kotlin.reflect.jvm.internal.impl.storage.k kVar2 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar2.getClass();
        this.f34249q = new kotlin.reflect.jvm.internal.impl.storage.i(kVar2, kVar);
        l lVar = new l(this, 0);
        kotlin.reflect.jvm.internal.impl.storage.k kVar3 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar3.getClass();
        this.f34250r = new kotlin.reflect.jvm.internal.impl.storage.i(kVar3, lVar);
        k kVar4 = new k(c, this);
        kotlin.reflect.jvm.internal.impl.storage.k kVar5 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar5.getClass();
        this.f34251s = new kotlin.reflect.jvm.internal.impl.storage.i(kVar5, kVar4);
        l lVar2 = new l(this, 1);
        kotlin.reflect.jvm.internal.impl.storage.k kVar6 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar6.getClass();
        this.f34252t = new kotlin.reflect.jvm.internal.impl.storage.i(kVar6, lVar2);
        this.f34253u = ((kotlin.reflect.jvm.internal.impl.storage.k) nVar).d(new Gc.k(2, this, c));
    }

    public static L A(L l3, InterfaceC1977s interfaceC1977s, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return l3;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            InterfaceC1977s interfaceC1977s2 = (L) it.next();
            if (!l3.equals(interfaceC1977s2) && ((p201pc.t) interfaceC1977s2).f37279C == null && D(interfaceC1977s2, interfaceC1977s)) {
                InterfaceC1977s interfaceC1977sBuild = l3.M0().r().build();
                kotlin.jvm.internal.h.d(interfaceC1977sBuild);
                return (L) interfaceC1977sBuild;
            }
        }
        return l3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    /* JADX WARN: Multi-variable type inference failed */
    public static L B(L l3) {
        kotlin.reflect.jvm.internal.impl.name.c cVarG;
        List listN = ((p201pc.t) l3).N();
        kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
        InterfaceC1971l interfaceC1971l = (U) kotlin.collections.s.M0(listN);
        if (interfaceC1971l != null) {
            InterfaceC1966g interfaceC1966gA = ((Q) interfaceC1971l).getType().s().a();
            if (interfaceC1966gA != null) {
                kotlin.reflect.jvm.internal.impl.name.e eVarH = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(interfaceC1966gA);
                if (!eVarH.d()) {
                    eVarH = null;
                }
                if (eVarH != null) {
                    cVarG = eVarH.g();
                } else {
                    cVarG = null;
                }
            } else {
                cVarG = null;
            }
            if (!kotlin.jvm.internal.h.b(cVarG, p152lc.o.f35754g)) {
                interfaceC1971l = null;
            }
            if (interfaceC1971l != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.r rVarM0 = l3.M0();
                List listN2 = ((p201pc.t) l3).N();
                kotlin.jvm.internal.h.f(listN2, "getValueParameters(...)");
                L l10 = (L) rVarM0.f(kotlin.collections.s.A0(1, listN2)).y(((N) ((Q) interfaceC1971l).getType().p().get(0)).b()).build();
                J j = (J) l10;
                if (j != null) {
                    j.f37295v = true;
                }
                return l10;
            }
        }
        return null;
    }

    public static boolean D(InterfaceC1977s interfaceC1977s, InterfaceC1977s interfaceC1977s2) {
        OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultB = Gc.n.c.n(interfaceC1977s2, interfaceC1977s, true).b();
        kotlin.jvm.internal.h.f(overridingUtil$OverrideCompatibilityInfo$ResultB, "getResult(...)");
        return overridingUtil$OverrideCompatibilityInfo$ResultB == OverridingUtil$OverrideCompatibilityInfo$Result.OVERRIDABLE && !F0.a.x(interfaceC1977s2, interfaceC1977s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean E(L l3, L l10) {
        int i3 = AbstractC1986b.f34151l;
        kotlin.jvm.internal.h.g(l3, "<this>");
        if (kotlin.jvm.internal.h.b(((AbstractC2180m) l3).getName().b(), "removeAt") && kotlin.jvm.internal.h.b(com.th3rdwave.safeareacontext.g.m(l3), kotlin.reflect.jvm.internal.impl.load.java.C.f34146g.f34140e)) {
            l10 = ((J) l10).a();
        }
        kotlin.jvm.internal.h.d(l10);
        return D(l10, l3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static L F(kotlin.reflect.jvm.internal.impl.descriptors.J j, String str, Function1 function1) {
        L l3;
        Iterator it = ((Iterable) function1.invoke(kotlin.reflect.jvm.internal.impl.name.h.e(str))).iterator();
        do {
            l3 = null;
            l3 = null;
            l3 = null;
            if (!it.hasNext()) {
                break;
            }
            L l10 = (L) it.next();
            p201pc.t tVar = (p201pc.t) l10;
            if (tVar.N().size() == 0) {
                kotlin.reflect.jvm.internal.impl.types.checker.n nVar = kotlin.reflect.jvm.internal.impl.types.checker.d.f34851a;
                AbstractC2037w abstractC2037w = tVar.f37283h;
                if (abstractC2037w == null ? false : nVar.b(abstractC2037w, j.getType())) {
                    l3 = l10;
                }
            }
        } while (l3 == null);
        return l3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [kotlin.reflect.jvm.internal.impl.descriptors.L] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.L] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.reflect.jvm.internal.impl.descriptors.U] */
    public static L H(kotlin.reflect.jvm.internal.impl.descriptors.J j, Function1 function1) {
        ?? r3;
        AbstractC2037w abstractC2037w;
        String strB = j.getName().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        Iterator it = ((Iterable) function1.invoke(kotlin.reflect.jvm.internal.impl.name.h.e(kotlin.reflect.jvm.internal.impl.load.java.u.b(strB)))).iterator();
        do {
            r3 = 0;
            r3 = 0;
            r3 = 0;
            r3 = 0;
            r3 = 0;
            if (!it.hasNext()) {
                break;
            }
            ?? r5 = (L) it.next();
            p201pc.t tVar = (p201pc.t) r5;
            if (tVar.N().size() == 1 && (abstractC2037w = tVar.f37283h) != null) {
                kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
                if (p152lc.i.C(abstractC2037w, p152lc.n.f35729d)) {
                    kotlin.reflect.jvm.internal.impl.types.checker.n nVar = kotlin.reflect.jvm.internal.impl.types.checker.d.f34851a;
                    List listN = tVar.N();
                    kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                    if (nVar.a(((Q) ((U) kotlin.collections.s.T0(listN))).getType(), j.getType())) {
                        r3 = r5;
                    }
                }
            }
        } while (r3 == 0);
        return r3;
    }

    public static boolean K(L l3, InterfaceC1977s interfaceC1977s) {
        String strL = com.th3rdwave.safeareacontext.g.l(l3, 2);
        InterfaceC1977s interfaceC1977sA = interfaceC1977s.a();
        kotlin.jvm.internal.h.f(interfaceC1977sA, "getOriginal(...)");
        return strL.equals(com.th3rdwave.safeareacontext.g.l(interfaceC1977sA, 2)) && !D(l3, interfaceC1977s);
    }

    public final boolean C(kotlin.reflect.jvm.internal.impl.descriptors.J j, Function1 function1) {
        if (p000a.a.R(j)) {
            return false;
        }
        InterfaceC1971l interfaceC1971lG = G(j, function1);
        InterfaceC1971l interfaceC1971lH = H(j, function1);
        if (interfaceC1971lG == null) {
            return false;
        }
        if (j.U()) {
            return interfaceC1971lH != null && ((p201pc.t) interfaceC1971lH).o() == ((p201pc.t) interfaceC1971lG).o();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final L G(kotlin.reflect.jvm.internal.impl.descriptors.J j, Function1 function1) {
        kotlin.reflect.jvm.internal.impl.name.h hVar;
        H getter = j.getGetter();
        String strB = null;
        H h10 = getter != null ? (H) J.c.E(getter) : null;
        if (h10 != null) {
            p152lc.i.y(h10);
            InterfaceC1962c interfaceC1962cB = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.k(h10), C1987c.f34153d);
            if (interfaceC1962cB != null && (hVar = (kotlin.reflect.jvm.internal.impl.name.h) kotlin.reflect.jvm.internal.impl.load.java.e.f34168a.get(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(interfaceC1962cB))) != null) {
                strB = hVar.b();
            }
        }
        if (strB != null && !J.c.I(this.f34246n, h10)) {
            return F(j, strB, function1);
        }
        String strB2 = j.getName().b();
        kotlin.jvm.internal.h.f(strB2, "asString(...)");
        return F(j, kotlin.reflect.jvm.internal.impl.load.java.u.a(strB2), function1);
    }

    public final LinkedHashSet I(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        Collection collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            kotlin.collections.y.l0(((AbstractC2037w) it.next()).M().e(hVar, NoLookupLocation.WHEN_GET_SUPER_MEMBERS), linkedHashSet);
        }
        return linkedHashSet;
    }

    public final Set J(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        Collection collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionC = ((AbstractC2037w) it.next()).M().c(hVar, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(collectionC));
            Iterator it2 = collectionC.iterator();
            while (it2.hasNext()) {
                arrayList2.add((kotlin.reflect.jvm.internal.impl.descriptors.J) it2.next());
            }
            kotlin.collections.y.l0(arrayList2, arrayList);
        }
        return kotlin.collections.s.j1(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:1: B:55:0x012a->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[LOOP:3: B:73:0x0183->B:109:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x014e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0168  */
    /* JADX WARN: Code duplicated, block: B:72:0x017f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01af  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cc A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean L(L l3) {
        Collection collectionC0;
        kotlin.reflect.jvm.internal.impl.name.h hVar;
        kotlin.reflect.jvm.internal.impl.name.h name;
        L lB;
        LinkedHashSet<L> linkedHashSetI;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        InterfaceC1977s interfaceC1977sA;
        ArrayList arrayList2;
        L l10;
        Iterator it3;
        L l11;
        AbstractC2180m abstractC2180m = (AbstractC2180m) l3;
        kotlin.reflect.jvm.internal.impl.name.h name2 = abstractC2180m.getName();
        kotlin.jvm.internal.h.f(name2, "getName(...)");
        String strB = name2.b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        kotlin.reflect.jvm.internal.impl.name.c cVar = kotlin.reflect.jvm.internal.impl.load.java.u.f34297a;
        if (kotlin.text.x.v0(strB, TmpConstant.PROPERTY_IDENTIFIER_GET, false) || kotlin.text.x.v0(strB, az.f24049ae, false)) {
            kotlin.reflect.jvm.internal.impl.name.h hVarL = G2.a.L(name2, TmpConstant.PROPERTY_IDENTIFIER_GET, null, 12);
            if (hVarL == null) {
                hVarL = G2.a.L(name2, az.f24049ae, null, 8);
            }
            collectionC0 = kotlin.collections.t.c0(hVarL);
        } else if (kotlin.text.x.v0(strB, TmpConstant.PROPERTY_IDENTIFIER_SET, false)) {
            collectionC0 = kotlin.collections.p.t0(new kotlin.reflect.jvm.internal.impl.name.h[]{G2.a.L(name2, TmpConstant.PROPERTY_IDENTIFIER_SET, null, 4), G2.a.L(name2, TmpConstant.PROPERTY_IDENTIFIER_SET, az.f24049ae, 4)});
        } else {
            collectionC0 = (List) kotlin.reflect.jvm.internal.impl.load.java.e.f34169b.get(name2);
            if (collectionC0 == null) {
                collectionC0 = EmptyList.INSTANCE;
            }
        }
        if (collectionC0 != null && collectionC0.isEmpty()) {
            ArrayList arrayList3 = kotlin.reflect.jvm.internal.impl.load.java.C.f34141a;
            kotlin.reflect.jvm.internal.impl.name.h name3 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name3, "getName(...)");
            hVar = (kotlin.reflect.jvm.internal.impl.name.h) kotlin.reflect.jvm.internal.impl.load.java.C.k.get(name3);
            if (hVar == null) {
                int i3 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
                name = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
                    lB = B(l3);
                    if (lB == null) {
                        return true;
                    }
                    kotlin.reflect.jvm.internal.impl.name.h name4 = abstractC2180m.getName();
                    kotlin.jvm.internal.h.f(name4, "getName(...)");
                    linkedHashSetI = I(name4);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    for (L l12 : linkedHashSetI) {
                        if (l12.isSuspend()) {
                        }
                    }
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name5 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name5, "getName(...)");
                LinkedHashSet linkedHashSetI2 = I(name5);
                arrayList = new ArrayList();
                it = linkedHashSetI2.iterator();
                while (it.hasNext()) {
                    interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
                    if (interfaceC1977sA != null) {
                        arrayList.add(interfaceC1977sA);
                    }
                }
                if (arrayList.isEmpty()) {
                    lB = B(l3);
                    if (lB == null) {
                        return true;
                    }
                    kotlin.reflect.jvm.internal.impl.name.h name6 = abstractC2180m.getName();
                    kotlin.jvm.internal.h.f(name6, "getName(...)");
                    linkedHashSetI = I(name6);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r0.hasNext()) {
                        if (l12.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(l3, (InterfaceC1977s) it2.next())) {
                    }
                }
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name7 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name7, "getName(...)");
                linkedHashSetI = I(name7);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            LinkedHashSet linkedHashSetI3 = I(hVar);
            arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI3) {
                l11 = (L) obj;
                kotlin.jvm.internal.h.g(l11, "<this>");
                if (J.c.E(l11) != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                int i10 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
                name = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
                    lB = B(l3);
                    if (lB == null) {
                        return true;
                    }
                    kotlin.reflect.jvm.internal.impl.name.h name8 = abstractC2180m.getName();
                    kotlin.jvm.internal.h.f(name8, "getName(...)");
                    linkedHashSetI = I(name8);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r0.hasNext()) {
                        if (l12.isSuspend()) {
                        }
                    }
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name9 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name9, "getName(...)");
                LinkedHashSet linkedHashSetI4 = I(name9);
                arrayList = new ArrayList();
                it = linkedHashSetI4.iterator();
                while (it.hasNext()) {
                    interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
                    if (interfaceC1977sA != null) {
                        arrayList.add(interfaceC1977sA);
                    }
                }
                if (arrayList.isEmpty()) {
                    lB = B(l3);
                    if (lB == null) {
                        return true;
                    }
                    kotlin.reflect.jvm.internal.impl.name.h name10 = abstractC2180m.getName();
                    kotlin.jvm.internal.h.f(name10, "getName(...)");
                    linkedHashSetI = I(name10);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r0.hasNext()) {
                        if (l12.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(l3, (InterfaceC1977s) it2.next())) {
                    }
                }
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name11 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name11, "getName(...)");
                linkedHashSetI = I(name11);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.descriptors.r rVarM0 = l3.M0();
            rVarM0.s(hVar);
            rVarM0.H();
            rVarM0.v();
            InterfaceC1977s interfaceC1977sBuild = rVarM0.build();
            kotlin.jvm.internal.h.d(interfaceC1977sBuild);
            l10 = (L) interfaceC1977sBuild;
            if (arrayList2.isEmpty()) {
                int i11 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
                name = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
                    lB = B(l3);
                    if (lB == null) {
                        return true;
                    }
                    kotlin.reflect.jvm.internal.impl.name.h name12 = abstractC2180m.getName();
                    kotlin.jvm.internal.h.f(name12, "getName(...)");
                    linkedHashSetI = I(name12);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r0.hasNext()) {
                        if (l12.isSuspend()) {
                        }
                    }
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name13 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name13, "getName(...)");
                LinkedHashSet linkedHashSetI5 = I(name13);
                arrayList = new ArrayList();
                it = linkedHashSetI5.iterator();
                while (it.hasNext()) {
                    interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
                    if (interfaceC1977sA != null) {
                        arrayList.add(interfaceC1977sA);
                    }
                }
                if (arrayList.isEmpty()) {
                    lB = B(l3);
                    if (lB == null) {
                        return true;
                    }
                    kotlin.reflect.jvm.internal.impl.name.h name14 = abstractC2180m.getName();
                    kotlin.jvm.internal.h.f(name14, "getName(...)");
                    linkedHashSetI = I(name14);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r0.hasNext()) {
                        if (l12.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(l3, (InterfaceC1977s) it2.next())) {
                    }
                }
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name15 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name15, "getName(...)");
                linkedHashSetI = I(name15);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (E((L) it3.next(), l10)) {
                }
            }
            int i12 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
            name = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name16 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name16, "getName(...)");
                linkedHashSetI = I(name16);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name17 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name17, "getName(...)");
            LinkedHashSet linkedHashSetI6 = I(name17);
            arrayList = new ArrayList();
            it = linkedHashSetI6.iterator();
            while (it.hasNext()) {
                interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
                if (interfaceC1977sA != null) {
                    arrayList.add(interfaceC1977sA);
                }
            }
            if (arrayList.isEmpty()) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name18 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name18, "getName(...)");
                linkedHashSetI = I(name18);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(l3, (InterfaceC1977s) it2.next())) {
                }
            }
            lB = B(l3);
            if (lB == null) {
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name19 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name19, "getName(...)");
            linkedHashSetI = I(name19);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r0.hasNext()) {
                if (l12.isSuspend()) {
                }
            }
            return true;
        }
        Iterator it4 = collectionC0.iterator();
        while (it4.hasNext()) {
            Set<kotlin.reflect.jvm.internal.impl.descriptors.J> setJ = J((kotlin.reflect.jvm.internal.impl.name.h) it4.next());
            if (!(setJ instanceof Collection) || !setJ.isEmpty()) {
                for (kotlin.reflect.jvm.internal.impl.descriptors.J j : setJ) {
                    if (C(j, new Gc.k(3, l3, this))) {
                        if (!j.U()) {
                            String strB2 = abstractC2180m.getName().b();
                            kotlin.jvm.internal.h.f(strB2, "asString(...)");
                            if (!kotlin.text.x.v0(strB2, TmpConstant.PROPERTY_IDENTIFIER_SET, false)) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = kotlin.reflect.jvm.internal.impl.load.java.C.f34141a;
        kotlin.reflect.jvm.internal.impl.name.h name20 = abstractC2180m.getName();
        kotlin.jvm.internal.h.f(name20, "getName(...)");
        hVar = (kotlin.reflect.jvm.internal.impl.name.h) kotlin.reflect.jvm.internal.impl.load.java.C.k.get(name20);
        if (hVar == null) {
            int i13 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
            name = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name110 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name110, "getName(...)");
                linkedHashSetI = I(name110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend() || !D(lB, l12)) {
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name111 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name111, "getName(...)");
            LinkedHashSet linkedHashSetI7 = I(name111);
            arrayList = new ArrayList();
            it = linkedHashSetI7.iterator();
            while (it.hasNext()) {
                interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
                if (interfaceC1977sA != null) {
                    arrayList.add(interfaceC1977sA);
                }
            }
            if (arrayList.isEmpty()) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name112 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name112, "getName(...)");
                linkedHashSetI = I(name112);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(l3, (InterfaceC1977s) it2.next())) {
                }
            }
            lB = B(l3);
            if (lB == null) {
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name113 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name113, "getName(...)");
            linkedHashSetI = I(name113);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r0.hasNext()) {
                if (l12.isSuspend()) {
                }
            }
            return true;
        }
        LinkedHashSet linkedHashSetI8 = I(hVar);
        arrayList2 = new ArrayList();
        while (r3.hasNext()) {
            l11 = (L) obj;
            kotlin.jvm.internal.h.g(l11, "<this>");
            if (J.c.E(l11) != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            int i14 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
            name = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name114 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name114, "getName(...)");
                linkedHashSetI = I(name114);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name115 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name115, "getName(...)");
            LinkedHashSet linkedHashSetI9 = I(name115);
            arrayList = new ArrayList();
            it = linkedHashSetI9.iterator();
            while (it.hasNext()) {
                interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
                if (interfaceC1977sA != null) {
                    arrayList.add(interfaceC1977sA);
                }
            }
            if (arrayList.isEmpty()) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name116 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name116, "getName(...)");
                linkedHashSetI = I(name116);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(l3, (InterfaceC1977s) it2.next())) {
                }
            }
            lB = B(l3);
            if (lB == null) {
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name117 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name117, "getName(...)");
            linkedHashSetI = I(name117);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r0.hasNext()) {
                if (l12.isSuspend()) {
                }
            }
            return true;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.r rVarM1 = l3.M0();
        rVarM1.s(hVar);
        rVarM1.H();
        rVarM1.v();
        InterfaceC1977s interfaceC1977sBuild2 = rVarM1.build();
        kotlin.jvm.internal.h.d(interfaceC1977sBuild2);
        l10 = (L) interfaceC1977sBuild2;
        if (arrayList2.isEmpty()) {
            int i15 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
            name = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name118 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name118, "getName(...)");
                linkedHashSetI = I(name118);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name119 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name119, "getName(...)");
            LinkedHashSet linkedHashSetI10 = I(name119);
            arrayList = new ArrayList();
            it = linkedHashSetI10.iterator();
            while (it.hasNext()) {
                interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
                if (interfaceC1977sA != null) {
                    arrayList.add(interfaceC1977sA);
                }
            }
            if (arrayList.isEmpty()) {
                lB = B(l3);
                if (lB == null) {
                    return true;
                }
                kotlin.reflect.jvm.internal.impl.name.h name1110 = abstractC2180m.getName();
                kotlin.jvm.internal.h.f(name1110, "getName(...)");
                linkedHashSetI = I(name1110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r0.hasNext()) {
                    if (l12.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(l3, (InterfaceC1977s) it2.next())) {
                }
            }
            lB = B(l3);
            if (lB == null) {
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name1111 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name1111, "getName(...)");
            linkedHashSetI = I(name1111);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r0.hasNext()) {
                if (l12.isSuspend()) {
                }
            }
            return true;
        }
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            if (E((L) it3.next(), l10)) {
            }
        }
        int i16 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l;
        name = abstractC2180m.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        if (!kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
            lB = B(l3);
            if (lB == null) {
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name1112 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name1112, "getName(...)");
            linkedHashSetI = I(name1112);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r0.hasNext()) {
                if (l12.isSuspend()) {
                }
            }
            return true;
        }
        kotlin.reflect.jvm.internal.impl.name.h name1113 = abstractC2180m.getName();
        kotlin.jvm.internal.h.f(name1113, "getName(...)");
        LinkedHashSet linkedHashSetI11 = I(name1113);
        arrayList = new ArrayList();
        it = linkedHashSetI11.iterator();
        while (it.hasNext()) {
            interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a((L) it.next());
            if (interfaceC1977sA != null) {
                arrayList.add(interfaceC1977sA);
            }
        }
        if (arrayList.isEmpty()) {
            lB = B(l3);
            if (lB == null) {
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h name1114 = abstractC2180m.getName();
            kotlin.jvm.internal.h.f(name1114, "getName(...)");
            linkedHashSetI = I(name1114);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r0.hasNext()) {
                if (l12.isSuspend()) {
                }
            }
            return true;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (K(l3, (InterfaceC1977s) it2.next())) {
            }
        }
        lB = B(l3);
        if (lB == null) {
            return true;
        }
        kotlin.reflect.jvm.internal.impl.name.h name1115 = abstractC2180m.getName();
        kotlin.jvm.internal.h.f(name1115, "getName(...)");
        linkedHashSetI = I(name1115);
        if (linkedHashSetI.isEmpty()) {
            return true;
        }
        while (r0.hasNext()) {
            if (l12.isSuspend()) {
            }
        }
        return true;
        return false;
    }

    public final void M(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        com.ugreen.unisdk.h6magic.custom.ota.a.Y(((p266vc.a) this.f34181b.f5075b).f37978n, location, this.f34246n, name);
    }

    public final ArrayList N(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        Collection collectionD = ((InterfaceC1990c) this.f34183e.invoke()).d(hVar);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(collectionD));
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(t((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        LinkedHashSet linkedHashSetI = I(hVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            L l3 = (L) obj;
            kotlin.jvm.internal.h.g(l3, "<this>");
            if (J.c.E(l3) == null && kotlin.reflect.jvm.internal.impl.load.java.d.a(l3) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B, Lc.o, Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        M(name, location);
        return super.c(name, location);
    }

    @Override // Lc.o, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.reflect.jvm.internal.impl.storage.j jVar;
        InterfaceC1964e interfaceC1964e;
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        M(name, location);
        o oVar = (o) this.c;
        return (oVar == null || (jVar = oVar.f34253u) == null || (interfaceC1964e = (InterfaceC1964e) jVar.invoke(name)) == null) ? (InterfaceC1966g) this.f34253u.invoke(name) : interfaceC1964e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B, Lc.o, Lc.n
    public final Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        M(name, location);
        return super.e(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set h(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return kotlin.collections.J.V((Set) this.f34250r.invoke(), ((Map) this.f34252t.invoke()).keySet());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set i(Lc.f kindFilter, Lc.k kVar) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        InterfaceC1964e interfaceC1964e = this.f34246n;
        Collection collectionR = interfaceC1964e.x().r();
        kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionR.iterator();
        while (it.hasNext()) {
            kotlin.collections.y.l0(((AbstractC2037w) it.next()).M().b(), linkedHashSet);
        }
        kotlin.reflect.jvm.internal.impl.storage.i iVar = this.f34183e;
        linkedHashSet.addAll(((InterfaceC1990c) iVar.invoke()).a());
        linkedHashSet.addAll(((InterfaceC1990c) iVar.invoke()).b());
        linkedHashSet.addAll(h(kindFilter, kVar));
        U2.a aVar = this.f34181b;
        linkedHashSet.addAll(((Jc.a) ((p266vc.a) aVar.f5075b).x).e(interfaceC1964e, aVar));
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final void j(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) throws IllegalAccessException, InvocationTargetException {
        kotlin.jvm.internal.h.g(name, "name");
        boolean zH = this.f34247o.h();
        InterfaceC1964e interfaceC1964e = this.f34246n;
        U2.a aVar = this.f34181b;
        if (zH) {
            kotlin.reflect.jvm.internal.impl.storage.i iVar = this.f34183e;
            if (((InterfaceC1990c) iVar.invoke()).e(name) != null) {
                if (arrayList.isEmpty()) {
                    kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v vVarE = ((InterfaceC1990c) iVar.invoke()).e(name);
                    kotlin.jvm.internal.h.d(vVarE);
                    p266vc.c cVarZ = com.facebook.imagepipeline.nativecode.b.Z(aVar, vVarE);
                    p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
                    kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVarV1 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.V1(interfaceC1964e, cVarZ, vVarE.c(), aVar2.j.c(vVarE), true);
                    AbstractC2037w abstractC2037wL = ((p082g1.c) aVar.f5078f).l(vVarE.f(), G2.a.R(TypeUsage.COMMON, false, null, 6));
                    p201pc.u uVarP = p();
                    EmptyList emptyList = EmptyList.INSTANCE;
                    Modality.Companion.getClass();
                    eVarV1.U1(null, uVarP, emptyList, emptyList, emptyList, abstractC2037wL, Modality.OPEN, AbstractC1973n.f34075e, null);
                    eVarV1.W1(false, false);
                    aVar2.f37973g.getClass();
                    arrayList.add(eVarV1);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((p201pc.t) ((L) it.next())).N().isEmpty()) {
                        }
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v vVarE2 = ((InterfaceC1990c) iVar.invoke()).e(name);
                    kotlin.jvm.internal.h.d(vVarE2);
                    p266vc.c cVarZ2 = com.facebook.imagepipeline.nativecode.b.Z(aVar, vVarE2);
                    p266vc.a aVar3 = (p266vc.a) aVar.f5075b;
                    kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVarV2 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.V1(interfaceC1964e, cVarZ2, vVarE2.c(), aVar3.j.c(vVarE2), true);
                    AbstractC2037w abstractC2037wL2 = ((p082g1.c) aVar.f5078f).l(vVarE2.f(), G2.a.R(TypeUsage.COMMON, false, null, 6));
                    p201pc.u uVarP2 = p();
                    EmptyList emptyList2 = EmptyList.INSTANCE;
                    Modality.Companion.getClass();
                    eVarV2.U1(null, uVarP2, emptyList2, emptyList2, emptyList2, abstractC2037wL2, Modality.OPEN, AbstractC1973n.f34075e, null);
                    eVarV2.W1(false, false);
                    aVar3.f37973g.getClass();
                    arrayList.add(eVarV2);
                }
            }
        }
        ((Jc.a) ((p266vc.a) aVar.f5075b).x).b(interfaceC1964e, name, arrayList, aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final InterfaceC1990c k() {
        return new C1988a(this.f34247o, m.f34238b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final void m(LinkedHashSet linkedHashSet, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        LinkedHashSet linkedHashSetI = I(name);
        ArrayList arrayList = kotlin.reflect.jvm.internal.impl.load.java.C.f34141a;
        if (!kotlin.reflect.jvm.internal.impl.load.java.C.j.contains(name) && !kotlin.reflect.jvm.internal.impl.load.java.d.b(name)) {
            if (!linkedHashSetI.isEmpty()) {
                Iterator it = linkedHashSetI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC1977s) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI) {
                if (L((L) obj)) {
                    arrayList2.add(obj);
                }
            }
            w(linkedHashSet, name, arrayList2, false);
            return;
        }
        int i3 = Vc.h.c;
        Vc.h hVarF = Vc.k.f();
        LinkedHashSet linkedHashSetM0 = p000a.a.m0(name, linkedHashSetI, EmptyList.INSTANCE, this.f34246n, kotlin.reflect.jvm.internal.impl.serialization.deserialization.o.f34771a, ((kotlin.reflect.jvm.internal.impl.types.checker.n) ((p266vc.a) this.f34181b.f5075b).f37985u).f34869d);
        x(name, linkedHashSet, linkedHashSetM0, linkedHashSet, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$3(this));
        x(name, linkedHashSet, linkedHashSetM0, hVarF, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$4(this));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((L) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(linkedHashSet, name, kotlin.collections.s.P0(hVarF, arrayList3), true);
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final void n(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        Set setJ1;
        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar;
        kotlin.jvm.internal.h.g(name, "name");
        boolean zIsAnnotation = this.f34247o.f34110a.isAnnotation();
        U2.a aVar = this.f34181b;
        if (zIsAnnotation && (sVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) kotlin.collections.s.U0(((InterfaceC1990c) this.f34183e.invoke()).d(name))) != null) {
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.f fVarO1 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.f.O1(this.f34246n, com.facebook.imagepipeline.nativecode.b.Z(aVar, sVar), Modality.FINAL, Q3.l.g0(sVar.e()), false, sVar.c(), ((p266vc.a) aVar.f5075b).j.c(sVar), false);
            H hF = Gc.p.f(fVarO1, p177nc.f.f36174a);
            fVarO1.K1(hF, null, null, null);
            kotlin.jvm.internal.h.g(aVar, "<this>");
            AbstractC2037w abstractC2037wL = B.l(sVar, new U2.a((p266vc.a) aVar.f5075b, new Y6.a(aVar, fVarO1, sVar, 0), aVar.f5076d));
            EmptyList emptyList = EmptyList.INSTANCE;
            fVarO1.N1(abstractC2037wL, emptyList, p(), null, emptyList);
            hF.f37207n = abstractC2037wL;
            arrayList.add(fVarO1);
        }
        Set setJ = J(name);
        if (setJ.isEmpty()) {
            return;
        }
        int i3 = Vc.h.c;
        Vc.h hVarF = Vc.k.f();
        AbstractCollection abstractCollectionF = Vc.k.f();
        y(setJ, arrayList, hVarF, new n(this, 0));
        if (hVarF.isEmpty()) {
            setJ1 = kotlin.collections.s.j1(setJ);
        } else if (hVarF instanceof Set) {
            Set linkedHashSet = new LinkedHashSet();
            for (Object obj : setJ) {
                if (!hVarF.contains(obj)) {
                    linkedHashSet.add(obj);
                }
            }
            setJ1 = linkedHashSet;
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(setJ);
            linkedHashSet2.removeAll(hVarF);
            setJ1 = linkedHashSet2;
        }
        y(setJ1, abstractCollectionF, null, new n(this, 1));
        LinkedHashSet linkedHashSetV = kotlin.collections.J.V(setJ, abstractCollectionF);
        p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
        arrayList.addAll(p000a.a.m0(name, linkedHashSetV, arrayList, this.f34246n, aVar2.f37972f, ((kotlin.reflect.jvm.internal.impl.types.checker.n) aVar2.f37985u).f34869d));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final Set o(Lc.f kindFilter) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        if (this.f34247o.f34110a.isAnnotation()) {
            return b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((InterfaceC1990c) this.f34183e.invoke()).c());
        Collection collectionR = this.f34246n.x().r();
        kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
        Iterator it = collectionR.iterator();
        while (it.hasNext()) {
            kotlin.collections.y.l0(((AbstractC2037w) it.next()).M().g(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final p201pc.u p() {
        InterfaceC1964e interfaceC1964e = this.f34246n;
        if (interfaceC1964e != null) {
            int i3 = Gc.e.f2328a;
            return interfaceC1964e.S0();
        }
        Gc.e.a(0);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final InterfaceC1969j q() {
        return this.f34246n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final boolean r(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        if (this.f34247o.f34110a.isAnnotation()) {
            return false;
        }
        return L(eVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final A s(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s method, ArrayList arrayList, AbstractC2037w abstractC2037w, List valueParameters) {
        kotlin.jvm.internal.h.g(method, "method");
        kotlin.jvm.internal.h.g(valueParameters, "valueParameters");
        ((p266vc.a) this.f34181b.f5075b).f37971e.getClass();
        if (this.f34246n != null) {
            List list = Collections.EMPTY_LIST;
            if (list != null) {
                return new A(abstractC2037w, valueParameters, arrayList, list);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case 5:
                objArr[0] = "descriptor";
                break;
            case 6:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final String toString() {
        return "Lazy Java member scope for " + this.f34247o.d();
    }

    public final void v(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVar, int i3, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar, AbstractC2037w abstractC2037w, AbstractC2037w abstractC2037w2) {
        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f kVar;
        kotlin.reflect.jvm.internal.impl.name.h hVarC = sVar.c();
        if (abstractC2037w == null) {
            kotlin.reflect.jvm.internal.impl.types.U.a(2);
            throw null;
        }
        W wG = kotlin.reflect.jvm.internal.impl.types.U.g(abstractC2037w, false);
        Object defaultValue = sVar.f34118a.getDefaultValue();
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List list = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.f34101a;
            if (Enum.class.isAssignableFrom(cls)) {
                kVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o(null, (Enum) defaultValue);
            } else if (defaultValue instanceof Annotation) {
                kVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g(null, (Annotation) defaultValue);
            } else if (defaultValue instanceof Object[]) {
                kVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.h(null, (Object[]) defaultValue);
            } else {
                kVar = defaultValue instanceof Class ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k(null, (Class) defaultValue) : new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.q(null, defaultValue);
            }
        } else {
            kVar = null;
        }
        arrayList.add(new P(bVar, null, i3, p177nc.f.f36174a, hVarC, wG, kVar != null, false, false, abstractC2037w2 != null ? kotlin.reflect.jvm.internal.impl.types.U.g(abstractC2037w2, false) : null, ((p266vc.a) this.f34181b.f5075b).j.c(sVar)));
    }

    public final void w(LinkedHashSet linkedHashSet, kotlin.reflect.jvm.internal.impl.name.h hVar, ArrayList arrayList, boolean z10) {
        p266vc.a aVar = (p266vc.a) this.f34181b.f5075b;
        LinkedHashSet<L> linkedHashSetM0 = p000a.a.m0(hVar, arrayList, linkedHashSet, this.f34246n, aVar.f37972f, ((kotlin.reflect.jvm.internal.impl.types.checker.n) aVar.f37985u).f34869d);
        if (!z10) {
            linkedHashSet.addAll(linkedHashSetM0);
            return;
        }
        ArrayList arrayListP0 = kotlin.collections.s.P0(linkedHashSetM0, linkedHashSet);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(linkedHashSetM0));
        for (L lA : linkedHashSetM0) {
            L l3 = (L) J.c.F(lA);
            if (l3 != null) {
                lA = A(lA, l3, arrayListP0);
            }
            arrayList2.add(lA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x(kotlin.reflect.jvm.internal.impl.name.h hVar, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, Function1 function1) {
        L lA;
        Object next;
        L l3;
        L lA2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            L l10 = (L) it.next();
            L l11 = (L) J.c.E(l10);
            L l12 = null;
            if (l11 != null) {
                String strC = J.c.C(l11);
                kotlin.jvm.internal.h.d(strC);
                Iterator it2 = ((Collection) function1.invoke(kotlin.reflect.jvm.internal.impl.name.h.e(strC))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        lA = null;
                        break;
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.r rVarM0 = ((L) it2.next()).M0();
                    rVarM0.s(hVar);
                    rVarM0.H();
                    rVarM0.v();
                    InterfaceC1977s interfaceC1977sBuild = rVarM0.build();
                    kotlin.jvm.internal.h.d(interfaceC1977sBuild);
                    L l13 = (L) interfaceC1977sBuild;
                    if (E(l11, l13)) {
                        lA = A(l13, l11, linkedHashSet);
                        break;
                    }
                }
            } else {
                lA = null;
                break;
            }
            Vc.k.b(abstractSet, lA);
            InterfaceC1977s interfaceC1977sA = kotlin.reflect.jvm.internal.impl.load.java.d.a(l10);
            if (interfaceC1977sA == 0) {
                lA2 = null;
            } else {
                kotlin.reflect.jvm.internal.impl.name.h name = ((AbstractC2180m) interfaceC1977sA).getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                Iterator it3 = ((Iterable) function1.invoke(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!K((L) next, interfaceC1977sA));
                InterfaceC1977s interfaceC1977s = (L) next;
                if (interfaceC1977s != null) {
                    kotlin.reflect.jvm.internal.impl.descriptors.r rVarM1 = interfaceC1977s.M0();
                    List listN = interfaceC1977sA.N();
                    kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listN));
                    Iterator it4 = listN.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((Q) ((U) it4.next())).getType());
                    }
                    List listN2 = ((p201pc.t) interfaceC1977s).N();
                    kotlin.jvm.internal.h.f(listN2, "getValueParameters(...)");
                    rVarM1.f(R5.a.o(arrayList, listN2, interfaceC1977sA));
                    rVarM1.H();
                    rVarM1.v();
                    rVarM1.z();
                    l3 = (L) rVarM1.build();
                } else {
                    l3 = null;
                }
                if (l3 == null) {
                    lA2 = null;
                } else {
                    if (!L(l3)) {
                        l3 = null;
                    }
                    if (l3 != null) {
                        lA2 = A(l3, interfaceC1977sA, linkedHashSet);
                    } else {
                        lA2 = null;
                    }
                }
            }
            Vc.k.b(abstractSet, lA2);
            if (l10.isSuspend()) {
                kotlin.reflect.jvm.internal.impl.name.h name2 = ((AbstractC2180m) l10).getName();
                kotlin.jvm.internal.h.f(name2, "getName(...)");
                Iterator it5 = ((Iterable) function1.invoke(name2)).iterator();
                while (it5.hasNext()) {
                    L lB = B((L) it5.next());
                    if (lB == null || !D(lB, l10)) {
                        lB = null;
                    }
                    if (lB != null) {
                        l12 = lB;
                        break;
                    }
                }
            }
            Vc.k.b(abstractSet, l12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(Set set, AbstractCollection abstractCollection, Vc.h hVar, Function1 function1) {
        L lH;
        I iM;
        kotlin.reflect.jvm.internal.impl.load.java.descriptors.d dVar;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.J j = (kotlin.reflect.jvm.internal.impl.descriptors.J) it.next();
            if (C(j, function1)) {
                L lG = G(j, function1);
                kotlin.jvm.internal.h.d(lG);
                if (j.U()) {
                    lH = H(j, function1);
                    kotlin.jvm.internal.h.d(lH);
                } else {
                    lH = null;
                }
                if (lH != null) {
                    ((p201pc.t) lH).o();
                    ((p201pc.t) lG).o();
                }
                InterfaceC1964e ownerDescriptor = this.f34246n;
                kotlin.jvm.internal.h.g(ownerDescriptor, "ownerDescriptor");
                p201pc.t tVar = (p201pc.t) lG;
                AbstractC2181n abstractC2181n = (AbstractC2181n) lG;
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.d dVar2 = new kotlin.reflect.jvm.internal.impl.load.java.descriptors.d(ownerDescriptor, p177nc.f.f36174a, tVar.o(), tVar.getVisibility(), lH != null, j.getName(), abstractC2181n.b(), null, CallableMemberDescriptor$Kind.DECLARATION, false, null);
                AbstractC2037w abstractC2037w = tVar.f37283h;
                kotlin.jvm.internal.h.d(abstractC2037w);
                EmptyList emptyList = EmptyList.INSTANCE;
                dVar2.N1(abstractC2037w, emptyList, p(), null, emptyList);
                H hL = Gc.p.l(dVar2, ((Ac.c) lG).getAnnotations(), false, abstractC2181n.b());
                hL.f37189m = lG;
                hL.J1(dVar2.getType());
                if (lH != null) {
                    p201pc.t tVar2 = (p201pc.t) lH;
                    List listN = tVar2.N();
                    kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                    Object obj = (U) kotlin.collections.s.E0(listN);
                    if (obj == null) {
                        throw new AssertionError("No parameter found for " + lH);
                    }
                    iM = Gc.p.m(dVar2, ((Ac.c) lH).getAnnotations(), ((Ac.c) obj).getAnnotations(), false, tVar2.getVisibility(), ((AbstractC2181n) lH).b());
                    iM.f37189m = lH;
                } else {
                    iM = null;
                }
                dVar2.K1(hL, iM, null, null);
                dVar = dVar2;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                abstractCollection.add(dVar);
                if (hVar != null) {
                    hVar.add(j);
                    return;
                }
                return;
            }
        }
    }

    public final Collection z() {
        boolean z10 = this.f34248p;
        InterfaceC1964e classDescriptor = this.f34246n;
        if (z10) {
            Collection collectionR = classDescriptor.x().r();
            kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
            return collectionR;
        }
        ((kotlin.reflect.jvm.internal.impl.types.checker.n) ((p266vc.a) this.f34181b.f5075b).f37985u).getClass();
        kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
        Collection collectionR2 = classDescriptor.x().r();
        kotlin.jvm.internal.h.f(collectionR2, "getSupertypes(...)");
        return collectionR2;
    }
}
