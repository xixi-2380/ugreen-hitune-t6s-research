package Hc;

import Gc.n;
import Gc.p;
import Lc.g;
import Lc.j;
import Vc.k;
import androidx.core.view.C0896t;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.jvm.internal.D;
import kotlin.reflect.jvm.internal.G;
import kotlin.reflect.jvm.internal.H;
import kotlin.reflect.jvm.internal.I;
import kotlin.reflect.jvm.internal.J;
import kotlin.reflect.jvm.internal.K;
import kotlin.reflect.jvm.internal.L;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C1991d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.renderer.l;
import kotlin.reflect.jvm.internal.impl.resolve.constants.i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2022g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2021f;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.o0;
import kotlin.reflect.jvm.internal.q0;
import kotlin.reflect.jvm.internal.s0;
import kotlin.text.Regex;
import kotlin.text.x;
import p129jc.C1905b;
import p201pc.AbstractC2169b;
import p201pc.AbstractC2173f;
import p201pc.AbstractC2175h;
import p201pc.AbstractC2180m;
import p201pc.C;
import p201pc.C2176i;
import p201pc.C2183p;
import p201pc.M;
import p201pc.O;
import p201pc.t;
import p201pc.u;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2537b;

    public /* synthetic */ d(Object obj, int i3) {
        this.f2536a = i3;
        this.f2537b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v54, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v11, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [Gc.n] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.Collection] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p051dc.a
    public final Object invoke() throws IllegalAccessException {
        ?? arrayList;
        int iHashCode;
        C2176i c2176iC;
        M m2;
        t tVar;
        u uVarK;
        List list;
        t tVar2;
        i iVar;
        KotlinRetention kotlinRetention;
        kotlin.reflect.jvm.internal.impl.resolve.constants.b bVarA;
        int i3 = this.f2536a;
        Object obj = this.f2537b;
        switch (i3) {
            case 0:
                AbstractC2037w abstractC2037wB = ((N) obj).b();
                h.f(abstractC2037wB, "getType(...)");
                return abstractC2037wB;
            case 1:
                Lc.h hVar = (Lc.h) obj;
                List listH = hVar.h();
                ArrayList arrayList2 = new ArrayList(3);
                AbstractC2169b abstractC2169b = hVar.f3254b;
                Collection collectionR = abstractC2169b.x().r();
                h.f(collectionR, "getSupertypes(...)");
                ArrayList arrayList3 = new ArrayList();
                Iterator it = collectionR.iterator();
                while (it.hasNext()) {
                    y.l0(p058e3.a.m(((AbstractC2037w) it.next()).M(), null, 3), arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (obj2 instanceof InterfaceC1962c) {
                        arrayList4.add(obj2);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : arrayList4) {
                    kotlin.reflect.jvm.internal.impl.name.h name = ((InterfaceC1962c) obj3).getName();
                    Object arrayList5 = linkedHashMap.get(name);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(name, arrayList5);
                    }
                    ((List) arrayList5).add(obj3);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    h.f(key, "component1(...)");
                    kotlin.reflect.jvm.internal.impl.name.h hVar2 = (kotlin.reflect.jvm.internal.impl.name.h) key;
                    List list2 = (List) entry.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj4 : list2) {
                        Boolean boolValueOf = Boolean.valueOf(((InterfaceC1962c) obj4) instanceof InterfaceC1977s);
                        Object arrayList6 = linkedHashMap2.get(boolValueOf);
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                            linkedHashMap2.put(boolValueOf, arrayList6);
                        }
                        ((List) arrayList6).add(obj4);
                    }
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                        List list3 = (List) entry2.getValue();
                        ?? r8 = n.c;
                        if (zBooleanValue) {
                            arrayList = new ArrayList();
                            for (Object obj5 : listH) {
                                if (h.b(((AbstractC2180m) ((InterfaceC1977s) obj5)).getName(), hVar2)) {
                                    arrayList.add(obj5);
                                }
                            }
                        } else {
                            arrayList = EmptyList.INSTANCE;
                        }
                        r8.h(hVar2, list3, arrayList, abstractC2169b, new g(arrayList2, hVar));
                    }
                }
                return s.P0(k.e(arrayList2), listH);
            case 2:
                Lc.n nVar = (Lc.n) ((p051dc.a) obj).invoke();
                return nVar instanceof j ? ((j) nVar).h() : nVar;
            case 3:
                P pF = ((S) obj).f();
                pF.getClass();
                return new S(pF);
            case 4:
                Lc.s sVar = (Lc.s) obj;
                return sVar.h(p058e3.a.m(sVar.f3270b, null, 3));
            case 5:
                int iHashCode2 = 0;
                for (Map.Entry entry3 : ((Map) obj).entrySet()) {
                    String str = (String) entry3.getKey();
                    Object value = entry3.getValue();
                    if (value instanceof boolean[]) {
                        iHashCode = Arrays.hashCode((boolean[]) value);
                    } else if (value instanceof char[]) {
                        iHashCode = Arrays.hashCode((char[]) value);
                    } else if (value instanceof byte[]) {
                        iHashCode = Arrays.hashCode((byte[]) value);
                    } else if (value instanceof short[]) {
                        iHashCode = Arrays.hashCode((short[]) value);
                    } else if (value instanceof int[]) {
                        iHashCode = Arrays.hashCode((int[]) value);
                    } else if (value instanceof float[]) {
                        iHashCode = Arrays.hashCode((float[]) value);
                    } else if (value instanceof long[]) {
                        iHashCode = Arrays.hashCode((long[]) value);
                    } else if (value instanceof double[]) {
                        iHashCode = Arrays.hashCode((double[]) value);
                    } else {
                        iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
                    }
                    iHashCode2 += iHashCode ^ (str.hashCode() * 127);
                }
                return Integer.valueOf(iHashCode2);
            case 6:
                return s0.a(((D) obj).a());
            case 7:
                return new G((H) obj);
            case 8:
                return new I((J) obj);
            case 9:
                return new K((L) obj);
            case 10:
                List upperBounds = ((q0) obj).f34939a.getUpperBounds();
                h.f(upperBounds, "getUpperBounds(...)");
                ArrayList arrayList7 = new ArrayList(kotlin.collections.u.h0(upperBounds));
                Iterator it2 = upperBounds.iterator();
                while (it2.hasNext()) {
                    arrayList7.add(new o0((AbstractC2037w) it2.next(), null));
                }
                return arrayList7;
            case 11:
                kotlin.reflect.jvm.internal.impl.builtins.jvm.k kVar = (kotlin.reflect.jvm.internal.impl.builtins.jvm.k) obj;
                kotlin.reflect.jvm.internal.impl.builtins.jvm.h hVar3 = kVar.f34025f;
                if (hVar3 == null) {
                    throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                }
                kotlin.reflect.jvm.internal.impl.builtins.jvm.i iVar2 = (kotlin.reflect.jvm.internal.impl.builtins.jvm.i) hVar3.invoke();
                kVar.f34025f = null;
                return iVar2;
            case 12:
                return (Lc.n) ((kotlin.reflect.jvm.internal.impl.descriptors.K) obj).f34061b.invoke(f.f34853a);
            case 13:
                kotlin.reflect.jvm.internal.impl.load.java.t tVar3 = (kotlin.reflect.jvm.internal.impl.load.java.t) obj;
                ListBuilder listBuilderP = kotlin.reflect.full.a.p();
                listBuilderP.add(tVar3.f34293a.getDescription());
                ReportLevel reportLevel = tVar3.f34294b;
                if (reportLevel != null) {
                    listBuilderP.add("under-migration:" + reportLevel.getDescription());
                }
                for (Map.Entry entry4 : tVar3.c.entrySet()) {
                    listBuilderP.add("@" + entry4.getKey() + ':' + ((ReportLevel) entry4.getValue()).getDescription());
                }
                return (String[]) listBuilderP.build().toArray(new String[0]);
            case 14:
                C1991d c1991d = (C1991d) obj;
                r rVar = c1991d.c;
                Collection collectionValues = ((Map) ve.a.G(rVar.k, r.f34257o[0])).values();
                ArrayList arrayList8 = new ArrayList();
                Iterator it3 = collectionValues.iterator();
                while (it3.hasNext()) {
                    q qVarA = ((p266vc.a) c1991d.f34204b.f5075b).f37970d.a(rVar, (p224rc.b) it3.next());
                    if (qVarA != null) {
                        arrayList8.add(qVarA);
                    }
                }
                return (Lc.n[]) p095h3.d.I(arrayList8).toArray(new Lc.n[0]);
            case 15:
                l lVar = ((kotlin.reflect.jvm.internal.impl.renderer.i) obj).f34575a;
                l lVar2 = new l();
                C0896t c0896tK = h.k(l.class.getDeclaredFields());
                while (c0896tK.hasNext()) {
                    Field field = (Field) c0896tK.next();
                    if ((field.getModifiers() & 8) == 0) {
                        field.setAccessible(true);
                        Object obj6 = field.get(lVar);
                        p089gc.a aVar = obj6 instanceof p089gc.a ? (p089gc.a) obj6 : null;
                        if (aVar != null) {
                            String name2 = field.getName();
                            h.f(name2, "getName(...)");
                            x.v0(name2, az.f24049ae, false);
                            InterfaceC1944d interfaceC1944dB = kotlin.jvm.internal.k.f33897a.b(l.class);
                            String name3 = field.getName();
                            StringBuilder sb2 = new StringBuilder(TmpConstant.PROPERTY_IDENTIFIER_GET);
                            String name4 = field.getName();
                            h.f(name4, "getName(...)");
                            if (name4.length() > 0) {
                                char upperCase = Character.toUpperCase(name4.charAt(0));
                                String strSubstring = name4.substring(1);
                                h.f(strSubstring, "substring(...)");
                                name4 = upperCase + strSubstring;
                            }
                            sb2.append(name4);
                            field.set(lVar2, new N7.a(aVar.getValue(lVar, new PropertyReference1Impl(interfaceC1944dB, name3, sb2.toString())), lVar2));
                        }
                    }
                }
                kotlin.reflect.jvm.internal.impl.renderer.i iVar3 = kotlin.reflect.jvm.internal.impl.renderer.i.c;
                lVar2.k(kotlin.collections.J.V(lVar2.g(), kotlin.collections.t.b0(p152lc.n.f35740p, p152lc.n.f35741q)));
                lVar2.f34601a = true;
                return new kotlin.reflect.jvm.internal.impl.renderer.i(lVar2);
            case 16:
                Set setKeySet = ((LinkedHashMap) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) obj).j.f803e).keySet();
                ArrayList arrayList9 = new ArrayList();
                for (Object obj7 : setKeySet) {
                    kotlin.reflect.jvm.internal.impl.name.b bVar = (kotlin.reflect.jvm.internal.impl.name.b) obj7;
                    if (bVar.f34442b.e().d() && !kotlin.reflect.jvm.internal.impl.serialization.deserialization.j.c.contains(bVar)) {
                        arrayList9.add(obj7);
                    }
                }
                ArrayList arrayList10 = new ArrayList(kotlin.collections.u.h0(arrayList9));
                Iterator it4 = arrayList9.iterator();
                while (it4.hasNext()) {
                    arrayList10.add(((kotlin.reflect.jvm.internal.impl.name.b) it4.next()).f());
                }
                return arrayList10;
            case 17:
                return new C2021f(((AbstractC2022g) obj).c());
            case 18:
                return AbstractC2018c.w((Q) ((F) obj).f34824b);
            case 19:
                return Oc.i.c(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, ((z) obj).toString());
            case 20:
                p051dc.a aVar2 = ((kotlin.reflect.jvm.internal.impl.types.checker.k) obj).f34863b;
                if (aVar2 != null) {
                    return (List) aVar2.invoke();
                }
                return null;
            case 21:
                p177nc.i iVar4 = (p177nc.i) obj;
                return iVar4.f36177a.i(iVar4.f36178b).l();
            case 22:
                AbstractC2173f abstractC2173f = (AbstractC2173f) obj;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t tVar4 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t) abstractC2173f;
                InterfaceC1964e interfaceC1964eG1 = tVar4.G1();
                if (interfaceC1964eG1 == null) {
                    return EmptyList.INSTANCE;
                }
                Collection<C2176i> collectionZ = interfaceC1964eG1.z();
                h.f(collectionZ, "getConstructors(...)");
                ArrayList arrayList11 = new ArrayList();
                for (C2176i c2176i : collectionZ) {
                    C c = M.f37212H;
                    kotlin.reflect.jvm.internal.impl.storage.n storageManager = abstractC2173f.f37230f;
                    h.d(c2176i);
                    c.getClass();
                    h.g(storageManager, "storageManager");
                    S sD = tVar4.G1() == null ? null : S.d(tVar4.H1());
                    if (sD == null || (c2176iC = c2176i.c(sD)) == null) {
                        tVar = m2;
                        tVar2 = null;
                    } else {
                        p177nc.g annotations = c2176i.getAnnotations();
                        C2176i c2176i2 = c2176i;
                        CallableMemberDescriptor$Kind kind = c2176i2.getKind();
                        h.f(kind, "getKind(...)");
                        kotlin.reflect.jvm.internal.impl.descriptors.M mB = abstractC2173f.b();
                        h.f(mB, "getSource(...)");
                        m2 = new M(storageManager, abstractC2173f, c2176iC, null, annotations, kind, mB);
                        List listN = c2176i2.N();
                        if (listN == null) {
                            t.T0(28);
                            throw null;
                        }
                        S s10 = sD;
                        ArrayList arrayListK1 = t.K1(m2, listN, s10, false, false, null);
                        if (arrayListK1 == null) {
                            tVar = m2;
                            tVar2 = null;
                        } else {
                            A aE = AbstractC2018c.E(AbstractC2018c.l(c2176iC.f37283h.w()), tVar4.l());
                            u uVar = c2176i2.k;
                            p177nc.e eVar = p177nc.f.f36174a;
                            if (uVar != null) {
                                tVar = m2;
                                uVarK = p.k(tVar, s10.g(uVar.getType(), Variance.INVARIANT), eVar);
                            } else {
                                tVar = m2;
                                uVarK = null;
                            }
                            InterfaceC1964e interfaceC1964eG2 = tVar4.G1();
                            if (interfaceC1964eG2 != null) {
                                List listD0 = c2176i2.D0();
                                h.f(listD0, "getContextReceiverParameters(...)");
                                ArrayList arrayList12 = new ArrayList(kotlin.collections.u.h0(listD0));
                                int i10 = 0;
                                for (Object obj8 : listD0) {
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        kotlin.collections.t.g0();
                                        throw null;
                                    }
                                    u uVar2 = (u) obj8;
                                    AbstractC2037w abstractC2037wG = s10.g(uVar2.getType(), Variance.INVARIANT);
                                    Mc.d dVarG1 = uVar2.G1();
                                    h.e(dVarG1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                                    Mc.a aVar3 = new Mc.a(interfaceC1964eG2, abstractC2037wG, ((Mc.a) dVarG1).E1());
                                    Regex regex = kotlin.reflect.jvm.internal.impl.name.i.f34454a;
                                    arrayList12.add(new u(interfaceC1964eG2, aVar3, eVar, kotlin.reflect.jvm.internal.impl.name.h.e(kotlin.reflect.jvm.internal.impl.name.i.f34455b + '_' + i10)));
                                    i10 = i11;
                                }
                                list = arrayList12;
                            } else {
                                list = EmptyList.INSTANCE;
                            }
                            tVar.L1(uVarK, null, list, abstractC2173f.n(), arrayListK1, aE, Modality.FINAL, abstractC2173f.f37231g);
                            tVar2 = tVar;
                        }
                    }
                    if (tVar2 != null) {
                        arrayList11.add(tVar2);
                    }
                }
                return arrayList11;
            case 23:
                StringBuilder sb3 = new StringBuilder("Scope for type parameter ");
                C1905b c1905b = (C1905b) obj;
                sb3.append(((kotlin.reflect.jvm.internal.impl.name.h) c1905b.f33591b).b());
                return p078fc.b.t(((AbstractC2175h) c1905b.c).getUpperBounds(), sb3.toString());
            case 24:
                C2183p c2183p = (C2183p) obj;
                HashSet hashSet = new HashSet();
                for (kotlin.reflect.jvm.internal.impl.name.h hVar4 : (Set) c2183p.f37254e.f37257i.invoke()) {
                    NoLookupLocation noLookupLocation = NoLookupLocation.FOR_NON_TRACKED_SCOPE;
                    hashSet.addAll(c2183p.e(hVar4, noLookupLocation));
                    hashSet.addAll(c2183p.c(hVar4, noLookupLocation));
                }
                return hashSet;
            case 25:
                return (List) obj;
            case 26:
                return (List) ((O) obj).f37218m.getValue();
            case 27:
                Object obj9 = uc.e.f37849a;
                yc.a aVar4 = ((uc.i) obj).f37844d;
                o oVar = aVar4 instanceof o ? (o) aVar4 : null;
                if (oVar == null || (kotlinRetention = (KotlinRetention) uc.e.f37850b.get(kotlin.reflect.jvm.internal.impl.name.h.e(oVar.f34115b.name()).b())) == null) {
                    iVar = null;
                } else {
                    kotlin.reflect.jvm.internal.impl.name.c topLevelFqName = p152lc.n.f35746v;
                    h.g(topLevelFqName, "topLevelFqName");
                    kotlin.reflect.jvm.internal.impl.name.c cVarE = topLevelFqName.e();
                    kotlin.reflect.jvm.internal.impl.name.h hVarF = topLevelFqName.f();
                    h.f(hVarF, "shortName(...)");
                    iVar = new i(new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), kotlin.reflect.jvm.internal.impl.name.h.e(kotlinRetention.name()));
                }
                Map mapN = iVar != null ? E.N(new Pair(uc.c.c, iVar)) : null;
                return mapN == null ? E.J() : mapN;
            default:
                yc.a aVar5 = ((uc.j) obj).f37844d;
                if (aVar5 instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.h) {
                    Object obj10 = uc.e.f37849a;
                    bVarA = uc.e.a(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.h) aVar5).a());
                } else if (aVar5 instanceof o) {
                    Object obj11 = uc.e.f37849a;
                    bVarA = uc.e.a(kotlin.reflect.full.a.H(aVar5));
                } else {
                    bVarA = null;
                }
                Map mapN2 = bVarA != null ? E.N(new Pair(uc.c.f37846b, bVarA)) : null;
                return mapN2 == null ? E.J() : mapN2;
        }
    }
}
