package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import C4.C0171f;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.C1980v;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.W;
import p201pc.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class B extends Lc.o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34180m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U2.a f34181b;
    public final B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.c f34182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34187i;
    public final kotlin.reflect.jvm.internal.impl.storage.i j;
    public final kotlin.reflect.jvm.internal.impl.storage.i k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34188l;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34180m = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(B.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), lVar.h(new PropertyReference1Impl(lVar.b(B.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), lVar.h(new PropertyReference1Impl(lVar.b(B.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};
    }

    public B(U2.a c, o oVar) {
        kotlin.jvm.internal.h.g(c, "c");
        this.f34181b = c;
        this.c = oVar;
        kotlin.reflect.jvm.internal.impl.storage.n nVar = ((p266vc.a) c.f5075b).f37968a;
        x xVar = new x(this, 0);
        EmptyList emptyList = EmptyList.INSTANCE;
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        if (emptyList == null) {
            kotlin.reflect.jvm.internal.impl.storage.k.a(27);
            throw null;
        }
        this.f34182d = new kotlin.reflect.jvm.internal.impl.storage.c(kVar, xVar, emptyList);
        x xVar2 = new x(this, 1);
        kotlin.reflect.jvm.internal.impl.storage.k kVar2 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar2.getClass();
        this.f34183e = new kotlin.reflect.jvm.internal.impl.storage.i(kVar2, xVar2);
        this.f34184f = ((kotlin.reflect.jvm.internal.impl.storage.k) nVar).c(new z(this, 0));
        this.f34185g = ((kotlin.reflect.jvm.internal.impl.storage.k) nVar).d(new z(this, 1));
        this.f34186h = ((kotlin.reflect.jvm.internal.impl.storage.k) nVar).c(new z(this, 2));
        x xVar3 = new x(this, 2);
        kotlin.reflect.jvm.internal.impl.storage.k kVar3 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar3.getClass();
        this.f34187i = new kotlin.reflect.jvm.internal.impl.storage.i(kVar3, xVar3);
        x xVar4 = new x(this, 3);
        kotlin.reflect.jvm.internal.impl.storage.k kVar4 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar4.getClass();
        this.j = new kotlin.reflect.jvm.internal.impl.storage.i(kVar4, xVar4);
        x xVar5 = new x(this, 4);
        kotlin.reflect.jvm.internal.impl.storage.k kVar5 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar5.getClass();
        this.k = new kotlin.reflect.jvm.internal.impl.storage.i(kVar5, xVar5);
        this.f34188l = ((kotlin.reflect.jvm.internal.impl.storage.k) nVar).c(new z(this, 3));
    }

    public static AbstractC2037w l(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s method, U2.a aVar) {
        kotlin.jvm.internal.h.g(method, "method");
        Class<?> declaringClass = ((Method) method.b()).getDeclaringClass();
        kotlin.jvm.internal.h.f(declaringClass, "getDeclaringClass(...)");
        return ((p082g1.c) aVar.f5078f).l(method.f(), G2.a.R(TypeUsage.COMMON, declaringClass.isAnnotation(), null, 6));
    }

    public static C0171f u(U2.a aVar, p201pc.t tVar, List jValueParameters) {
        Pair pair;
        kotlin.reflect.jvm.internal.impl.name.h hVar;
        kotlin.reflect.jvm.internal.impl.name.h hVarE;
        p082g1.c cVar = (p082g1.c) aVar.f5078f;
        p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
        InterfaceC1982x interfaceC1982x = aVar2.f37979o;
        kotlin.jvm.internal.h.g(jValueParameters, "jValueParameters");
        kotlin.collections.r rVarK1 = kotlin.collections.s.k1(jValueParameters);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(rVarK1));
        Iterator it = rVarK1.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            kotlin.collections.B b10 = (kotlin.collections.B) it;
            if (!b10.f33829b.hasNext()) {
                return new C0171f(kotlin.collections.s.e1(arrayList), z11);
            }
            kotlin.collections.A a2 = (kotlin.collections.A) b10.next();
            int i3 = a2.f33826a;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y yVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y) a2.f33827b;
            p266vc.c cVarZ = com.facebook.imagepipeline.nativecode.b.Z(aVar, yVar);
            p273wc.a aVarR = G2.a.R(TypeUsage.COMMON, z10, null, 7);
            boolean z12 = yVar.f34126d;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w wVar = yVar.f34124a;
            if (z12) {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i iVar = wVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i) wVar : null;
                if (iVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + yVar);
                }
                W wK = cVar.k(iVar, aVarR, true);
                pair = new Pair(wK, interfaceC1982x.f().f(wK));
            } else {
                pair = new Pair(cVar.l(wVar, aVarR), null);
            }
            AbstractC2037w abstractC2037w = (AbstractC2037w) pair.component1();
            AbstractC2037w abstractC2037w2 = (AbstractC2037w) pair.component2();
            if (kotlin.jvm.internal.h.b(tVar.getName().b(), "equals") && jValueParameters.size() == 1 && interfaceC1982x.f().n().equals(abstractC2037w)) {
                hVarE = kotlin.reflect.jvm.internal.impl.name.h.e("other");
            } else {
                String str = yVar.c;
                kotlin.reflect.jvm.internal.impl.name.h hVarD = str != null ? kotlin.reflect.jvm.internal.impl.name.h.d(str) : null;
                if (hVarD == null) {
                    z11 = true;
                }
                if (hVarD == null) {
                    hVarE = kotlin.reflect.jvm.internal.impl.name.h.e("p" + i3);
                } else {
                    hVar = hVarD;
                }
                arrayList.add(new P(tVar, null, i3, cVarZ, hVar, abstractC2037w, false, false, false, abstractC2037w2, aVar2.j.c(yVar)));
                z10 = false;
            }
            hVar = hVarE;
            arrayList.add(new P(tVar, null, i3, cVarZ, hVar, abstractC2037w, false, false, false, abstractC2037w2, aVar2.j.c(yVar)));
            z10 = false;
        }
    }

    @Override // Lc.o, Lc.p
    public Collection a(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        return (Collection) this.f34182d.invoke();
    }

    @Override // Lc.o, Lc.n
    public final Set b() {
        return (Set) ve.a.G(this.f34187i, f34180m[0]);
    }

    @Override // Lc.o, Lc.n
    public Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return !g().contains(name) ? EmptyList.INSTANCE : (Collection) this.f34188l.invoke(name);
    }

    @Override // Lc.o, Lc.n
    public Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        return !b().contains(name) ? EmptyList.INSTANCE : (Collection) this.f34186h.invoke(name);
    }

    @Override // Lc.o, Lc.n
    public final Set f() {
        return (Set) ve.a.G(this.k, f34180m[2]);
    }

    @Override // Lc.o, Lc.n
    public final Set g() {
        return (Set) ve.a.G(this.j, f34180m[1]);
    }

    public abstract Set h(Lc.f fVar, Function1 function1);

    public abstract Set i(Lc.f fVar, Lc.k kVar);

    public void j(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
    }

    public abstract InterfaceC1990c k();

    public abstract void m(LinkedHashSet linkedHashSet, kotlin.reflect.jvm.internal.impl.name.h hVar);

    public abstract void n(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h hVar);

    public abstract Set o(Lc.f fVar);

    public abstract p201pc.u p();

    public abstract InterfaceC1969j q();

    public boolean r(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        return true;
    }

    public abstract A s(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar, ArrayList arrayList, AbstractC2037w abstractC2037w, List list);

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kotlin.Lazy] */
    public final kotlin.reflect.jvm.internal.impl.load.java.descriptors.e t(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s method) {
        Modality modality;
        kotlin.jvm.internal.h.g(method, "method");
        U2.a aVar = this.f34181b;
        kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVarV1 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.V1(q(), com.facebook.imagepipeline.nativecode.b.Z(aVar, method), method.c(), ((p266vc.a) aVar.f5075b).j.c(method), ((InterfaceC1990c) this.f34183e.invoke()).e(method.c()) != null && ((ArrayList) method.g()).isEmpty());
        kotlin.jvm.internal.h.g(aVar, "<this>");
        U2.a aVar2 = new U2.a((p266vc.a) aVar.f5075b, new Y6.a(aVar, eVarV1, method, 0), aVar.f5076d);
        ArrayList typeParameters = method.getTypeParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(typeParameters));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            Q qA = ((p266vc.e) aVar2.c).a((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x) it.next());
            kotlin.jvm.internal.h.d(qA);
            arrayList.add(qA);
        }
        C0171f c0171fU = u(aVar2, eVarV1, method.g());
        A aS = s(method, arrayList, l(method, aVar2), (List) c0171fU.c);
        List list = aS.f34179d;
        p201pc.u uVarP = p();
        EmptyList emptyList = EmptyList.INSTANCE;
        ArrayList arrayList2 = aS.c;
        List list2 = aS.f34178b;
        AbstractC2037w abstractC2037w = aS.f34177a;
        C1980v c1980v = Modality.Companion;
        boolean zIsAbstract = Modifier.isAbstract(((Method) method.b()).getModifiers());
        boolean zIsFinal = Modifier.isFinal(((Method) method.b()).getModifiers());
        c1980v.getClass();
        if (zIsAbstract) {
            modality = Modality.ABSTRACT;
        } else {
            modality = !zIsFinal ? Modality.OPEN : Modality.FINAL;
        }
        eVarV1.U1(null, uVarP, emptyList, arrayList2, list2, abstractC2037w, modality, Q3.l.g0(method.e()), kotlin.collections.E.J());
        eVarV1.W1(false, c0171fU.f600b);
        if (list.isEmpty()) {
            return eVarV1;
        }
        ((p266vc.a) aVar2.f5075b).f37971e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + q();
    }
}
