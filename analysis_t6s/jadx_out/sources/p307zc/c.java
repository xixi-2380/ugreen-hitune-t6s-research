package p307zc;

import A.n;
import Gc.k;
import Pc.b;
import androidx.appcompat.widget.C0311a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.full.a;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.d;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C1985a;
import kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import kotlin.reflect.jvm.internal.impl.load.java.l;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C1993f;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j;
import kotlin.reflect.jvm.internal.impl.load.java.r;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition;
import kotlin.reflect.jvm.internal.impl.load.java.w;
import kotlin.reflect.jvm.internal.impl.name.e;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.checker.o;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.text.x;
import p177nc.f;
import p177nc.g;
import p201pc.G;
import p201pc.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static C0311a c(A a2, k kVar, int i3, TypeComponentPosition typeComponentPosition, boolean z10, boolean z11) {
        InterfaceC1964e interfaceC1964eB;
        Boolean bool;
        K kS;
        Boolean bool2;
        n nVar;
        F fJ;
        h.g(typeComponentPosition, "<this>");
        TypeComponentPosition typeComponentPosition2 = TypeComponentPosition.INFLEXIBLE;
        ?? r5 = 0;
        boolean z12 = typeComponentPosition != typeComponentPosition2;
        boolean z13 = (z11 && z10) ? false : true;
        Object obj = null;
        if (!z12 && a2.p().isEmpty()) {
            return new C0311a(null, 1, false);
        }
        InterfaceC1966g interfaceC1966gA = a2.s().a();
        if (interfaceC1966gA == null) {
            return new C0311a(null, 1, false);
        }
        d dVar = (d) kVar.invoke(Integer.valueOf(i3));
        p177nc.h hVar = o.f39638a;
        if (typeComponentPosition == typeComponentPosition2 || !(interfaceC1966gA instanceof InterfaceC1964e)) {
            interfaceC1964eB = null;
        } else if (dVar.f39615b == MutabilityQualifier.READ_ONLY && typeComponentPosition == TypeComponentPosition.FLEXIBLE_LOWER) {
            InterfaceC1964e interfaceC1964e = (InterfaceC1964e) interfaceC1966gA;
            String str = d.f33999a;
            e eVarG = Gc.e.g(interfaceC1964e);
            HashMap map = d.j;
            if (map.containsKey(eVarG)) {
                kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) map.get(Gc.e.g(interfaceC1964e));
                if (cVar == null) {
                    throw new IllegalArgumentException("Given class " + interfaceC1964e + " is not a mutable collection");
                }
                interfaceC1964eB = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(interfaceC1964e).i(cVar);
                h.f(interfaceC1964eB, "getBuiltInClassByFqName(...)");
            } else if (dVar.f39615b == MutabilityQualifier.MUTABLE) {
                interfaceC1964eB = null;
            } else {
                interfaceC1964eB = null;
            }
        } else if (dVar.f39615b == MutabilityQualifier.MUTABLE || typeComponentPosition != TypeComponentPosition.FLEXIBLE_UPPER) {
            interfaceC1964eB = null;
        } else {
            InterfaceC1964e interfaceC1964e2 = (InterfaceC1964e) interfaceC1966gA;
            String str2 = d.f33999a;
            if (d.k.containsKey(Gc.e.g(interfaceC1964e2))) {
                interfaceC1964eB = kotlin.reflect.jvm.internal.impl.builtins.jvm.e.b(interfaceC1964e2);
            } else {
                interfaceC1964eB = null;
            }
        }
        if (typeComponentPosition == typeComponentPosition2) {
            bool = null;
        } else {
            NullabilityQualifier nullabilityQualifier = dVar.f39614a;
            int i10 = nullabilityQualifier == null ? -1 : n.f39637a[nullabilityQualifier.ordinal()];
            if (i10 == 1) {
                bool = Boolean.TRUE;
            } else if (i10 != 2) {
                bool = null;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (interfaceC1964eB == null || (kS = interfaceC1964eB.x()) == null) {
            kS = a2.s();
        }
        int i11 = i3 + 1;
        List listP = a2.p();
        List parameters = kS.getParameters();
        h.f(parameters, "getParameters(...)");
        Iterator it = listP.iterator();
        Iterator it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(u.h0(listP), u.h0(parameters)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            Q q3 = (Q) it2.next();
            N n6 = (N) next;
            if (z13) {
                bool2 = bool;
                if (!n6.c()) {
                    nVar = d(n6.b().w(), kVar, i11, z11);
                } else if (((d) kVar.invoke(Integer.valueOf(i11))).f39614a == NullabilityQualifier.FORCE_FLEXIBILITY) {
                    W w = n6.b().w();
                    nVar = new n(AbstractC2018c.e(AbstractC2018c.l(w).y(r5), AbstractC2018c.D(w).y(true)), 1, 22);
                } else {
                    nVar = new n((Object) null, 1, 22);
                }
            } else {
                bool2 = bool;
                nVar = new n(obj, (int) r5, 22);
            }
            i11 += nVar.f32b;
            AbstractC2037w abstractC2037w = (AbstractC2037w) nVar.c;
            if (abstractC2037w != null) {
                Variance varianceA = n6.a();
                h.f(varianceA, "getProjectionKind(...)");
                fJ = a.q(abstractC2037w, varianceA, q3);
            } else if (interfaceC1964eB == null || n6.c()) {
                fJ = interfaceC1964eB != null ? U.j(q3) : null;
            } else {
                AbstractC2037w abstractC2037wB = n6.b();
                h.f(abstractC2037wB, "getType(...)");
                Variance varianceA2 = n6.a();
                h.f(varianceA2, "getProjectionKind(...)");
                fJ = a.q(abstractC2037wB, varianceA2, q3);
            }
            arrayList.add(fJ);
            bool = bool2;
            r5 = 0;
            obj = null;
        }
        Boolean bool3 = bool;
        int i12 = i11 - i3;
        if (interfaceC1964eB == null && bool3 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((N) it3.next()) == null);
            }
            return new C0311a(null, i12, false);
        }
        g annotations = a2.getAnnotations();
        p177nc.h hVar2 = o.f39639b;
        if (interfaceC1964eB == null) {
            hVar2 = null;
        }
        ArrayList arrayListT0 = p.t0(new g[]{annotations, hVar2, bool3 != null ? o.f39638a : null});
        int size = arrayListT0.size();
        if (size == 0) {
            throw new IllegalStateException("At least one Annotations object expected");
        }
        H hB = AbstractC2018c.B(size != 1 ? new p177nc.h(s.e1(arrayListT0), 1) : (g) s.T0(arrayListT0));
        List listP2 = a2.p();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listP2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(u.h0(arrayList), u.h0(listP2)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            N n8 = (N) it5.next();
            N n10 = (N) next2;
            if (n10 != null) {
                n8 = n10;
            }
            arrayList2.add(n8);
        }
        A aT = AbstractC2018c.t(arrayList2, hB, kS, bool3 != null ? bool3.booleanValue() : a2.t());
        if (dVar.c) {
            aT = new e(aT);
        }
        return new C0311a(aT, i12, bool3 != null && dVar.f39616d);
    }

    public static n d(W w, k kVar, int i3, boolean z10) {
        W wE;
        A a2;
        Object objF = null;
        if (AbstractC2018c.j(w)) {
            return new n((Object) null, 1, 22);
        }
        if (!(w instanceof AbstractC2032q)) {
            if (!(w instanceof A)) {
                throw new NoWhenBranchMatchedException();
            }
            C0311a c0311aC = c((A) w, kVar, i3, TypeComponentPosition.INFLEXIBLE, false, z10);
            AbstractC2037w abstractC2037wF = (A) c0311aC.c;
            if (c0311aC.f7789b) {
                abstractC2037wF = AbstractC2018c.F(w, abstractC2037wF);
            }
            return new n(abstractC2037wF, c0311aC.f7788a, 22);
        }
        boolean z11 = w instanceof p273wc.h;
        AbstractC2032q abstractC2032q = (AbstractC2032q) w;
        A a10 = abstractC2032q.c;
        A a11 = abstractC2032q.f34890b;
        C0311a c0311aC2 = c(a11, kVar, i3, TypeComponentPosition.FLEXIBLE_LOWER, z11, z10);
        C0311a c0311aC3 = c(abstractC2032q.c, kVar, i3, TypeComponentPosition.FLEXIBLE_UPPER, z11, z10);
        A a12 = (A) c0311aC3.c;
        A a13 = (A) c0311aC2.c;
        if (a13 != null || a12 != null) {
            if (c0311aC2.f7789b || c0311aC3.f7789b) {
                if (a12 != null) {
                    if (a13 == null) {
                        a13 = a12;
                    }
                    wE = AbstractC2018c.e(a13, a12);
                } else {
                    h.d(a13);
                    wE = a13;
                }
                objF = AbstractC2018c.F(w, wE);
            } else if (z11) {
                A a14 = a13;
                if (a13 == null) {
                }
                if (a12 != null) {
                    a14 = a11;
                    a10 = a12;
                }
                a14 = a11;
                objF = new p273wc.h(a14, a10);
            } else {
                if (a13 == null) {
                }
                if (a12 != null) {
                    a2 = a11;
                    a10 = a12;
                }
                a2 = a11;
                objF = AbstractC2018c.e(a2, a10);
            }
        }
        return new n(objF, c0311aC2.f7788a, 22);
    }

    public AbstractC2037w a(kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar, InterfaceC1961b interfaceC1961b, boolean z10, U2.a aVar2, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, m mVar, boolean z11, Function1 function1) {
        p222ra.c cVar = new p222ra.c(interfaceC1961b, z10, aVar2, annotationQualifierApplicabilityType, false);
        AbstractC2037w abstractC2037w = (AbstractC2037w) function1.invoke(aVar);
        Collection collectionH = aVar.h();
        h.f(collectionH, "getOverriddenDescriptors(...)");
        Collection<InterfaceC1962c> collection = collectionH;
        ArrayList arrayList = new ArrayList(u.h0(collection));
        for (InterfaceC1962c interfaceC1962c : collection) {
            h.d(interfaceC1962c);
            arrayList.add((AbstractC2037w) function1.invoke(interfaceC1962c));
        }
        return b(cVar, abstractC2037w, arrayList, mVar, z11);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01de  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:114:0x0206  */
    /* JADX WARN: Code duplicated, block: B:120:0x0211  */
    /* JADX WARN: Code duplicated, block: B:121:0x021a  */
    /* JADX WARN: Code duplicated, block: B:123:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0222  */
    /* JADX WARN: Code duplicated, block: B:127:0x0226  */
    /* JADX WARN: Code duplicated, block: B:128:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0230  */
    /* JADX WARN: Code duplicated, block: B:130:0x0233  */
    /* JADX WARN: Code duplicated, block: B:132:0x0236  */
    /* JADX WARN: Code duplicated, block: B:133:0x0239  */
    /* JADX WARN: Code duplicated, block: B:142:0x024a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0261  */
    /* JADX WARN: Code duplicated, block: B:152:0x0265  */
    /* JADX WARN: Code duplicated, block: B:155:0x026a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0287  */
    /* JADX WARN: Code duplicated, block: B:170:0x028c  */
    /* JADX WARN: Code duplicated, block: B:171:0x028f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0292  */
    /* JADX WARN: Code duplicated, block: B:175:0x0297  */
    /* JADX WARN: Code duplicated, block: B:177:0x029b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:322:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x0165  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x0189  */
    /* JADX WARN: Code duplicated, block: B:79:0x018f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0196  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21, types: [kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v26, types: [kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier] */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [kotlin.reflect.jvm.internal.impl.load.java.l] */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier] */
    public AbstractC2037w b(p222ra.c cVar, AbstractC2037w abstractC2037w, List overrides, m mVar, boolean z10) {
        int size;
        boolean z11;
        Iterable annotations;
        Q qS;
        boolean z12;
        boolean z13;
        Iterable annotations2;
        Iterator it;
        MutabilityQualifier mutabilityQualifier;
        boolean z14;
        ArrayList arrayList;
        C1985a c1985a;
        k kVar;
        U2.a aVar;
        Iterator it2;
        f fVar;
        int i3;
        f fVar2;
        kotlin.reflect.jvm.internal.impl.load.java.s sVar;
        ?? r3;
        f fVarC;
        f fVarA;
        Object obj;
        boolean z15;
        f fVarC2;
        ?? r8;
        boolean z16;
        boolean z17;
        d dVar;
        NullabilityQualifier nullabilityQualifier;
        boolean z18;
        l lVar;
        NullabilityQualifier nullabilityQualifier2;
        boolean z19;
        Object next;
        f fVarG;
        Object objI;
        ReportLevel reportLevelH;
        ReportLevel reportLevel;
        f fVarG2;
        boolean z20;
        kotlin.reflect.jvm.internal.impl.name.c cVarD;
        MutabilityQualifier mutabilityQualifier2;
        K kN;
        NullabilityQualifier nullabilityQualifier3;
        boolean z21;
        Object dVar2;
        b bVar;
        ?? E6;
        TypeVariance typeVarianceO;
        p177nc.a aVar2 = (p177nc.a) cVar.c;
        U2.a aVar3 = (U2.a) cVar.f37529d;
        boolean z22 = cVar.f37527a;
        h.g(abstractC2037w, "<this>");
        h.g(overrides, "overrides");
        ArrayList arrayListM = cVar.m(abstractC2037w);
        ArrayList arrayList2 = new ArrayList(u.h0(overrides));
        Iterator it3 = overrides.iterator();
        while (it3.hasNext()) {
            arrayList2.add(cVar.m((b) it3.next()));
        }
        if (!z22 || overrides.isEmpty()) {
            size = arrayListM.size();
            break;
        }
        Iterator it4 = overrides.iterator();
        while (true) {
            if (!it4.hasNext()) {
                size = arrayListM.size();
                break;
            }
            b other = (b) it4.next();
            h.g(other, "other");
            if (!((kotlin.reflect.jvm.internal.impl.types.checker.n) ((p266vc.a) aVar3.f5075b).f37985u).a(abstractC2037w, (AbstractC2037w) other)) {
                size = 1;
                break;
            }
        }
        d[] dVarArr = new d[size];
        int i10 = 0;
        while (i10 < size) {
            a aVar4 = (a) arrayListM.get(i10);
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = (AnnotationQualifierApplicabilityType) cVar.f37530e;
            b bVar2 = aVar4.f39610a;
            Q q3 = aVar4.c;
            o oVar = o.f34870a;
            if (bVar2 != null) {
                if (q3 == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (bVar2 != null) {
                    annotations = ((AbstractC2037w) bVar2).getAnnotations();
                } else {
                    annotations = EmptyList.INSTANCE;
                }
                if (bVar2 != null || (kN = oVar.N(bVar2)) == null) {
                    qS = null;
                } else {
                    qS = kotlin.reflect.jvm.internal.impl.types.checker.h.s(kN);
                }
                z12 = z11;
                if (annotationQualifierApplicabilityType == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z12) {
                    if (!z13) {
                        ((p266vc.a) aVar3.f5075b).f37984t.getClass();
                    }
                    if (aVar2 != null || (annotations2 = aVar2.getAnnotations()) == null) {
                        annotations2 = EmptyList.INSTANCE;
                    }
                    annotations = s.O0(annotations2, annotations);
                }
                ((p266vc.a) aVar3.f5075b).f37981q.getClass();
                h.g(annotations, "annotations");
                it = annotations.iterator();
                mutabilityQualifier = null;
                while (true) {
                    if (it.hasNext()) {
                        z14 = z22;
                        arrayList = arrayListM;
                        break;
                    }
                    z14 = z22;
                    cVarD = C1985a.d(it.next());
                    arrayList = arrayListM;
                    if (s.x0(cVarD, w.f34323n)) {
                        mutabilityQualifier2 = MutabilityQualifier.READ_ONLY;
                    } else {
                        if (s.x0(cVarD, w.f34324o)) {
                            mutabilityQualifier2 = MutabilityQualifier.MUTABLE;
                        } else {
                            continue;
                        }
                        z22 = z14;
                        arrayListM = arrayList;
                    }
                    if (mutabilityQualifier == null && mutabilityQualifier != mutabilityQualifier2) {
                        mutabilityQualifier = null;
                        break;
                    }
                    mutabilityQualifier = mutabilityQualifier2;
                    z22 = z14;
                    arrayListM = arrayList;
                }
                c1985a = ((p266vc.a) aVar3.f5075b).f37981q;
                aVar = aVar3;
                kVar = new k(6, cVar, aVar4);
                c1985a.getClass();
                it2 = annotations.iterator();
                fVar = null;
                while (true) {
                    if (it2.hasNext()) {
                        i3 = size;
                        fVar2 = null;
                        break;
                    }
                    Iterator it5 = it2;
                    next = it5.next();
                    i3 = size;
                    fVarG = c1985a.g(next, ((Boolean) kVar.invoke(next)).booleanValue());
                    if (fVarG != null) {
                        fVar2 = null;
                    } else {
                        objI = c1985a.i(next);
                        if (objI != null) {
                            reportLevelH = c1985a.h(next);
                            if (reportLevelH == null) {
                                reportLevelH = c1985a.f34149a.f34290a.f34293a;
                            }
                            if (reportLevelH.isIgnore()) {
                                fVar2 = null;
                                fVarG = null;
                            } else {
                                reportLevel = reportLevelH;
                                fVarG2 = c1985a.g(objI, ((Boolean) kVar.invoke(objI)).booleanValue());
                                if (fVarG2 != null) {
                                    fVar2 = null;
                                    fVarG = f.a(fVarG2, null, reportLevel.isWarning(), 1);
                                } else {
                                    fVar2 = null;
                                    fVarG = null;
                                }
                            }
                        } else {
                            fVar2 = null;
                            fVarG = null;
                        }
                    }
                    if (fVar == null) {
                        fVar = fVarG;
                    } else {
                        boolean z23 = fVar.f39619b;
                        if (fVarG != null && !fVarG.equals(fVar) && (!(z20 = fVarG.f39619b) || z23)) {
                            if (z20 || !z23) {
                                fVar = fVar2;
                                break;
                            }
                            fVar = fVarG;
                        }
                    }
                    kVar = kVar;
                    it2 = it5;
                    c1985a = c1985a;
                    size = i3;
                }
                if (fVar != null) {
                    nullabilityQualifier2 = fVar.f39618a;
                    if (nullabilityQualifier2 == NullabilityQualifier.NOT_NULL || qS == null) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    dVar = new d(nullabilityQualifier2, mutabilityQualifier, z19, fVar.f39619b);
                    z16 = true;
                } else {
                    if (!z12 && !z13) {
                        annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_USE;
                    }
                    sVar = aVar4.f39611b;
                    if (sVar != null) {
                        lVar = (l) sVar.f34292a.get(annotationQualifierApplicabilityType);
                    } else {
                        r3 = fVar2;
                    }
                    if (qS != null) {
                        r3 = lVar;
                        fVarC = p222ra.c.c(qS);
                    } else {
                        r3 = lVar;
                        fVarC = fVar2;
                    }
                    if (fVarC != null) {
                        fVarA = f.a(fVarC, NullabilityQualifier.NOT_NULL, false, 2);
                    } else if (r3 != 0) {
                        fVarA = r3.f34175a;
                    } else {
                        fVarA = fVar2;
                    }
                    if (fVarC != null) {
                        obj = fVarC.f39618a;
                    } else {
                        obj = fVar2;
                    }
                    if (obj == NullabilityQualifier.NOT_NULL && (qS == null || r3 == 0 || !r3.c)) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (q3 != null || (fVarC2 = p222ra.c.c(q3)) == null) {
                        fVarC2 = fVar2;
                    } else if (fVarC2.f39618a == NullabilityQualifier.NULLABLE) {
                        fVarC2 = f.a(fVarC2, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2);
                    }
                    if (fVarC2 != null) {
                        NullabilityQualifier nullabilityQualifier4 = fVarC2.f39618a;
                        if (fVarA == null) {
                            fVarA = fVarC2;
                        } else {
                            NullabilityQualifier nullabilityQualifier5 = fVarA.f39618a;
                            boolean z24 = fVarA.f39619b;
                            z18 = fVarC2.f39619b;
                            if ((z18 || z24) && ((!z18 && z24) || (nullabilityQualifier4.compareTo(nullabilityQualifier5) >= 0 && nullabilityQualifier4.compareTo(nullabilityQualifier5) > 0))) {
                                fVarA = fVarC2;
                            }
                        }
                    }
                    if (fVarA != null) {
                        nullabilityQualifier = fVarA.f39618a;
                    } else {
                        r8 = fVar2;
                    }
                    if (fVarA != null) {
                        z16 = true;
                        if (fVarA.f39619b) {
                            r8 = nullabilityQualifier;
                            z17 = true;
                        }
                        dVar = new d(r8, mutabilityQualifier, z15, z17);
                    } else {
                        r8 = nullabilityQualifier;
                        z16 = true;
                    }
                    r8 = nullabilityQualifier;
                    z17 = false;
                    dVar = new d(r8, mutabilityQualifier, z15, z17);
                }
            } else {
                if (q3 != null) {
                    Variance varianceF = q3.F();
                    h.f(varianceF, "getVariance(...)");
                    typeVarianceO = com.th3rdwave.safeareacontext.g.o(varianceF);
                } else {
                    typeVarianceO = null;
                }
                if (typeVarianceO == TypeVariance.IN) {
                    dVar = d.f39613e;
                    aVar = aVar3;
                    z14 = z22;
                    arrayList = arrayListM;
                    i3 = size;
                    fVar2 = null;
                } else {
                    if (q3 == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (bVar2 != null) {
                        annotations = ((AbstractC2037w) bVar2).getAnnotations();
                    } else {
                        annotations = EmptyList.INSTANCE;
                    }
                    if (bVar2 != null) {
                        qS = null;
                    } else {
                        qS = null;
                    }
                    z12 = z11;
                    if (annotationQualifierApplicabilityType == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z12) {
                        if (!z13) {
                            ((p266vc.a) aVar3.f5075b).f37984t.getClass();
                        }
                        if (aVar2 != null) {
                            annotations2 = EmptyList.INSTANCE;
                        } else {
                            annotations2 = EmptyList.INSTANCE;
                        }
                        annotations = s.O0(annotations2, annotations);
                    }
                    ((p266vc.a) aVar3.f5075b).f37981q.getClass();
                    h.g(annotations, "annotations");
                    it = annotations.iterator();
                    mutabilityQualifier = null;
                    while (true) {
                        if (it.hasNext()) {
                            z14 = z22;
                            arrayList = arrayListM;
                            break;
                        }
                        z14 = z22;
                        cVarD = C1985a.d(it.next());
                        arrayList = arrayListM;
                        if (s.x0(cVarD, w.f34323n)) {
                            mutabilityQualifier2 = MutabilityQualifier.READ_ONLY;
                        } else {
                            if (s.x0(cVarD, w.f34324o)) {
                                mutabilityQualifier2 = MutabilityQualifier.MUTABLE;
                            } else {
                                continue;
                            }
                            z22 = z14;
                            arrayListM = arrayList;
                        }
                        if (mutabilityQualifier == null) {
                        }
                        mutabilityQualifier = mutabilityQualifier2;
                        z22 = z14;
                        arrayListM = arrayList;
                    }
                    c1985a = ((p266vc.a) aVar3.f5075b).f37981q;
                    aVar = aVar3;
                    kVar = new k(6, cVar, aVar4);
                    c1985a.getClass();
                    it2 = annotations.iterator();
                    fVar = null;
                    while (true) {
                        if (it2.hasNext()) {
                            i3 = size;
                            fVar2 = null;
                            break;
                        }
                        Iterator it6 = it2;
                        next = it6.next();
                        i3 = size;
                        fVarG = c1985a.g(next, ((Boolean) kVar.invoke(next)).booleanValue());
                        if (fVarG != null) {
                            fVar2 = null;
                        } else {
                            objI = c1985a.i(next);
                            if (objI != null) {
                                reportLevelH = c1985a.h(next);
                                if (reportLevelH == null) {
                                    reportLevelH = c1985a.f34149a.f34290a.f34293a;
                                }
                                if (reportLevelH.isIgnore()) {
                                    fVar2 = null;
                                    fVarG = null;
                                } else {
                                    reportLevel = reportLevelH;
                                    fVarG2 = c1985a.g(objI, ((Boolean) kVar.invoke(objI)).booleanValue());
                                    if (fVarG2 != null) {
                                        fVar2 = null;
                                        fVarG = f.a(fVarG2, null, reportLevel.isWarning(), 1);
                                    } else {
                                        fVar2 = null;
                                        fVarG = null;
                                    }
                                }
                            } else {
                                fVar2 = null;
                                fVarG = null;
                            }
                        }
                        if (fVar == null) {
                            fVar = fVarG;
                        } else {
                            boolean z25 = fVar.f39619b;
                            if (fVarG != null) {
                                continue;
                            }
                        }
                        kVar = kVar;
                        it2 = it6;
                        c1985a = c1985a;
                        size = i3;
                    }
                    if (fVar != null) {
                        nullabilityQualifier2 = fVar.f39618a;
                        if (nullabilityQualifier2 == NullabilityQualifier.NOT_NULL) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        dVar = new d(nullabilityQualifier2, mutabilityQualifier, z19, fVar.f39619b);
                    } else {
                        if (!z12) {
                            annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_USE;
                        }
                        sVar = aVar4.f39611b;
                        if (sVar != null) {
                            lVar = (l) sVar.f34292a.get(annotationQualifierApplicabilityType);
                        } else {
                            r3 = fVar2;
                        }
                        if (qS != null) {
                            r3 = lVar;
                            fVarC = p222ra.c.c(qS);
                        } else {
                            r3 = lVar;
                            fVarC = fVar2;
                        }
                        if (fVarC != null) {
                            fVarA = f.a(fVarC, NullabilityQualifier.NOT_NULL, false, 2);
                        } else if (r3 != 0) {
                            fVarA = r3.f34175a;
                        } else {
                            fVarA = fVar2;
                        }
                        if (fVarC != null) {
                            obj = fVarC.f39618a;
                        } else {
                            obj = fVar2;
                        }
                        if (obj == NullabilityQualifier.NOT_NULL) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (q3 != null) {
                            fVarC2 = fVar2;
                        } else {
                            fVarC2 = fVar2;
                        }
                        if (fVarC2 != null) {
                            NullabilityQualifier nullabilityQualifier6 = fVarC2.f39618a;
                            if (fVarA == null) {
                                fVarA = fVarC2;
                            } else {
                                NullabilityQualifier nullabilityQualifier7 = fVarA.f39618a;
                                boolean z26 = fVarA.f39619b;
                                z18 = fVarC2.f39619b;
                                if (z18) {
                                    fVarA = fVarC2;
                                } else {
                                    fVarA = fVarC2;
                                }
                            }
                        }
                        if (fVarA != null) {
                            nullabilityQualifier = fVarA.f39618a;
                        } else {
                            r8 = fVar2;
                        }
                        if (fVarA != null) {
                            z16 = true;
                            if (fVarA.f39619b) {
                                r8 = nullabilityQualifier;
                                z17 = true;
                            }
                            dVar = new d(r8, mutabilityQualifier, z15, z17);
                        } else {
                            r8 = nullabilityQualifier;
                            z16 = true;
                        }
                        r8 = nullabilityQualifier;
                        z17 = false;
                        dVar = new d(r8, mutabilityQualifier, z15, z17);
                    }
                }
                z16 = true;
            }
            ArrayList<d> arrayList3 = new ArrayList();
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                a aVar5 = (a) s.F0(i10, (List) it7.next());
                if (aVar5 == null || (bVar = aVar5.f39610a) == null) {
                    dVar2 = fVar2;
                } else {
                    NullabilityQualifier nullabilityQualifierE = p222ra.c.e(bVar);
                    if (nullabilityQualifierE == null) {
                        AbstractC2037w abstractC2037wF = AbstractC2018c.f((AbstractC2037w) bVar);
                        E6 = abstractC2037wF != null ? p222ra.c.e(abstractC2037wF) : fVar2;
                    } else {
                        E6 = nullabilityQualifierE;
                    }
                    String str = d.f33999a;
                    dVar2 = new d(E6, d.k.containsKey(p222ra.c.d(oVar.n(bVar))) ? MutabilityQualifier.READ_ONLY : d.j.containsKey(p222ra.c.d(oVar.f(bVar))) ? MutabilityQualifier.MUTABLE : fVar2, (oVar.m(bVar) || (((AbstractC2037w) bVar).w() instanceof e)) ? z16 : false, E6 != nullabilityQualifierE ? z16 : false);
                }
                if (dVar2 != null) {
                    arrayList3.add(dVar2);
                }
            }
            boolean z27 = (i10 == 0 && z14) ? z16 : false;
            boolean z28 = (i10 == 0 && (aVar2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.U) && ((P) ((kotlin.reflect.jvm.internal.impl.descriptors.U) aVar2)).k != null) ? z16 : false;
            NullabilityQualifier nullabilityQualifier8 = dVar.f39614a;
            ArrayList arrayList4 = new ArrayList();
            for (d dVar3 : arrayList3) {
                Object obj2 = dVar3.f39616d ? fVar2 : dVar3.f39614a;
                if (obj2 != null) {
                    arrayList4.add(obj2);
                }
            }
            Set setJ1 = s.j1(arrayList4);
            ?? r13 = dVar.f39616d ? fVar2 : nullabilityQualifier8;
            NullabilityQualifier nullabilityQualifier9 = NullabilityQualifier.FORCE_FLEXIBILITY;
            if (r13 != nullabilityQualifier9) {
                nullabilityQualifier9 = (NullabilityQualifier) p195p6.a.B(setJ1, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, r13, z27);
            }
            if (nullabilityQualifier9 == null) {
                ArrayList arrayList5 = new ArrayList();
                Iterator it8 = arrayList3.iterator();
                while (it8.hasNext()) {
                    NullabilityQualifier nullabilityQualifier10 = ((d) it8.next()).f39614a;
                    if (nullabilityQualifier10 != null) {
                        arrayList5.add(nullabilityQualifier10);
                    }
                }
                Set setJ2 = s.j1(arrayList5);
                nullabilityQualifier3 = NullabilityQualifier.FORCE_FLEXIBILITY;
                if (nullabilityQualifier8 != nullabilityQualifier3) {
                    nullabilityQualifier3 = (NullabilityQualifier) p195p6.a.B(setJ2, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier8, z27);
                }
            } else {
                nullabilityQualifier3 = nullabilityQualifier9;
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it9 = arrayList3.iterator();
            while (it9.hasNext()) {
                MutabilityQualifier mutabilityQualifier3 = ((d) it9.next()).f39615b;
                if (mutabilityQualifier3 != null) {
                    arrayList6.add(mutabilityQualifier3);
                }
            }
            MutabilityQualifier mutabilityQualifier4 = (MutabilityQualifier) p195p6.a.B(s.j1(arrayList6), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, dVar.f39615b, z27);
            NullabilityQualifier nullabilityQualifier11 = (nullabilityQualifier3 == null || z10 || (z28 && nullabilityQualifier3 == NullabilityQualifier.NULLABLE)) ? null : nullabilityQualifier3;
            if (nullabilityQualifier11 != NullabilityQualifier.NOT_NULL) {
                z21 = false;
            } else {
                if (!dVar.c) {
                    if (!arrayList3.isEmpty()) {
                        Iterator it10 = arrayList3.iterator();
                        while (true) {
                            if (it10.hasNext()) {
                                if (((d) it10.next()).c) {
                                }
                            }
                        }
                    }
                    z21 = false;
                }
                z21 = z16;
            }
            dVarArr[i10] = new d(nullabilityQualifier11, mutabilityQualifier4, z21, (nullabilityQualifier11 == null || nullabilityQualifier9 == nullabilityQualifier3) ? false : z16);
            i10++;
            aVar3 = aVar;
            z22 = z14;
            arrayListM = arrayList;
            size = i3;
        }
        return (AbstractC2037w) d(abstractC2037w.w(), new k(7, mVar, dVarArr), 0, cVar.f37528b).c;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:105:0x0213  */
    /* JADX WARN: Code duplicated, block: B:106:0x0217  */
    /* JADX WARN: Code duplicated, block: B:108:0x021a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0221  */
    /* JADX WARN: Code duplicated, block: B:112:0x0225  */
    /* JADX WARN: Code duplicated, block: B:115:0x022b  */
    /* JADX WARN: Code duplicated, block: B:116:0x022f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0251  */
    /* JADX WARN: Code duplicated, block: B:121:0x0257  */
    /* JADX WARN: Code duplicated, block: B:122:0x0260  */
    /* JADX WARN: Code duplicated, block: B:124:0x0264  */
    /* JADX WARN: Code duplicated, block: B:126:0x0271 A[EDGE_INSN: B:126:0x0271->B:133:0x0296 BREAK  A[LOOP:4: B:128:0x0278->B:197:?]] */
    /* JADX WARN: Code duplicated, block: B:127:0x0274  */
    /* JADX WARN: Code duplicated, block: B:130:0x027e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0299  */
    /* JADX WARN: Code duplicated, block: B:136:0x029c  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x02da  */
    /* JADX WARN: Code duplicated, block: B:157:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:164:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:166:0x0305  */
    /* JADX WARN: Code duplicated, block: B:168:0x0309  */
    /* JADX WARN: Code duplicated, block: B:173:0x0329  */
    /* JADX WARN: Code duplicated, block: B:179:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[LOOP:4: B:128:0x0278->B:197:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x015a  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.b] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.descriptors.U, kotlin.reflect.jvm.internal.impl.descriptors.b] */
    /* JADX WARN: Type inference failed for: r24v0, types: [zc.c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [kotlin.reflect.jvm.internal.impl.descriptors.b, kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.j] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.reflect.jvm.internal.impl.load.java.descriptors.a] */
    /* JADX WARN: Type inference failed for: r5v40 */
    public ArrayList e(U2.a c, Collection platformSignatures) {
        g annotations;
        AbstractC2037w type;
        j jVar;
        boolean z10;
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        J j;
        boolean z11;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType;
        m mVar;
        kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar;
        boolean z12;
        AbstractC2037w abstractC2037wA;
        AbstractC2037w returnType;
        boolean z13;
        Pair pair;
        ArrayList arrayList3;
        int i3;
        int i10;
        AbstractC2037w type2;
        p201pc.u uVarV;
        boolean z14;
        p201pc.u uVarV2;
        boolean zC;
        List listN;
        Iterator it;
        AbstractC2037w type3;
        boolean z15;
        m mVar2;
        U2.a aVarM;
        p201pc.H h10;
        k kVar = k.f39632e;
        h.g(c, "c");
        h.g(platformSignatures, "platformSignatures");
        Collection<??> collection = platformSignatures;
        ArrayList arrayList4 = new ArrayList(u.h0(collection));
        for (?? A1 : collection) {
            if ((A1 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) && (A1.getKind() != CallableMemberDescriptor$Kind.FAKE_OVERRIDE || A1.a().h().size() != 1)) {
                InterfaceC1966g interfaceC1966gG = AbstractC1976q.g(A1);
                if (interfaceC1966gG == null) {
                    annotations = ((Ac.c) A1).getAnnotations();
                } else {
                    j jVar2 = interfaceC1966gG instanceof j ? (j) interfaceC1966gG : null;
                    List list = jVar2 != null ? (List) jVar2.k.getValue() : null;
                    if (list == null || list.isEmpty()) {
                        annotations = ((Ac.c) A1).getAnnotations();
                    } else {
                        ArrayList arrayList5 = new ArrayList(u.h0(list));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(new C1993f(c, (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e) it2.next(), true));
                        }
                        ArrayList arrayListO0 = s.O0(((Ac.c) A1).getAnnotations(), arrayList5);
                        annotations = arrayListO0.isEmpty() ? f.f36174a : new p177nc.h(arrayListO0, 0);
                    }
                }
                U2.a aVarM2 = com.bumptech.glide.e.m(c, annotations);
                ?? r10 = (!(A1 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) || (h10 = ((G) A1).x) == null || h10.f37184f) ? A1 : h10;
                if (A1.V() != null) {
                    InterfaceC1977s interfaceC1977s = r10 instanceof InterfaceC1977s ? (InterfaceC1977s) r10 : null;
                    kotlin.reflect.jvm.internal.impl.descriptors.U u3 = interfaceC1977s != null ? (kotlin.reflect.jvm.internal.impl.descriptors.U) interfaceC1977s.z0(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.f34162G) : null;
                    type = a((kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) A1, u3, false, u3 != null ? com.bumptech.glide.e.m(aVarM2, ((Ac.c) u3).getAnnotations()) : aVarM2, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, null, false, k.f39630b);
                } else {
                    type = null;
                }
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar = A1 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.e ? (kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) A1 : null;
                if (eVar != null) {
                    InterfaceC1969j interfaceC1969jG = eVar.g();
                    h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String strE0 = com.facebook.imagepipeline.nativecode.b.e0((InterfaceC1964e) interfaceC1969jG, com.th3rdwave.safeareacontext.g.l(eVar, 3));
                    if (strE0 == null || (jVar = (j) i.f39626d.get(strE0)) == null) {
                        jVar = null;
                    } else {
                        String str3 = jVar.c;
                        if (str3 != null && !x.v0(str3, "2.", false)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (str3 != null) {
                            jVar = jVar.f39629d;
                        }
                    }
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    jVar.f39628b.size();
                    ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) A1).N().size();
                }
                r javaTypeEnhancementState = ((p266vc.a) c.f5075b).f37986v;
                h.g(javaTypeEnhancementState, "javaTypeEnhancementState");
                if (javaTypeEnhancementState.f34291b.invoke(kotlin.reflect.jvm.internal.impl.load.java.p.f34283a) == ReportLevel.STRICT) {
                    if ((A1 instanceof InterfaceC1977s) && h.b(A1.z0(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.f34163H), Boolean.TRUE)) {
                        z10 = true;
                    }
                    List<??> listN2 = r10.N();
                    str = "getValueParameters(...)";
                    h.f(listN2, "getValueParameters(...)");
                    arrayList = new ArrayList(u.h0(listN2));
                    for (?? r15 : listN2) {
                        if (jVar != null) {
                            mVar2 = (m) s.F0(((P) r15).f37219g, jVar.f39628b);
                        } else {
                            mVar2 = null;
                        }
                        Gc.o oVar = new Gc.o(r15, 25);
                        ArrayList arrayList6 = arrayList;
                        kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar2 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) A1;
                        if (r15 != 0) {
                            aVarM = com.bumptech.glide.e.m(aVarM2, ((Ac.c) r15).getAnnotations());
                        } else {
                            aVarM = aVarM2;
                        }
                        arrayList6.add(a(aVar2, r15, false, aVarM, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, mVar2, z10, oVar));
                        arrayList = arrayList6;
                        str = str;
                    }
                    str2 = str;
                    arrayList2 = arrayList;
                    if (A1 instanceof J) {
                        j = (J) A1;
                    } else {
                        j = null;
                    }
                    if (j != null) {
                        z11 = true;
                        if (p000a.a.R(j)) {
                            annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
                        }
                        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = annotationQualifierApplicabilityType;
                        if (jVar != null) {
                            mVar = jVar.f39627a;
                        } else {
                            mVar = null;
                        }
                        aVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) A1;
                        z12 = z11;
                        abstractC2037wA = a(aVar, r10, true, aVarM2, annotationQualifierApplicabilityType2, mVar, false, k.c);
                        returnType = A1.getReturnType();
                        h.d(returnType);
                        if (U.c(returnType, kVar, null)) {
                            z13 = z12;
                        } else {
                            uVarV2 = A1.V();
                            if (uVarV2 != null) {
                                zC = U.c(uVarV2.getType(), kVar, null);
                            } else {
                                zC = false;
                            }
                            if (zC) {
                                z13 = z12;
                            } else {
                                listN = A1.N();
                                h.f(listN, str2);
                                if (listN.isEmpty()) {
                                    z15 = false;
                                    break;
                                }
                                it = listN.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z15 = false;
                                        break;
                                    }
                                    type3 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
                                    h.f(type3, "getType(...)");
                                    if (U.c(type3, kVar, null)) {
                                        z15 = z12;
                                        break;
                                    }
                                }
                                if (z15) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                            }
                        }
                        if (z13) {
                            pair = new Pair(Ic.b.f2773a, new kotlin.reflect.jvm.internal.impl.load.java.f());
                        } else {
                            pair = null;
                        }
                        if (type == null || abstractC2037wA != null) {
                            if (type == null) {
                                uVarV = A1.V();
                                if (uVarV != null) {
                                    type = uVarV.getType();
                                } else {
                                    type = null;
                                }
                            }
                            arrayList3 = new ArrayList(u.h0(arrayList2));
                            i3 = 0;
                            for (Object obj : arrayList2) {
                                i10 = i3 + 1;
                                if (i3 >= 0) {
                                    t.g0();
                                    throw null;
                                }
                                type2 = (AbstractC2037w) obj;
                                if (type2 == null) {
                                    type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                                    h.f(type2, "getType(...)");
                                }
                                arrayList3.add(type2);
                                i3 = i10;
                            }
                            if (abstractC2037wA == null) {
                                abstractC2037wA = A1.getReturnType();
                                h.d(abstractC2037wA);
                            }
                            A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                        } else {
                            if (arrayList2.isEmpty()) {
                                z14 = false;
                                break;
                            }
                            Iterator it3 = arrayList2.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z14 = false;
                                    break;
                                }
                                if (((AbstractC2037w) it3.next()) != null ? z12 : false) {
                                    z14 = z12;
                                    break;
                                }
                            }
                            if (z14 || pair != null) {
                                if (type == null) {
                                    uVarV = A1.V();
                                    if (uVarV != null) {
                                        type = uVarV.getType();
                                    } else {
                                        type = null;
                                    }
                                }
                                arrayList3 = new ArrayList(u.h0(arrayList2));
                                i3 = 0;
                                while (r6.hasNext()) {
                                    i10 = i3 + 1;
                                    if (i3 >= 0) {
                                        t.g0();
                                        throw null;
                                    }
                                    type2 = (AbstractC2037w) obj;
                                    if (type2 == null) {
                                        type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                                        h.f(type2, "getType(...)");
                                    }
                                    arrayList3.add(type2);
                                    i3 = i10;
                                }
                                if (abstractC2037wA == null) {
                                    abstractC2037wA = A1.getReturnType();
                                    h.d(abstractC2037wA);
                                }
                                A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                            }
                        }
                    } else {
                        z11 = true;
                    }
                    annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                    AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = annotationQualifierApplicabilityType;
                    if (jVar != null) {
                        mVar = jVar.f39627a;
                    } else {
                        mVar = null;
                    }
                    aVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) A1;
                    z12 = z11;
                    abstractC2037wA = a(aVar, r10, true, aVarM2, annotationQualifierApplicabilityType3, mVar, false, k.c);
                    returnType = A1.getReturnType();
                    h.d(returnType);
                    if (U.c(returnType, kVar, null)) {
                        z13 = z12;
                    } else {
                        uVarV2 = A1.V();
                        if (uVarV2 != null) {
                            zC = U.c(uVarV2.getType(), kVar, null);
                        } else {
                            zC = false;
                        }
                        if (zC) {
                            listN = A1.N();
                            h.f(listN, str2);
                            if (listN.isEmpty()) {
                                z15 = false;
                                break;
                            }
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z15 = false;
                                    break;
                                }
                                type3 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
                                h.f(type3, "getType(...)");
                                if (U.c(type3, kVar, null)) {
                                    z15 = z12;
                                    break;
                                }
                            }
                            if (z15) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z13 = z12;
                        }
                    }
                    if (z13) {
                        pair = new Pair(Ic.b.f2773a, new kotlin.reflect.jvm.internal.impl.load.java.f());
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        if (type == null) {
                            uVarV = A1.V();
                            if (uVarV != null) {
                                type = uVarV.getType();
                            } else {
                                type = null;
                            }
                        }
                        arrayList3 = new ArrayList(u.h0(arrayList2));
                        i3 = 0;
                        while (r6.hasNext()) {
                            i10 = i3 + 1;
                            if (i3 >= 0) {
                                t.g0();
                                throw null;
                            }
                            type2 = (AbstractC2037w) obj;
                            if (type2 == null) {
                                type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                                h.f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i3 = i10;
                        }
                        if (abstractC2037wA == null) {
                            abstractC2037wA = A1.getReturnType();
                            h.d(abstractC2037wA);
                        }
                        A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                    } else {
                        if (type == null) {
                            uVarV = A1.V();
                            if (uVarV != null) {
                                type = uVarV.getType();
                            } else {
                                type = null;
                            }
                        }
                        arrayList3 = new ArrayList(u.h0(arrayList2));
                        i3 = 0;
                        while (r6.hasNext()) {
                            i10 = i3 + 1;
                            if (i3 >= 0) {
                                t.g0();
                                throw null;
                            }
                            type2 = (AbstractC2037w) obj;
                            if (type2 == null) {
                                type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                                h.f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i3 = i10;
                        }
                        if (abstractC2037wA == null) {
                            abstractC2037wA = A1.getReturnType();
                            h.d(abstractC2037wA);
                        }
                        A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                    }
                } else {
                    ((p266vc.a) aVarM2.f5075b).f37984t.getClass();
                }
                z10 = false;
                List<??> listN3 = r10.N();
                str = "getValueParameters(...)";
                h.f(listN3, "getValueParameters(...)");
                arrayList = new ArrayList(u.h0(listN3));
                while (r11.hasNext()) {
                    if (jVar != null) {
                        mVar2 = (m) s.F0(((P) r15).f37219g, jVar.f39628b);
                    } else {
                        mVar2 = null;
                    }
                    Gc.o oVar2 = new Gc.o(r15, 25);
                    ArrayList arrayList7 = arrayList;
                    kotlin.reflect.jvm.internal.impl.load.java.descriptors.a aVar3 = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) A1;
                    if (r15 != 0) {
                        aVarM = com.bumptech.glide.e.m(aVarM2, ((Ac.c) r15).getAnnotations());
                    } else {
                        aVarM = aVarM2;
                    }
                    arrayList7.add(a(aVar3, r15, false, aVarM, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, mVar2, z10, oVar2));
                    arrayList = arrayList7;
                    str = str;
                }
                str2 = str;
                arrayList2 = arrayList;
                if (A1 instanceof J) {
                    j = (J) A1;
                } else {
                    j = null;
                }
                if (j != null) {
                    z11 = true;
                    if (p000a.a.R(j)) {
                        annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
                    }
                    AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType4 = annotationQualifierApplicabilityType;
                    if (jVar != null) {
                        mVar = jVar.f39627a;
                    } else {
                        mVar = null;
                    }
                    aVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) A1;
                    z12 = z11;
                    abstractC2037wA = a(aVar, r10, true, aVarM2, annotationQualifierApplicabilityType4, mVar, false, k.c);
                    returnType = A1.getReturnType();
                    h.d(returnType);
                    if (U.c(returnType, kVar, null)) {
                        z13 = z12;
                    } else {
                        uVarV2 = A1.V();
                        if (uVarV2 != null) {
                            zC = U.c(uVarV2.getType(), kVar, null);
                        } else {
                            zC = false;
                        }
                        if (zC) {
                            listN = A1.N();
                            h.f(listN, str2);
                            if (listN.isEmpty()) {
                                z15 = false;
                                break;
                            }
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z15 = false;
                                    break;
                                }
                                type3 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
                                h.f(type3, "getType(...)");
                                if (U.c(type3, kVar, null)) {
                                    z15 = z12;
                                    break;
                                }
                            }
                            if (z15) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z13 = z12;
                        }
                    }
                    if (z13) {
                        pair = new Pair(Ic.b.f2773a, new kotlin.reflect.jvm.internal.impl.load.java.f());
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        if (type == null) {
                            uVarV = A1.V();
                            if (uVarV != null) {
                                type = uVarV.getType();
                            } else {
                                type = null;
                            }
                        }
                        arrayList3 = new ArrayList(u.h0(arrayList2));
                        i3 = 0;
                        while (r6.hasNext()) {
                            i10 = i3 + 1;
                            if (i3 >= 0) {
                                t.g0();
                                throw null;
                            }
                            type2 = (AbstractC2037w) obj;
                            if (type2 == null) {
                                type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                                h.f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i3 = i10;
                        }
                        if (abstractC2037wA == null) {
                            abstractC2037wA = A1.getReturnType();
                            h.d(abstractC2037wA);
                        }
                        A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                    } else {
                        if (type == null) {
                            uVarV = A1.V();
                            if (uVarV != null) {
                                type = uVarV.getType();
                            } else {
                                type = null;
                            }
                        }
                        arrayList3 = new ArrayList(u.h0(arrayList2));
                        i3 = 0;
                        while (r6.hasNext()) {
                            i10 = i3 + 1;
                            if (i3 >= 0) {
                                t.g0();
                                throw null;
                            }
                            type2 = (AbstractC2037w) obj;
                            if (type2 == null) {
                                type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                                h.f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i3 = i10;
                        }
                        if (abstractC2037wA == null) {
                            abstractC2037wA = A1.getReturnType();
                            h.d(abstractC2037wA);
                        }
                        A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                    }
                } else {
                    z11 = true;
                }
                annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType5 = annotationQualifierApplicabilityType;
                if (jVar != null) {
                    mVar = jVar.f39627a;
                } else {
                    mVar = null;
                }
                aVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) A1;
                z12 = z11;
                abstractC2037wA = a(aVar, r10, true, aVarM2, annotationQualifierApplicabilityType5, mVar, false, k.c);
                returnType = A1.getReturnType();
                h.d(returnType);
                if (U.c(returnType, kVar, null)) {
                    z13 = z12;
                } else {
                    uVarV2 = A1.V();
                    if (uVarV2 != null) {
                        zC = U.c(uVarV2.getType(), kVar, null);
                    } else {
                        zC = false;
                    }
                    if (zC) {
                        listN = A1.N();
                        h.f(listN, str2);
                        if (listN.isEmpty()) {
                            z15 = false;
                            break;
                        }
                        it = listN.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z15 = false;
                                break;
                            }
                            type3 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
                            h.f(type3, "getType(...)");
                            if (U.c(type3, kVar, null)) {
                                z15 = z12;
                                break;
                            }
                        }
                        if (z15) {
                            z13 = z12;
                        } else {
                            z13 = false;
                        }
                    } else {
                        z13 = z12;
                    }
                }
                if (z13) {
                    pair = new Pair(Ic.b.f2773a, new kotlin.reflect.jvm.internal.impl.load.java.f());
                } else {
                    pair = null;
                }
                if (type == null) {
                    if (type == null) {
                        uVarV = A1.V();
                        if (uVarV != null) {
                            type = uVarV.getType();
                        } else {
                            type = null;
                        }
                    }
                    arrayList3 = new ArrayList(u.h0(arrayList2));
                    i3 = 0;
                    while (r6.hasNext()) {
                        i10 = i3 + 1;
                        if (i3 >= 0) {
                            t.g0();
                            throw null;
                        }
                        type2 = (AbstractC2037w) obj;
                        if (type2 == null) {
                            type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                            h.f(type2, "getType(...)");
                        }
                        arrayList3.add(type2);
                        i3 = i10;
                    }
                    if (abstractC2037wA == null) {
                        abstractC2037wA = A1.getReturnType();
                        h.d(abstractC2037wA);
                    }
                    A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                } else {
                    if (type == null) {
                        uVarV = A1.V();
                        if (uVarV != null) {
                            type = uVarV.getType();
                        } else {
                            type = null;
                        }
                    }
                    arrayList3 = new ArrayList(u.h0(arrayList2));
                    i3 = 0;
                    while (r6.hasNext()) {
                        i10 = i3 + 1;
                        if (i3 >= 0) {
                            t.g0();
                            throw null;
                        }
                        type2 = (AbstractC2037w) obj;
                        if (type2 == null) {
                            type2 = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) A1.N().get(i3))).getType();
                            h.f(type2, "getType(...)");
                        }
                        arrayList3.add(type2);
                        i3 = i10;
                    }
                    if (abstractC2037wA == null) {
                        abstractC2037wA = A1.getReturnType();
                        h.d(abstractC2037wA);
                    }
                    A1 = aVar.A0(type, arrayList3, abstractC2037wA, pair);
                }
            }
            arrayList4.add(A1);
        }
        return arrayList4;
    }
}
