package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import p201pc.AbstractC2173f;
import p201pc.AbstractC2180m;
import p201pc.C2172e;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2020e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2020e f34876a = new C2020e();

    public static final boolean b(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, Pc.c cVar) {
        if (bVar.k(cVar)) {
            return true;
        }
        if (!(cVar instanceof Pc.a)) {
            return false;
        }
        N nC = bVar.c(bVar.i((Pc.a) cVar));
        return !bVar.n0(nC) && bVar.k(bVar.f(bVar.S(nC)));
    }

    public static final boolean c(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, J j, Pc.c cVar, Pc.c cVar2, boolean z10) {
        Collection<Pc.b> collectionP = bVar.p(cVar);
        if ((collectionP instanceof Collection) && collectionP.isEmpty()) {
            return false;
        }
        for (Pc.b bVar2 : collectionP) {
            if (kotlin.jvm.internal.h.b(bVar.N(bVar2), bVar.r(cVar2))) {
                return true;
            }
            if (z10 && m(f34876a, j, cVar2, bVar2)) {
                return true;
            }
        }
        return false;
    }

    public static List d(J j, Pc.c cVar, Pc.f fVar) {
        AbstractC2018c abstractC2018cY;
        I i3 = I.c;
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = j.c;
        bVar.l(cVar, fVar);
        if (!bVar.d0(fVar) && bVar.u(cVar)) {
            return EmptyList.INSTANCE;
        }
        if (bVar.g0(fVar)) {
            if (!bVar.a(bVar.r(cVar), fVar)) {
                return EmptyList.INSTANCE;
            }
            A aC0 = bVar.c0(cVar, CaptureStatus.FOR_SUBTYPING);
            if (aC0 != null) {
                cVar = aC0;
            }
            return kotlin.reflect.full.a.H(cVar);
        }
        Vc.g gVar = new Vc.g();
        j.b();
        ArrayDeque arrayDeque = j.f34835g;
        kotlin.jvm.internal.h.d(arrayDeque);
        Vc.h hVar = j.f34836h;
        kotlin.jvm.internal.h.d(hVar);
        arrayDeque.push(cVar);
        while (!arrayDeque.isEmpty()) {
            if (hVar.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + cVar + ". Supertypes = " + kotlin.collections.s.I0(hVar, null, null, null, null, 63)).toString());
            }
            Pc.c cVar2 = (Pc.c) arrayDeque.pop();
            kotlin.jvm.internal.h.d(cVar2);
            if (hVar.add(cVar2)) {
                Pc.c cVarC0 = bVar.c0(cVar2, CaptureStatus.FOR_SUBTYPING);
                if (cVarC0 == null) {
                    cVarC0 = cVar2;
                }
                if (bVar.a(bVar.r(cVarC0), fVar)) {
                    gVar.add(cVarC0);
                    abstractC2018cY = i3;
                } else {
                    abstractC2018cY = bVar.t(cVarC0) == 0 ? I.f34827b : bVar.Y(cVarC0);
                }
                if (abstractC2018cY.equals(i3)) {
                    abstractC2018cY = null;
                }
                if (abstractC2018cY != null) {
                    Iterator it = bVar.Z(bVar.r(cVar2)).iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(abstractC2018cY.C(j, (Pc.b) it.next()));
                    }
                }
            }
        }
        j.a();
        return gVar;
    }

    public static List e(J j, Pc.c cVar, Pc.f fVar) {
        List listD = d(j, cVar, fVar);
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = j.c;
        if (listD.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD) {
                Pc.d dVarV = bVar.v((Pc.c) obj);
                int iQ0 = bVar.q0(dVarV);
                int i3 = 0;
                while (true) {
                    if (i3 >= iQ0) {
                        arrayList.add(obj);
                        break;
                    }
                    if (bVar.k0(bVar.S(bVar.R(dVarV, i3))) != null) {
                        break;
                    }
                    i3++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return listD;
    }

    public static boolean g(J j, Pc.b a2, Pc.b b10) {
        kotlin.jvm.internal.h.g(a2, "a");
        kotlin.jvm.internal.h.g(b10, "b");
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = j.c;
        if (a2 == b10) {
            return true;
        }
        if (k(bVar, a2) && k(bVar, b10)) {
            W wC = j.c(j.d(a2));
            W wC2 = j.c(j.d(b10));
            A aN = bVar.n(wC);
            if (!bVar.a(bVar.N(wC), bVar.N(wC2))) {
                return false;
            }
            if (bVar.t(aN) == 0) {
                return bVar.h0(wC) || bVar.h0(wC2) || bVar.h(aN) == bVar.h(bVar.n(wC2));
            }
        }
        C2020e c2020e = f34876a;
        return m(c2020e, j, a2, b10) && m(c2020e, j, b10, a2);
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.Q j(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, Pc.b bVar2, Pc.b bVar3) {
        W wS;
        int iT = bVar.t(bVar2);
        int i3 = 0;
        while (true) {
            if (i3 >= iT) {
                return null;
            }
            Pc.e eVarV = bVar.V(bVar2, i3);
            Pc.e eVar = bVar.n0(eVarV) ? null : eVarV;
            if (eVar != null && (wS = bVar.S(eVar)) != null) {
                boolean z10 = bVar.O(bVar.s(bVar.n(wS))) && bVar.O(bVar.s(bVar.n(bVar3)));
                if (wS.equals(bVar3) || (z10 && kotlin.jvm.internal.h.b(bVar.N(wS), bVar.N(bVar3)))) {
                    return bVar.I(bVar.N(bVar2), i3);
                }
                kotlin.reflect.jvm.internal.impl.descriptors.Q qJ = j(bVar, wS, bVar3);
                if (qJ != null) {
                    return qJ;
                }
            }
            i3++;
        }
    }

    public static boolean k(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, Pc.b bVar2) {
        if (!bVar.X(bVar.N(bVar2))) {
            return false;
        }
        bVar.w(bVar2);
        return (bVar.m(bVar2) || bVar.b(bVar2) || bVar.e0(bVar2)) ? false : true;
    }

    public static boolean l(J j, Pc.d capturedSubArguments, Pc.c cVar) {
        boolean zG;
        kotlin.jvm.internal.h.g(capturedSubArguments, "capturedSubArguments");
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = j.c;
        K kR = bVar.r(cVar);
        int iQ0 = bVar.q0(capturedSubArguments);
        int iL = bVar.L(kR);
        if (iQ0 == iL && iQ0 == bVar.t(cVar)) {
            for (int i3 = 0; i3 < iL; i3++) {
                Pc.e eVarV = bVar.V(cVar, i3);
                if (!bVar.n0(eVarV)) {
                    W wS = bVar.S(eVarV);
                    Pc.e eVarR = bVar.R(capturedSubArguments, i3);
                    bVar.q(eVarR);
                    TypeVariance typeVariance = TypeVariance.INV;
                    W wS2 = bVar.S(eVarR);
                    TypeVariance declared = bVar.b0(bVar.I(kR, i3));
                    TypeVariance useSite = bVar.q(eVarV);
                    kotlin.jvm.internal.h.g(declared, "declared");
                    kotlin.jvm.internal.h.g(useSite, "useSite");
                    if (declared == typeVariance) {
                        declared = useSite;
                    } else if (useSite != typeVariance && declared != useSite) {
                        declared = null;
                    }
                    if (declared == null) {
                        return j.f34830a;
                    }
                    if (declared == typeVariance) {
                        n(bVar, wS2, wS);
                        n(bVar, wS, wS2);
                    }
                    int i10 = j.f34834f;
                    if (i10 > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + wS2).toString());
                    }
                    j.f34834f = i10 + 1;
                    int i11 = AbstractC2019d.f34874a[declared.ordinal()];
                    if (i11 != 1) {
                        C2020e c2020e = f34876a;
                        if (i11 == 2) {
                            zG = m(c2020e, j, wS2, wS);
                        } else {
                            if (i11 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            zG = m(c2020e, j, wS, wS2);
                        }
                    } else {
                        zG = g(j, wS2, wS);
                    }
                    j.f34834f--;
                    if (!zG) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0289  */
    /* JADX WARN: Code duplicated, block: B:176:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:230:0x0410  */
    /* JADX WARN: Code duplicated, block: B:233:0x0421  */
    /* JADX WARN: Code duplicated, block: B:237:0x042c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x042e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0440  */
    /* JADX WARN: Code duplicated, block: B:245:0x0452  */
    /* JADX WARN: Code duplicated, block: B:247:0x0455  */
    /* JADX WARN: Code duplicated, block: B:250:0x0468  */
    /* JADX WARN: Code duplicated, block: B:252:0x0474  */
    /* JADX WARN: Code duplicated, block: B:255:0x047f  */
    /* JADX WARN: Code duplicated, block: B:263:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:273:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:278:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:280:0x0506  */
    /* JADX WARN: Code duplicated, block: B:282:0x0512  */
    /* JADX WARN: Code duplicated, block: B:284:0x0517  */
    /* JADX WARN: Code duplicated, block: B:287:0x0522  */
    /* JADX WARN: Code duplicated, block: B:290:0x0538  */
    /* JADX WARN: Code duplicated, block: B:292:0x0540  */
    /* JADX WARN: Code duplicated, block: B:296:0x0555  */
    /* JADX WARN: Code duplicated, block: B:297:0x0557  */
    /* JADX WARN: Code duplicated, block: B:301:0x055f  */
    /* JADX WARN: Code duplicated, block: B:307:0x0575  */
    /* JADX WARN: Code duplicated, block: B:311:0x058d A[LOOP:7: B:305:0x056f->B:311:0x058d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:327:0x0422 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x048e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x04ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x04dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0591 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x054f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0563 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0589 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x0532 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x0532 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:? A[LOOP:12: B:49:0x00d3->B:366:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[LOOP:13: B:65:0x0112->B:369:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:70:0x0123  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:75:0x0136  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.types.checker.b] */
    /* JADX WARN: Type inference failed for: r9v22, types: [int] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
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
    public static boolean m(C2020e c2020e, J j, Pc.b subType, Pc.b superType) {
        Boolean boolValueOf;
        Boolean bool;
        boolean z10;
        List<Pc.c> listD;
        I i3;
        ArrayList<Pc.c> arrayList;
        int size;
        K kR;
        ArrayDeque arrayDeque;
        Vc.h hVar;
        Pc.c cVar;
        I i10;
        Iterator it;
        Pc.c cVarC;
        ArgumentList argumentList;
        int iL;
        boolean z11;
        boolean z12;
        ?? r10;
        boolean zL;
        boolean z13;
        boolean z14;
        Pc.e eVarG;
        W wS;
        A aZ;
        A aF0;
        K kR2;
        K kR3;
        kotlin.reflect.jvm.internal.impl.descriptors.Q qJ;
        Collection collectionZ;
        Iterator it2;
        Collection collectionZ2;
        Iterator it3;
        boolean z15;
        ?? context = j.c;
        kotlin.jvm.internal.h.g(subType, "subType");
        kotlin.jvm.internal.h.g(superType, "superType");
        boolean z16 = true;
        if (subType != superType) {
            j.getClass();
            boolean z17 = false;
            W wC = j.c(j.d(subType));
            W wC2 = j.c(j.d(superType));
            A aN = context.n(wC);
            A aF = context.f(wC2);
            if (!context.j0(aN) && !context.j0(aF)) {
                context.C(aN);
                context.e(aN);
                context.e(aF);
                C2028m c2028mS0 = context.s0(aF);
                if (c2028mS0 == null || (aF0 = context.f0(c2028mS0)) == null) {
                    aF0 = aF;
                }
                Pc.a aVarD = context.d(aF0);
                Pc.b bVarM = aVarD != null ? context.M(aVarD) : null;
                C2020e c2020e2 = f34876a;
                if (aVarD == null || bVarM == null) {
                    kR2 = context.r(aF);
                    if (context.i0(kR2)) {
                        context.h(aF);
                        collectionZ2 = context.Z(kR2);
                        if (!(collectionZ2 instanceof Collection) && collectionZ2.isEmpty()) {
                            z15 = true;
                            break;
                        }
                        it3 = collectionZ2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z15 = true;
                                break;
                            }
                            if (!m(c2020e2, j, aN, (Pc.b) it3.next())) {
                                z15 = false;
                                break;
                            }
                        }
                        boolValueOf = Boolean.valueOf(z15);
                    } else {
                        kR3 = context.r(aN);
                        if (aN instanceof Pc.a) {
                            qJ = j(context, aF, aN);
                            if (qJ == null && context.Q(qJ, context.r(aF))) {
                                boolValueOf = Boolean.TRUE;
                            } else {
                                boolValueOf = null;
                            }
                        } else {
                            if (context.i0(kR3)) {
                                collectionZ = context.Z(kR3);
                                if ((collectionZ instanceof Collection) || !collectionZ.isEmpty()) {
                                    it2 = collectionZ.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            qJ = j(context, aF, aN);
                                            if (qJ == null) {
                                            }
                                        } else if (!(((Pc.b) it2.next()) instanceof Pc.a)) {
                                        }
                                    }
                                } else {
                                    qJ = j(context, aF, aN);
                                    if (qJ == null) {
                                    }
                                }
                            }
                            boolValueOf = null;
                        }
                    }
                } else {
                    if (context.h(aF)) {
                        bVarM = context.H(bVarM);
                    } else if (context.m(aF)) {
                        bVarM = context.r0(bVarM);
                    }
                    int i11 = AbstractC2019d.f34875b[TypeCheckerState$LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()];
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else if (m(c2020e2, j, aN, bVarM)) {
                            boolValueOf = Boolean.TRUE;
                        }
                        kR2 = context.r(aF);
                        if (context.i0(kR2)) {
                            context.h(aF);
                            collectionZ2 = context.Z(kR2);
                            if (!(collectionZ2 instanceof Collection)) {
                                it3 = collectionZ2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z15 = true;
                                        break;
                                    }
                                    if (!m(c2020e2, j, aN, (Pc.b) it3.next())) {
                                        z15 = false;
                                        break;
                                    }
                                }
                            } else {
                                it3 = collectionZ2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z15 = true;
                                        break;
                                    }
                                    if (!m(c2020e2, j, aN, (Pc.b) it3.next())) {
                                        z15 = false;
                                        break;
                                    }
                                }
                            }
                            boolValueOf = Boolean.valueOf(z15);
                        } else {
                            kR3 = context.r(aN);
                            if (aN instanceof Pc.a) {
                                qJ = j(context, aF, aN);
                                if (qJ == null) {
                                    boolValueOf = null;
                                } else {
                                    boolValueOf = null;
                                }
                            } else {
                                if (context.i0(kR3)) {
                                    collectionZ = context.Z(kR3);
                                    if (collectionZ instanceof Collection) {
                                        it2 = collectionZ.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                qJ = j(context, aF, aN);
                                                if (qJ == null) {
                                                }
                                            } else if (!(((Pc.b) it2.next()) instanceof Pc.a)) {
                                            }
                                        }
                                    } else {
                                        it2 = collectionZ.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                qJ = j(context, aF, aN);
                                                if (qJ == null) {
                                                }
                                            } else if (!(((Pc.b) it2.next()) instanceof Pc.a)) {
                                            }
                                        }
                                    }
                                }
                                boolValueOf = null;
                            }
                        }
                    } else {
                        boolValueOf = Boolean.valueOf(m(c2020e2, j, aN, bVarM));
                    }
                }
            } else if (j.f34830a) {
                boolValueOf = Boolean.TRUE;
            } else if (!context.h(aN) || context.h(aF)) {
                A a2 = context.m0(aN, false);
                A b10 = context.m0(aF, false);
                kotlin.jvm.internal.h.g(context, "context");
                kotlin.jvm.internal.h.g(a2, "a");
                kotlin.jvm.internal.h.g(b10, "b");
                boolValueOf = Boolean.valueOf(AbstractC2018c.y(context, a2, b10));
            } else {
                boolValueOf = Boolean.FALSE;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            Pc.c cVarN = context.n(wC);
            A aF2 = context.f(wC2);
            I i12 = I.c;
            I i13 = I.f34827b;
            int i14 = 1000;
            if (!context.h(aF2) && !context.m(cVarN) && !context.b(cVarN) && ((!(cVarN instanceof Pc.a) || !context.x((Pc.a) cVarN)) && !AbstractC2018c.g(j, cVarN, i13))) {
                if (context.m(aF2) || AbstractC2018c.g(j, aF2, I.f34828d) || context.u(cVarN)) {
                    return false;
                }
                K end = context.r(aF2);
                kotlin.jvm.internal.h.g(end, "end");
                if (!AbstractC2018c.i(j, cVarN, end)) {
                    j.b();
                    ArrayDeque arrayDeque2 = j.f34835g;
                    kotlin.jvm.internal.h.d(arrayDeque2);
                    Vc.h hVar2 = j.f34836h;
                    kotlin.jvm.internal.h.d(hVar2);
                    arrayDeque2.push(cVarN);
                    loop0: while (true) {
                        if (arrayDeque2.isEmpty()) {
                            j.a();
                            return false;
                        }
                        if (hVar2.size() > i14) {
                            throw new IllegalStateException(("Too many supertypes for type: " + cVarN + ". Supertypes = " + kotlin.collections.s.I0(hVar2, null, null, null, null, 63)).toString());
                        }
                        Pc.c cVar2 = (Pc.c) arrayDeque2.pop();
                        kotlin.jvm.internal.h.d(cVar2);
                        if (hVar2.add(cVar2)) {
                            I i15 = context.h(cVar2) ? i12 : i13;
                            if (i15.equals(i12)) {
                                i15 = null;
                            }
                            if (i15 == null) {
                                continue;
                            } else {
                                Iterator it4 = context.Z(context.r(cVar2)).iterator();
                                while (it4.hasNext()) {
                                    Pc.c cVarC2 = i15.C(j, (Pc.b) it4.next());
                                    if (AbstractC2018c.i(j, cVarC2, end)) {
                                        j.a();
                                        break loop0;
                                    }
                                    arrayDeque2.add(cVarC2);
                                    i14 = 1000;
                                }
                            }
                        }
                    }
                }
            }
            A aN2 = context.n(cVarN);
            A aF3 = context.f(aF2);
            if (!context.k(aN2) && !context.k(aF3)) {
                bool = null;
            } else if (b(context, aN2) && b(context, aF3)) {
                bool = Boolean.TRUE;
            } else if (context.k(aN2)) {
                if (c(context, j, aN2, aF3, false)) {
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                }
            } else if (context.k(aF3)) {
                K kR4 = context.r(aN2);
                if (kR4 instanceof C2036v) {
                    Collection collectionZ3 = context.Z(kR4);
                    if (!(collectionZ3 instanceof Collection) || !collectionZ3.isEmpty()) {
                        Iterator it5 = collectionZ3.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                A aZ2 = context.z((Pc.b) it5.next());
                                if (aZ2 == null || !context.k(aZ2)) {
                                }
                            } else if (!c(context, j, aF3, aN2, true)) {
                                bool = null;
                            }
                        }
                    } else if (!c(context, j, aF3, aN2, true)) {
                        bool = null;
                    }
                } else if (!c(context, j, aF3, aN2, true)) {
                    bool = null;
                }
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            K superConstructor = context.r(aF2);
            if ((!context.a(context.r(cVarN), superConstructor) || context.L(superConstructor) != 0) && !context.K(context.r(aF2))) {
                kotlin.jvm.internal.h.g(superConstructor, "superConstructor");
                if (!context.u(cVarN)) {
                    if (context.d0(superConstructor) || context.A(superConstructor)) {
                        Vc.g<Pc.c> gVar = new Vc.g();
                        j.b();
                        ArrayDeque arrayDeque3 = j.f34835g;
                        kotlin.jvm.internal.h.d(arrayDeque3);
                        Vc.h hVar3 = j.f34836h;
                        kotlin.jvm.internal.h.d(hVar3);
                        arrayDeque3.push(cVarN);
                        while (!arrayDeque3.isEmpty()) {
                            if (hVar3.size() > 1000) {
                                throw new IllegalStateException(("Too many supertypes for type: " + cVarN + ". Supertypes = " + kotlin.collections.s.I0(hVar3, null, null, null, null, 63)).toString());
                            }
                            Pc.c cVar3 = (Pc.c) arrayDeque3.pop();
                            kotlin.jvm.internal.h.d(cVar3);
                            if (hVar3.add(cVar3)) {
                                if (context.u(cVar3)) {
                                    gVar.add(cVar3);
                                    i3 = i12;
                                } else {
                                    i3 = i13;
                                }
                                if (i3.equals(i12)) {
                                    i3 = null;
                                }
                                if (i3 != null) {
                                    Iterator it6 = context.Z(context.r(cVar3)).iterator();
                                    while (it6.hasNext()) {
                                        arrayDeque3.add(i3.C(j, (Pc.b) it6.next()));
                                        z17 = z17;
                                    }
                                }
                            }
                        }
                        z10 = z17;
                        j.a();
                        ArrayList arrayList2 = new ArrayList();
                        for (Pc.c cVar4 : gVar) {
                            kotlin.jvm.internal.h.d(cVar4);
                            kotlin.collections.y.l0(e(j, cVar4, superConstructor), arrayList2);
                        }
                        listD = arrayList2;
                    } else {
                        listD = d(j, cVarN, superConstructor);
                    }
                    listD.size();
                    arrayList = new ArrayList(kotlin.collections.u.h0(listD));
                    for (Pc.c cVar5 : listD) {
                        aZ = context.z(j.c(cVar5));
                        if (aZ == null) {
                            cVar5 = aZ;
                        }
                        arrayList.add(cVar5);
                    }
                    size = arrayList.size();
                    if (size != 0) {
                        kR = context.r(cVarN);
                        if (context.d0(kR)) {
                            return context.T(kR);
                        }
                        if (context.T(context.r(cVarN))) {
                            return true;
                        }
                        j.b();
                        arrayDeque = j.f34835g;
                        kotlin.jvm.internal.h.d(arrayDeque);
                        hVar = j.f34836h;
                        kotlin.jvm.internal.h.d(hVar);
                        arrayDeque.push(cVarN);
                        while (!arrayDeque.isEmpty()) {
                            if (hVar.size() <= 1000) {
                                throw new IllegalStateException(("Too many supertypes for type: " + cVarN + ". Supertypes = " + kotlin.collections.s.I0(hVar, null, null, null, null, 63)).toString());
                            }
                            cVar = (Pc.c) arrayDeque.pop();
                            kotlin.jvm.internal.h.d(cVar);
                            if (!hVar.add(cVar)) {
                                if (context.u(cVar)) {
                                    i10 = i12;
                                } else {
                                    i10 = i13;
                                }
                                if (i10.equals(i12)) {
                                    i10 = null;
                                }
                                if (i10 == null) {
                                    continue;
                                } else {
                                    it = context.Z(context.r(cVar)).iterator();
                                    while (it.hasNext()) {
                                        cVarC = i10.C(j, (Pc.b) it.next());
                                        if (context.T(context.r(cVarC))) {
                                            j.a();
                                            return true;
                                        }
                                        arrayDeque.add(cVarC);
                                    }
                                }
                            }
                        }
                        j.a();
                        return z10;
                    }
                    if (size != 1) {
                        return l(j, context.v((Pc.c) kotlin.collections.s.B0(arrayList)), aF2);
                    }
                    argumentList = new ArgumentList(context.L(superConstructor));
                    iL = context.L(superConstructor);
                    z11 = z10;
                    z12 = z11;
                    while (r10 < iL) {
                        if (z12 && context.b0(context.I(superConstructor, r10)) == TypeVariance.OUT) {
                            z13 = z10;
                        } else {
                            z13 = z16;
                        }
                        if (z13) {
                            z14 = z16;
                        } else {
                            ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(arrayList));
                            for (Pc.c cVar6 : arrayList) {
                                eVarG = context.G(cVar6, r10);
                                if (eVarG != null) {
                                    boolean z18 = z16;
                                    if (context.q(eVarG) != TypeVariance.INV) {
                                        eVarG = null;
                                    }
                                    if (eVarG == null && (wS = context.S(eVarG)) != null) {
                                        arrayList3.add(wS);
                                        z16 = z18;
                                    }
                                }
                                throw new IllegalStateException(("Incorrect type: " + cVar6 + ", subType: " + cVarN + ", superType: " + aF2).toString());
                            }
                            z14 = z16;
                            argumentList.add(context.P(context.y(arrayList3)));
                        }
                        z16 = z14;
                        r10++;
                        z12 = z13;
                    }
                    r10 = z11;
                    boolean z19 = z16;
                    if (z12 && l(j, argumentList, aF2)) {
                        return z19;
                    }
                    zL = z10;
                    for (Pc.c cVar7 : arrayList) {
                        if (zL) {
                            zL = l(j, context.v(cVar7), aF2);
                        }
                    }
                    return zL;
                }
                listD = e(j, cVarN, superConstructor);
                z10 = false;
                listD.size();
                arrayList = new ArrayList(kotlin.collections.u.h0(listD));
                while (r9.hasNext()) {
                    aZ = context.z(j.c(cVar5));
                    if (aZ == null) {
                        cVar5 = aZ;
                    }
                    arrayList.add(cVar5);
                }
                size = arrayList.size();
                if (size != 0) {
                    kR = context.r(cVarN);
                    if (context.d0(kR)) {
                        return context.T(kR);
                    }
                    if (context.T(context.r(cVarN))) {
                        return true;
                    }
                    j.b();
                    arrayDeque = j.f34835g;
                    kotlin.jvm.internal.h.d(arrayDeque);
                    hVar = j.f34836h;
                    kotlin.jvm.internal.h.d(hVar);
                    arrayDeque.push(cVarN);
                    while (!arrayDeque.isEmpty()) {
                        if (hVar.size() <= 1000) {
                            throw new IllegalStateException(("Too many supertypes for type: " + cVarN + ". Supertypes = " + kotlin.collections.s.I0(hVar, null, null, null, null, 63)).toString());
                        }
                        cVar = (Pc.c) arrayDeque.pop();
                        kotlin.jvm.internal.h.d(cVar);
                        if (!hVar.add(cVar)) {
                            if (context.u(cVar)) {
                                i10 = i12;
                            } else {
                                i10 = i13;
                            }
                            if (i10.equals(i12)) {
                                i10 = null;
                            }
                            if (i10 == null) {
                                continue;
                            } else {
                                it = context.Z(context.r(cVar)).iterator();
                                while (it.hasNext()) {
                                    cVarC = i10.C(j, (Pc.b) it.next());
                                    if (context.T(context.r(cVarC))) {
                                        j.a();
                                        return true;
                                    }
                                    arrayDeque.add(cVarC);
                                }
                            }
                        }
                    }
                    j.a();
                    return z10;
                }
                if (size != 1) {
                    return l(j, context.v((Pc.c) kotlin.collections.s.B0(arrayList)), aF2);
                }
                argumentList = new ArgumentList(context.L(superConstructor));
                iL = context.L(superConstructor);
                z11 = z10;
                z12 = z11;
                while (r10 < iL) {
                    if (z12) {
                        z13 = z16;
                    } else {
                        z13 = z16;
                    }
                    if (z13) {
                        ArrayList arrayList4 = new ArrayList(kotlin.collections.u.h0(arrayList));
                        while (r12.hasNext()) {
                            eVarG = context.G(cVar6, r10);
                            if (eVarG != null) {
                                boolean z110 = z16;
                                if (context.q(eVarG) != TypeVariance.INV) {
                                    eVarG = null;
                                }
                                if (eVarG == null) {
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + cVar6 + ", subType: " + cVarN + ", superType: " + aF2).toString());
                        }
                        z14 = z16;
                        argumentList.add(context.P(context.y(arrayList4)));
                    } else {
                        z14 = z16;
                    }
                    z16 = z14;
                    r10++;
                    z12 = z13;
                }
                r10 = z11;
                boolean z111 = z16;
                if (z12) {
                }
                zL = z10;
                while (r1.hasNext()) {
                    if (zL) {
                        zL = l(j, context.v(cVar7), aF2);
                    }
                }
                return zL;
            }
        }
        return true;
    }

    public static void n(kotlin.reflect.jvm.internal.impl.types.checker.b bVar, Pc.b bVar2, Pc.b bVar3) {
        Pc.b bVarZ = bVar.z(bVar2);
        if (bVarZ instanceof Pc.a) {
            Pc.a aVar = (Pc.a) bVarZ;
            if (!bVar.U(aVar) && bVar.n0(bVar.c(bVar.i(aVar))) && bVar.J(aVar) == CaptureStatus.FOR_SUBTYPING) {
                bVar.N(bVar3);
            }
        }
    }

    public static C2028m o(W type, boolean z10) {
        boolean zE;
        kotlin.jvm.internal.h.g(type, "type");
        if (type instanceof C2028m) {
            return (C2028m) type;
        }
        type.s();
        if ((type.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q) || (type instanceof kotlin.reflect.jvm.internal.impl.types.checker.i)) {
            InterfaceC1966g interfaceC1966gA = type.s().a();
            p201pc.N n6 = interfaceC1966gA instanceof p201pc.N ? (p201pc.N) interfaceC1966gA : null;
            zE = true;
            if (n6 == null || n6.f37217m) {
                zE = (z10 && (type.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q)) ? U.e(type) : true ^ AbstractC2018c.g(kotlin.reflect.jvm.internal.impl.types.checker.h.l(false, null, 24), AbstractC2018c.l(type), I.f34827b);
            }
        } else {
            zE = false;
        }
        if (!zE) {
            return null;
        }
        if (type instanceof AbstractC2032q) {
            AbstractC2032q abstractC2032q = (AbstractC2032q) type;
            kotlin.jvm.internal.h.b(abstractC2032q.f34890b.s(), abstractC2032q.c.s());
        }
        return new C2028m(AbstractC2018c.l(type).y(false), z10);
    }

    public void a(p177nc.g gVar, p177nc.g gVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = gVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((p177nc.b) it.next()).c());
        }
        Iterator it2 = gVar2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((p177nc.b) it2.next()).c());
        }
    }

    public P f(K typeConstructor, List arguments) {
        kotlin.jvm.internal.h.g(typeConstructor, "typeConstructor");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        List parameters = typeConstructor.getParameters();
        kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
        kotlin.reflect.jvm.internal.impl.descriptors.Q q3 = (kotlin.reflect.jvm.internal.impl.descriptors.Q) kotlin.collections.s.M0(parameters);
        if (q3 == null || !q3.Y()) {
            return new C2034t((kotlin.reflect.jvm.internal.impl.descriptors.Q[]) parameters.toArray(new kotlin.reflect.jvm.internal.impl.descriptors.Q[0]), (N[]) arguments.toArray(new N[0]), false);
        }
        List parameters2 = typeConstructor.getParameters();
        kotlin.jvm.internal.h.f(parameters2, "getParameters(...)");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(parameters2));
        Iterator it = parameters2.iterator();
        while (it.hasNext()) {
            arrayList.add(((kotlin.reflect.jvm.internal.impl.descriptors.Q) it.next()).x());
        }
        return new G(kotlin.collections.E.S(kotlin.collections.s.l1(arrayList, arguments)), 1);
    }

    public A h(kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar, H h10, boolean z10, int i3, boolean z11) {
        H hR;
        Variance variance = Variance.INVARIANT;
        kotlin.reflect.jvm.internal.impl.descriptors.P p3 = (kotlin.reflect.jvm.internal.impl.descriptors.P) iVar.f34682b;
        N nI = i(new F(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t) p3).I1(), variance), iVar, null, i3);
        AbstractC2037w abstractC2037wB = nI.b();
        kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
        A aB = AbstractC2018c.b(abstractC2037wB);
        if (AbstractC2018c.j(aB)) {
            return aB;
        }
        nI.a();
        a(aB.getAnnotations(), AbstractC2024i.a(h10));
        if (!AbstractC2018c.j(aB)) {
            if (AbstractC2018c.j(aB)) {
                hR = aB.r();
            } else {
                H other = aB.r();
                kotlin.reflect.jvm.internal.impl.load.java.z zVar = H.f34826b;
                kotlin.jvm.internal.h.g(other, "other");
                if (h10.isEmpty() && other.isEmpty()) {
                    hR = h10;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) zVar.f34331b).values();
                    kotlin.jvm.internal.h.f(collectionValues, "<get-values>(...)");
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        C2023h c2023h = (C2023h) h10.f4713a.get(iIntValue);
                        C2023h c2023h2 = (C2023h) other.f4713a.get(iIntValue);
                        if (c2023h != null) {
                            if (c2023h2 != null) {
                                c2023h = new C2023h(com.th3rdwave.safeareacontext.g.i(c2023h.f34881a, c2023h2.f34881a));
                            }
                            c2023h2 = c2023h;
                        } else if (c2023h2 == null) {
                            c2023h2 = null;
                        } else if (c2023h != null) {
                            c2023h2 = new C2023h(com.th3rdwave.safeareacontext.g.i(c2023h2.f34881a, c2023h.f34881a));
                        }
                        Vc.k.b(arrayList, c2023h2);
                    }
                    hR = kotlin.reflect.jvm.internal.impl.load.java.z.R(arrayList);
                }
            }
            aB = AbstractC2018c.q(aB, null, hR, 1);
        }
        A aI = U.i(aB, z10);
        if (!z11) {
            return aI;
        }
        C2172e c2172e = ((AbstractC2173f) p3).f37233i;
        kotlin.jvm.internal.h.f(c2172e, "getTypeConstructor(...)");
        return AbstractC2018c.E(aI, AbstractC2018c.u(Lc.m.f3262b, (List) iVar.c, h10, c2172e, z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public N i(N n6, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar, kotlin.reflect.jvm.internal.impl.descriptors.Q q3, int i3) {
        Variance varianceF;
        Variance variance;
        Variance variance2;
        InterfaceC1969j interfaceC1969j = (kotlin.reflect.jvm.internal.impl.descriptors.P) iVar.f34682b;
        if (i3 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + ((AbstractC2180m) interfaceC1969j).getName());
        }
        if (n6.c()) {
            kotlin.jvm.internal.h.d(q3);
            return U.j(q3);
        }
        AbstractC2037w abstractC2037wB = n6.b();
        kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
        K constructor = abstractC2037wB.s();
        kotlin.jvm.internal.h.g(constructor, "constructor");
        InterfaceC1966g interfaceC1966gA = constructor.a();
        N n8 = interfaceC1966gA instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q ? (N) ((Map) iVar.f34683d).get(interfaceC1966gA) : null;
        if (n8 == null) {
            A aB = AbstractC2018c.b(n6.b().w());
            if (!AbstractC2018c.j(aB) && U.c(aB, Qc.a.c, null)) {
                K kS = aB.s();
                InterfaceC1966g interfaceC1966gA2 = kS.a();
                kS.getParameters().size();
                aB.p().size();
                if (!(interfaceC1966gA2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q)) {
                    int i10 = 0;
                    if (!(interfaceC1966gA2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.P)) {
                        A aP = p(aB, iVar, i3);
                        S.d(aP);
                        for (Object obj : aP.p()) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                kotlin.collections.t.g0();
                                throw null;
                            }
                            N n10 = (N) obj;
                            if (!n10.c()) {
                                AbstractC2037w abstractC2037wB2 = n10.b();
                                kotlin.jvm.internal.h.f(abstractC2037wB2, "getType(...)");
                                if (!U.c(abstractC2037wB2, Qc.a.f4321b, null)) {
                                }
                            }
                            i10 = i11;
                        }
                        return new F(aP, n6.a());
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.P p3 = (kotlin.reflect.jvm.internal.impl.descriptors.P) interfaceC1966gA2;
                    if (iVar.k(p3)) {
                        return new F(Oc.i.c(ErrorTypeKind.RECURSIVE_TYPE_ALIAS, ((AbstractC2180m) p3).getName().f34452a), Variance.INVARIANT);
                    }
                    List listP = aB.p();
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listP));
                    for (Object obj2 : listP) {
                        int i12 = i10 + 1;
                        if (i10 < 0) {
                            kotlin.collections.t.g0();
                            throw null;
                        }
                        arrayList.add(i((N) obj2, iVar, (kotlin.reflect.jvm.internal.impl.descriptors.Q) kS.getParameters().get(i10), i3 + 1));
                        i10 = i12;
                    }
                    List parameters = ((AbstractC2173f) p3).f37233i.getParameters();
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(parameters));
                    Iterator it = parameters.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((kotlin.reflect.jvm.internal.impl.descriptors.Q) it.next()).a());
                    }
                    return new F(AbstractC2018c.E(h(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(iVar, p3, arrayList, kotlin.collections.E.S(kotlin.collections.s.l1(arrayList2, arrayList))), aB.r(), aB.t(), i3 + 1, false), p(aB, iVar, i3)), n6.a());
                }
            }
            return n6;
        }
        if (n8.c()) {
            kotlin.jvm.internal.h.d(q3);
            return U.j(q3);
        }
        W w = n8.b().w();
        Variance varianceA = n8.a();
        kotlin.jvm.internal.h.f(varianceA, "getProjectionKind(...)");
        Variance varianceA2 = n6.a();
        kotlin.jvm.internal.h.f(varianceA2, "getProjectionKind(...)");
        if (varianceA2 != varianceA && varianceA2 != (variance2 = Variance.INVARIANT) && varianceA == variance2) {
            varianceA = varianceA2;
        }
        if (q3 == null || (varianceF = q3.F()) == null) {
            varianceF = Variance.INVARIANT;
        }
        if (varianceF != varianceA && varianceF != (variance = Variance.INVARIANT) && varianceA == variance) {
            varianceA = variance;
        }
        a(abstractC2037wB.getAnnotations(), w.getAnnotations());
        A aI = U.i(AbstractC2018c.b(w), abstractC2037wB.t());
        H hR = abstractC2037wB.r();
        if (!AbstractC2018c.j(aI)) {
            if (AbstractC2018c.j(aI)) {
                hR = aI.r();
            } else {
                H other = aI.r();
                hR.getClass();
                kotlin.reflect.jvm.internal.impl.load.java.z zVar = H.f34826b;
                kotlin.jvm.internal.h.g(other, "other");
                if (!hR.isEmpty() || !other.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) zVar.f34331b).values();
                    kotlin.jvm.internal.h.f(collectionValues, "<get-values>(...)");
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = ((Number) it2.next()).intValue();
                        C2023h c2023h = (C2023h) hR.f4713a.get(iIntValue);
                        C2023h c2023h2 = (C2023h) other.f4713a.get(iIntValue);
                        if (c2023h != null) {
                            if (c2023h2 != null) {
                                c2023h = new C2023h(com.th3rdwave.safeareacontext.g.i(c2023h.f34881a, c2023h2.f34881a));
                            }
                            c2023h2 = c2023h;
                        } else if (c2023h2 == null) {
                            c2023h2 = null;
                        } else if (c2023h != null) {
                            c2023h2 = new C2023h(com.th3rdwave.safeareacontext.g.i(c2023h2.f34881a, c2023h.f34881a));
                        }
                        Vc.k.b(arrayList3, c2023h2);
                    }
                    hR = kotlin.reflect.jvm.internal.impl.load.java.z.R(arrayList3);
                }
            }
            aI = AbstractC2018c.q(aI, null, hR, 1);
        }
        return new F(aI, varianceA);
    }

    public A p(A a2, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar, int i3) {
        K kS = a2.s();
        List listP = a2.p();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listP));
        int i10 = 0;
        for (Object obj : listP) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            N n6 = (N) obj;
            N nI = i(n6, iVar, (kotlin.reflect.jvm.internal.impl.descriptors.Q) kS.getParameters().get(i10), i3 + 1);
            if (!nI.c()) {
                nI = new F(U.h(nI.b(), n6.b().t()), nI.a());
            }
            arrayList.add(nI);
            i10 = i11;
        }
        return AbstractC2018c.q(a2, arrayList, null, 2);
    }
}
