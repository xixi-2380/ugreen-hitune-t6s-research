package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import com.google.android.exoplayer2.P;
import com.jieli.lib.gif.GifError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo$Result;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.y;
import p129jc.C1905b;
import p201pc.AbstractC2180m;
import p201pc.AbstractC2181n;
import p201pc.C2176i;
import p201pc.C2178k;
import p201pc.Q;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements p187oc.b, p187oc.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ y[] f34032h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f34033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34034b;
    public final A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34038g;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34032h = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(p.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), lVar.h(new PropertyReference1Impl(lVar.b(p.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), lVar.h(new PropertyReference1Impl(lVar.b(p.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};
    }

    public p(z zVar, kotlin.reflect.jvm.internal.impl.storage.k kVar, Hc.d dVar) {
        this.f34033a = zVar;
        this.f34034b = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, dVar);
        C2178k c2178k = new C2178k(new n(zVar, new kotlin.reflect.jvm.internal.impl.name.c("java.io"), 0), kotlin.reflect.jvm.internal.impl.name.h.e("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, kotlin.reflect.full.a.H(new kotlin.reflect.jvm.internal.impl.types.y(kVar, new l(this, 1))), kVar);
        c2178k.p(Lc.m.f3262b, EmptySet.INSTANCE, null);
        this.c = c2178k.l();
        this.f34035d = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, new C1905b(5, this, kVar));
        this.f34036e = new kotlin.reflect.jvm.internal.impl.storage.e(kVar, new ConcurrentHashMap(3, 1.0f, 2), new kotlin.reflect.jvm.internal.impl.storage.f(), 0);
        this.f34037f = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, new l(this, 0));
        this.f34038g = kVar.c(new Gc.o(this, 2));
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0343  */
    /* JADX WARN: Code duplicated, block: B:107:0x0348  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0315 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0356 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0193  */
    /* JADX WARN: Code duplicated, block: B:67:0x0202  */
    /* JADX WARN: Code duplicated, block: B:68:0x0204  */
    /* JADX WARN: Code duplicated, block: B:70:0x021e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0238  */
    /* JADX WARN: Code duplicated, block: B:79:0x02a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x02ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:92:0x02de  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:99:0x0331  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0193, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p187oc.b
    public final Collection a(kotlin.reflect.jvm.internal.impl.name.h name, InterfaceC1964e classDescriptor) throws Throwable {
        Set setS;
        L l3;
        Iterable<L> iterable;
        InterfaceC1969j interfaceC1969jG;
        boolean zBooleanValue;
        boolean z10;
        ArrayList arrayList;
        kotlin.reflect.jvm.internal.impl.descriptors.r rVarM0;
        int i3;
        boolean z11;
        L l10;
        AbstractC2180m abstractC2180m;
        kotlin.reflect.jvm.internal.impl.name.h name2;
        boolean zB;
        kotlin.reflect.jvm.internal.impl.storage.e eVar;
        p177nc.g gVar;
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
        boolean zEquals = name.equals(a.f33995e);
        y[] yVarArr = f34032h;
        if (zEquals && (classDescriptor instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) && (p152lc.i.b(classDescriptor, p152lc.n.f35733g) || p152lc.i.q(classDescriptor) != null)) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) classDescriptor;
            List<ProtoBuf$Function> functionList = jVar.f34684e.getFunctionList();
            kotlin.jvm.internal.h.f(functionList, "getFunctionList(...)");
            if (!functionList.isEmpty()) {
                Iterator<T> it = functionList.iterator();
                while (it.hasNext()) {
                    if (p095h3.d.y((Dc.f) jVar.f34689l.f28655b, ((ProtoBuf$Function) it.next()).getName()).equals(a.f33995e)) {
                        return EmptyList.INSTANCE;
                    }
                }
            }
            kotlin.reflect.jvm.internal.impl.descriptors.r rVarM1 = ((L) kotlin.collections.s.S0(((A) ve.a.G(this.f34035d, yVarArr[1])).M().e(name, NoLookupLocation.FROM_BUILTINS))).M0();
            rVarM1.D(jVar);
            rVarM1.q(AbstractC1973n.f34075e);
            rVarM1.y(jVar.l());
            rVarM1.E(jVar.S0());
            InterfaceC1977s interfaceC1977sBuild = rVarM1.build();
            kotlin.jvm.internal.h.d(interfaceC1977sBuild);
            return kotlin.reflect.full.a.H((L) interfaceC1977sBuild);
        }
        g().getClass();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j jVarF = f(classDescriptor);
        if (jVarF != null) {
            kotlin.reflect.jvm.internal.impl.name.c cVarG = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(jVarF);
            b builtIns = b.f33996f;
            kotlin.jvm.internal.h.g(builtIns, "builtIns");
            InterfaceC1964e interfaceC1964eC = e.c(cVarG, builtIns);
            if (interfaceC1964eC == null) {
                setS = EmptySet.INSTANCE;
            } else {
                String str = d.f33999a;
                kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) d.k.get(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(interfaceC1964eC));
                setS = cVar == null ? ve.a.S(interfaceC1964eC) : t.b0(interfaceC1964eC, builtIns.i(cVar));
            }
            Iterable iterable2 = setS;
            InterfaceC1964e interfaceC1964e = (InterfaceC1964e) kotlin.collections.s.L0(iterable2);
            if (interfaceC1964e == null) {
                iterable = EmptyList.INSTANCE;
            } else {
                int i10 = Vc.h.c;
                ArrayList arrayList2 = new ArrayList(u.h0(iterable2));
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g((InterfaceC1964e) it2.next()));
                }
                Vc.h hVar = new Vc.h(0);
                hVar.addAll(arrayList2);
                String str2 = d.f33999a;
                boolean zContainsKey = d.j.containsKey(Gc.e.g(classDescriptor));
                kotlin.reflect.jvm.internal.impl.name.c cVarG2 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(jVarF);
                C1905b c1905b = new C1905b(6, jVarF, interfaceC1964e);
                kotlin.reflect.jvm.internal.impl.storage.e eVar2 = this.f34036e;
                eVar2.getClass();
                Object objInvoke = eVar2.invoke(new kotlin.reflect.jvm.internal.impl.storage.g(c1905b, cVarG2));
                if (objInvoke == null) {
                    kotlin.reflect.jvm.internal.impl.storage.e.a(3);
                    throw null;
                }
                Lc.n nVarB0 = ((InterfaceC1964e) objInvoke).b0();
                kotlin.jvm.internal.h.f(nVarB0, "getUnsubstitutedMemberScope(...)");
                Collection collectionE = nVarB0.e(name, NoLookupLocation.FROM_BUILTINS);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : collectionE) {
                    L l11 = (L) obj;
                    p201pc.t tVar = (p201pc.t) l11;
                    if (tVar.getKind() == CallableMemberDescriptor$Kind.DECLARATION && tVar.getVisibility().f34070a.f34069b && !p152lc.i.B(l11)) {
                        Collection collectionH = tVar.h();
                        kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
                        Collection collection = collectionH;
                        if ((collection instanceof Collection) && collection.isEmpty()) {
                            interfaceC1969jG = ((AbstractC2181n) l11).g();
                            kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            if (s.f34047e.contains(com.facebook.imagepipeline.nativecode.b.e0((InterfaceC1964e) interfaceC1969jG, com.th3rdwave.safeareacontext.g.l(l11, 3))) ^ zContainsKey) {
                                zBooleanValue = true;
                            } else {
                                Boolean boolI = Vc.k.i(kotlin.reflect.full.a.H(l11), e.f34010a, new f(this));
                                kotlin.jvm.internal.h.f(boolI, "ifAny(...)");
                                zBooleanValue = boolI.booleanValue();
                            }
                            if (zBooleanValue) {
                            }
                        } else {
                            Iterator it3 = collection.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    InterfaceC1969j interfaceC1969jG2 = ((InterfaceC1977s) it3.next()).g();
                                    kotlin.jvm.internal.h.f(interfaceC1969jG2, "getContainingDeclaration(...)");
                                    if (hVar.contains(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(interfaceC1969jG2))) {
                                    }
                                } else {
                                    interfaceC1969jG = ((AbstractC2181n) l11).g();
                                    kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                    if (s.f34047e.contains(com.facebook.imagepipeline.nativecode.b.e0((InterfaceC1964e) interfaceC1969jG, com.th3rdwave.safeareacontext.g.l(l11, 3))) ^ zContainsKey) {
                                        zBooleanValue = true;
                                    } else {
                                        Boolean boolI2 = Vc.k.i(kotlin.reflect.full.a.H(l11), e.f34010a, new f(this));
                                        kotlin.jvm.internal.h.f(boolI2, "ifAny(...)");
                                        zBooleanValue = boolI2.booleanValue();
                                    }
                                    z10 = zBooleanValue ? false : true;
                                }
                            }
                        }
                    }
                    if (z10) {
                        arrayList3.add(obj);
                    }
                }
                l3 = null;
                iterable = arrayList3;
            }
            arrayList = new ArrayList();
            for (L l12 : iterable) {
                AbstractC2181n abstractC2181n = (AbstractC2181n) l12;
                InterfaceC1969j interfaceC1969jG3 = abstractC2181n.g();
                kotlin.jvm.internal.h.e(interfaceC1969jG3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                InterfaceC1977s interfaceC1977sC = ((p201pc.t) l12).c(new S(p078fc.b.u((InterfaceC1964e) interfaceC1969jG3, classDescriptor)));
                kotlin.jvm.internal.h.e(interfaceC1977sC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
                rVarM0 = ((L) interfaceC1977sC).M0();
                rVarM0.D(classDescriptor);
                rVarM0.E(classDescriptor.S0());
                rVarM0.v();
                InterfaceC1969j interfaceC1969jG4 = abstractC2181n.g();
                kotlin.jvm.internal.h.e(interfaceC1969jG4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Object objG = Vc.k.g(kotlin.reflect.full.a.H((InterfaceC1964e) interfaceC1969jG4), new P(this, 21), new o(com.th3rdwave.safeareacontext.g.l(l12, 3), new Ref$ObjectRef()));
                kotlin.jvm.internal.h.f(objG, "dfs(...)");
                i3 = m.f34029a[((JvmBuiltInsCustomizer$JDKMemberStatus) objG).ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        abstractC2180m = (AbstractC2180m) l12;
                        name2 = abstractC2180m.getName();
                        zB = kotlin.jvm.internal.h.b(name2, q.f34039a);
                        eVar = this.f34038g;
                        if (zB) {
                            gVar = (p177nc.g) eVar.invoke(new Pair(abstractC2180m.getName().b(), "first"));
                        } else {
                            if (kotlin.jvm.internal.h.b(name2, q.f34040b)) {
                                throw new IllegalStateException(("Unexpected name: " + abstractC2180m.getName()).toString());
                            }
                            gVar = (p177nc.g) eVar.invoke(new Pair(abstractC2180m.getName().b(), "last"));
                        }
                        rVarM0.i(gVar);
                    } else if (i3 != 3) {
                        rVarM0.i((p177nc.g) ve.a.G(this.f34037f, yVarArr[2]));
                    } else if (i3 != 4) {
                        l10 = l3;
                    } else if (i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC1977s interfaceC1977sBuild2 = rVarM0.build();
                    kotlin.jvm.internal.h.d(interfaceC1977sBuild2);
                    l10 = (L) interfaceC1977sBuild2;
                } else {
                    if (classDescriptor.o() == Modality.FINAL || classDescriptor.getKind() == ClassKind.ENUM_CLASS) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        l10 = l3;
                    } else {
                        rVarM0.m();
                        InterfaceC1977s interfaceC1977sBuild3 = rVarM0.build();
                        kotlin.jvm.internal.h.d(interfaceC1977sBuild3);
                        l10 = (L) interfaceC1977sBuild3;
                    }
                }
                if (l10 != null) {
                    arrayList.add(l10);
                }
            }
            return arrayList;
        }
        iterable = EmptyList.INSTANCE;
        l3 = null;
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            AbstractC2181n abstractC2181n2 = (AbstractC2181n) l12;
            InterfaceC1969j interfaceC1969jG5 = abstractC2181n2.g();
            kotlin.jvm.internal.h.e(interfaceC1969jG5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC1977s interfaceC1977sC2 = ((p201pc.t) l12).c(new S(p078fc.b.u((InterfaceC1964e) interfaceC1969jG5, classDescriptor)));
            kotlin.jvm.internal.h.e(interfaceC1977sC2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            rVarM0 = ((L) interfaceC1977sC2).M0();
            rVarM0.D(classDescriptor);
            rVarM0.E(classDescriptor.S0());
            rVarM0.v();
            InterfaceC1969j interfaceC1969jG6 = abstractC2181n2.g();
            kotlin.jvm.internal.h.e(interfaceC1969jG6, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Object objG2 = Vc.k.g(kotlin.reflect.full.a.H((InterfaceC1964e) interfaceC1969jG6), new P(this, 21), new o(com.th3rdwave.safeareacontext.g.l(l12, 3), new Ref$ObjectRef()));
            kotlin.jvm.internal.h.f(objG2, "dfs(...)");
            i3 = m.f34029a[((JvmBuiltInsCustomizer$JDKMemberStatus) objG2).ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    abstractC2180m = (AbstractC2180m) l12;
                    name2 = abstractC2180m.getName();
                    zB = kotlin.jvm.internal.h.b(name2, q.f34039a);
                    eVar = this.f34038g;
                    if (zB) {
                        gVar = (p177nc.g) eVar.invoke(new Pair(abstractC2180m.getName().b(), "first"));
                    } else {
                        if (kotlin.jvm.internal.h.b(name2, q.f34040b)) {
                            throw new IllegalStateException(("Unexpected name: " + abstractC2180m.getName()).toString());
                        }
                        gVar = (p177nc.g) eVar.invoke(new Pair(abstractC2180m.getName().b(), "last"));
                    }
                    rVarM0.i(gVar);
                } else if (i3 != 3) {
                    rVarM0.i((p177nc.g) ve.a.G(this.f34037f, yVarArr[2]));
                } else if (i3 != 4) {
                    l10 = l3;
                } else if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC1977s interfaceC1977sBuild4 = rVarM0.build();
                kotlin.jvm.internal.h.d(interfaceC1977sBuild4);
                l10 = (L) interfaceC1977sBuild4;
            } else {
                if (classDescriptor.o() == Modality.FINAL) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z11) {
                    l10 = l3;
                } else {
                    rVarM0.m();
                    InterfaceC1977s interfaceC1977sBuild5 = rVarM0.build();
                    kotlin.jvm.internal.h.d(interfaceC1977sBuild5);
                    l10 = (L) interfaceC1977sBuild5;
                }
            }
            if (l10 != null) {
                arrayList.add(l10);
            }
        }
        return arrayList;
    }

    @Override // p187oc.d
    public final boolean b(InterfaceC1964e classDescriptor, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.s sVar) {
        kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j jVarF = f(classDescriptor);
        if (jVarF == null || !sVar.getAnnotations().m(p187oc.e.f36404a)) {
            return true;
        }
        g().getClass();
        String strL = com.th3rdwave.safeareacontext.g.l(sVar, 3);
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o oVarP = jVarF.p();
        kotlin.reflect.jvm.internal.impl.name.h name = sVar.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        Collection collectionE = oVarP.e(name, NoLookupLocation.FROM_BUILTINS);
        if ((collectionE instanceof Collection) && collectionE.isEmpty()) {
            return false;
        }
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            if (com.th3rdwave.safeareacontext.g.l((L) it.next(), 3).equals(strL)) {
                return true;
            }
        }
        return false;
    }

    @Override // p187oc.b
    public final Collection c(InterfaceC1964e interfaceC1964e) {
        if (interfaceC1964e.getKind() != ClassKind.CLASS) {
            return EmptyList.INSTANCE;
        }
        g().getClass();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j jVarF = f(interfaceC1964e);
        if (jVarF == null) {
            return EmptyList.INSTANCE;
        }
        InterfaceC1964e interfaceC1964eC = e.c(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(jVarF), b.f33996f);
        if (interfaceC1964eC == null) {
            return EmptyList.INSTANCE;
        }
        S s10 = new S(p078fc.b.u(interfaceC1964eC, jVarF));
        List list = (List) jVarF.f34228q.f34249q.invoke();
        ArrayList<C2176i> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C2176i c2176i = (C2176i) next;
            C2176i c2176i2 = c2176i;
            if (c2176i2.getVisibility().f34070a.f34069b) {
                Collection collectionZ = interfaceC1964eC.z();
                kotlin.jvm.internal.h.f(collectionZ, "getConstructors(...)");
                Collection collection = collectionZ;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            C2176i c2176i3 = (C2176i) it2.next();
                            kotlin.jvm.internal.h.d(c2176i3);
                            if (Gc.n.j(c2176i3, c2176i.c(s10)) == OverridingUtil$OverrideCompatibilityInfo$Result.OVERRIDABLE) {
                            }
                        }
                    }
                }
                if (c2176i2.N().size() == 1) {
                    List listN = c2176i2.N();
                    kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                    InterfaceC1966g interfaceC1966gA = ((Q) ((U) kotlin.collections.s.T0(listN))).getType().s().a();
                    if (kotlin.jvm.internal.h.b(interfaceC1966gA != null ? kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(interfaceC1966gA) : null, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(interfaceC1964e))) {
                    }
                }
                if (!p152lc.i.B(c2176i) && !s.f34048f.contains(com.facebook.imagepipeline.nativecode.b.e0(jVarF, com.th3rdwave.safeareacontext.g.l(c2176i, 3)))) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        for (C2176i c2176i4 : arrayList) {
            C2176i c2176i5 = c2176i4;
            c2176i5.getClass();
            p201pc.s sVarM1 = c2176i5.M1(S.f34842b);
            sVarM1.f37259b = interfaceC1964e;
            sVarM1.y(interfaceC1964e.l());
            sVarM1.f37269o = true;
            kotlin.reflect.jvm.internal.impl.types.P pF = s10.f();
            if (pF == null) {
                p201pc.s.a(37);
                throw null;
            }
            sVarM1.f37258a = pF;
            if (!s.f34049g.contains(com.facebook.imagepipeline.nativecode.b.e0(jVarF, com.th3rdwave.safeareacontext.g.l(c2176i4, 3)))) {
                sVarM1.i((p177nc.g) ve.a.G(this.f34037f, f34032h[2]));
            }
            p201pc.t tVarJ1 = sVarM1.x.J1(sVarM1);
            kotlin.jvm.internal.h.e(tVarJ1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((C2176i) tVarJ1);
        }
        return arrayList2;
    }

    @Override // p187oc.b
    public final Collection d(InterfaceC1964e interfaceC1964e) {
        kotlin.reflect.jvm.internal.impl.name.e eVarH = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(interfaceC1964e);
        LinkedHashSet linkedHashSet = s.f34044a;
        kotlin.reflect.jvm.internal.impl.name.e eVar = p152lc.n.f35733g;
        boolean zEquals = eVarH.equals(eVar);
        boolean zIsAssignableFrom = false;
        A a2 = this.c;
        if (!zEquals) {
            HashMap map = p152lc.n.f35730d0;
            if (map.get(eVarH) == null) {
                if (eVarH.equals(eVar) || map.get(eVarH) != null) {
                    zIsAssignableFrom = true;
                } else {
                    String str = d.f33999a;
                    kotlin.reflect.jvm.internal.impl.name.b bVarF = d.f(eVarH);
                    if (bVarF != null) {
                        try {
                            zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(bVarF.a().b()));
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                return zIsAssignableFrom ? kotlin.reflect.full.a.H(a2) : EmptyList.INSTANCE;
            }
        }
        return t.b0((A) ve.a.G(this.f34035d, f34032h[1]), a2);
    }

    @Override // p187oc.b
    public final Collection e(InterfaceC1964e classDescriptor) {
        Set setB;
        kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
        g().getClass();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j jVarF = f(classDescriptor);
        if (jVarF == null || (setB = jVarF.p().b()) == null) {
            setB = EmptySet.INSTANCE;
        }
        return setB;
    }

    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j f(InterfaceC1964e interfaceC1964e) {
        kotlin.reflect.jvm.internal.impl.name.c cVarA;
        if (interfaceC1964e == null) {
            p152lc.i.a(GifError.ERR_D_NOT_ENOUGH_MEM);
            throw null;
        }
        if (!p152lc.i.b(interfaceC1964e, p152lc.n.f35724a) && p152lc.i.H(interfaceC1964e)) {
            kotlin.reflect.jvm.internal.impl.name.e eVarH = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(interfaceC1964e);
            if (eVarH.d()) {
                String str = d.f33999a;
                kotlin.reflect.jvm.internal.impl.name.b bVarF = d.f(eVarH);
                if (bVarF != null && (cVarA = bVarF.a()) != null) {
                    InterfaceC1964e interfaceC1964eJ = AbstractC1976q.j(g().f34022a, cVarA, NoLookupLocation.FROM_BUILTINS);
                    if (interfaceC1964eJ instanceof kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j) {
                        return (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j) interfaceC1964eJ;
                    }
                }
            }
        }
        return null;
    }

    public final i g() {
        return (i) ve.a.G(this.f34034b, f34032h[0]);
    }
}
