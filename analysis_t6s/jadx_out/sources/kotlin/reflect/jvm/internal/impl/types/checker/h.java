package kotlin.reflect.jvm.internal.impl.types.checker;

import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.C1978t;
import kotlin.reflect.jvm.internal.impl.descriptors.C1981w;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2028m;
import kotlin.reflect.jvm.internal.impl.types.C2036v;
import kotlin.reflect.jvm.internal.impl.types.D;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.J;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1981w f34854a = new C1981w("KotlinTypeRefiner", 0);

    public static boolean A(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            return ((K) receiver).b();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean B(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof AbstractC2037w) {
            return AbstractC2018c.j((AbstractC2037w) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean C(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            InterfaceC1966g interfaceC1966gA = ((K) receiver).a();
            InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
            return (interfaceC1964e != null ? interfaceC1964e.a0() : null) instanceof C1978t;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean D(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            return receiver instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.p;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean E(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            return receiver instanceof C2036v;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean F(Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            return ((A) receiver).t();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean G(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            return p152lc.i.G((K) receiver, p152lc.n.f35726b);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean H(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof AbstractC2037w) {
            return U.e((AbstractC2037w) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean I(Pc.c cVar) {
        if (cVar instanceof AbstractC2037w) {
            return p152lc.i.E((AbstractC2037w) cVar);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(cVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, cVar.getClass(), sb2).toString());
    }

    public static boolean J(Pc.a aVar) {
        if (aVar instanceof i) {
            return ((i) aVar).f34859g;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(aVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, aVar.getClass(), sb2).toString());
    }

    public static boolean K(Pc.e receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof N) {
            return ((N) receiver).c();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void L(Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void M(Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static A N(AbstractC2032q abstractC2032q) {
        if (abstractC2032q instanceof AbstractC2032q) {
            return abstractC2032q.f34890b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(abstractC2032q);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, abstractC2032q.getClass(), sb2).toString());
    }

    public static W O(Pc.a aVar) {
        if (aVar instanceof i) {
            return ((i) aVar).f34856d;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(aVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, aVar.getClass(), sb2).toString());
    }

    public static W P(Pc.b bVar) {
        if (bVar instanceof W) {
            return AbstractC2018c.m((W) bVar, false);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(bVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, bVar.getClass(), sb2).toString());
    }

    public static A Q(C2028m c2028m) {
        if (c2028m instanceof C2028m) {
            return c2028m.f34887b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(c2028m);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, c2028m.getClass(), sb2).toString());
    }

    public static int R(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            return ((K) receiver).getParameters().size();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static Collection S(b bVar, Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        K kR = bVar.r(receiver);
        if (kR instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.p) {
            return ((kotlin.reflect.jvm.internal.impl.resolve.constants.p) kR).f34634a;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static N T(Hc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof k) {
            return ((k) receiver).f34862a;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a U(b bVar, Pc.c cVar) {
        if (cVar instanceof A) {
            AbstractC2037w abstractC2037w = (AbstractC2037w) cVar;
            return new a(bVar, new S(L.f34837b.f(abstractC2037w.s(), abstractC2037w.p())));
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(cVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, cVar.getClass(), sb2).toString());
    }

    public static Collection V(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            Collection collectionR = ((K) receiver).r();
            kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
            return collectionR;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static K W(Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            return ((A) receiver).s();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static k X(Pc.a receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof i) {
            return ((i) receiver).c;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static A Y(AbstractC2032q abstractC2032q) {
        if (abstractC2032q instanceof AbstractC2032q) {
            return abstractC2032q.c;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(abstractC2032q);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, abstractC2032q.getClass(), sb2).toString());
    }

    public static Pc.b Z(b bVar, Pc.b bVar2) {
        if (bVar2 instanceof Pc.c) {
            return bVar.m0((Pc.c) bVar2, true);
        }
        if (!(bVar2 instanceof AbstractC2032q)) {
            throw new IllegalStateException("sealed");
        }
        AbstractC2032q abstractC2032q = (AbstractC2032q) bVar2;
        return bVar.W(bVar.m0(bVar.o0(abstractC2032q), true), bVar.m0(bVar.a0(abstractC2032q), true));
    }

    public static /* synthetic */ void a(int i3) {
        Object[] objArr = new Object[3];
        switch (i3) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = az.av;
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i3) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static A a0(Pc.c receiver, boolean z10) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            return ((A) receiver).y(z10);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean b(Pc.f c10, Pc.f c11) {
        kotlin.jvm.internal.h.g(c10, "c1");
        kotlin.jvm.internal.h.g(c11, "c2");
        if (!(c10 instanceof K)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(c10);
            sb2.append(", ");
            throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, c10.getClass(), sb2).toString());
        }
        if (c11 instanceof K) {
            return c10.equals(c11);
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(c11);
        sb3.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, c11.getClass(), sb3).toString());
    }

    public static int c(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof AbstractC2037w) {
            return ((AbstractC2037w) receiver).p().size();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static Pc.d d(Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            return (Pc.d) receiver;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static Pc.a e(b bVar, Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            if (receiver instanceof D) {
                return bVar.d(((D) receiver).f34821b);
            }
            if (receiver instanceof i) {
                return (i) receiver;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static C2028m f(Pc.c receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof A) {
            if (receiver instanceof C2028m) {
                return (C2028m) receiver;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static AbstractC2032q g(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof AbstractC2037w) {
            W w = ((AbstractC2037w) receiver).w();
            if (w instanceof AbstractC2032q) {
                return (AbstractC2032q) w;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static A h(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof AbstractC2037w) {
            W w = ((AbstractC2037w) receiver).w();
            if (w instanceof A) {
                return (A) w;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static F i(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof AbstractC2037w) {
            return kotlin.reflect.full.a.g((AbstractC2037w) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static A j(Pc.c cVar, CaptureStatus status) {
        List listP;
        ArrayList arrayList;
        e eVar;
        CaptureStatus captureStatus;
        kotlin.jvm.internal.h.g(status, "status");
        if (!(cVar instanceof A)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(cVar);
            sb2.append(", ");
            throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, cVar.getClass(), sb2).toString());
        }
        A a2 = (A) cVar;
        j jVar = null;
        if (a2.p().size() == a2.s().getParameters().size() && ((listP = a2.p()) == null || !listP.isEmpty())) {
            Iterator it = listP.iterator();
            while (it.hasNext()) {
                if (((N) it.next()).a() != Variance.INVARIANT) {
                    List parameters = a2.s().getParameters();
                    kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
                    ArrayList<Pair> arrayListL1 = s.l1(listP, parameters);
                    arrayList = new ArrayList(u.h0(arrayListL1));
                    for (Pair pair : arrayListL1) {
                        N nG = (N) pair.component1();
                        Q q3 = (Q) pair.component2();
                        if (nG.a() == Variance.INVARIANT) {
                            captureStatus = status;
                        } else {
                            W w = (nG.c() || nG.a() != Variance.IN_VARIANCE) ? null : nG.b().w();
                            kotlin.jvm.internal.h.d(q3);
                            captureStatus = status;
                            nG = kotlin.reflect.full.a.g(new i(captureStatus, new k(nG, jVar, q3, 6), w, (H) null, false, 56));
                        }
                        arrayList.add(nG);
                        status = captureStatus;
                    }
                    S s10 = new S(L.f34837b.f(a2.s(), arrayList));
                    int size = listP.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        N n6 = (N) listP.get(i3);
                        N n8 = (N) arrayList.get(i3);
                        if (n6.a() != Variance.INVARIANT) {
                            List upperBounds = ((Q) a2.s().getParameters().get(i3)).getUpperBounds();
                            kotlin.jvm.internal.h.f(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (true) {
                                boolean zHasNext = it2.hasNext();
                                eVar = e.f34852a;
                                if (!zHasNext) {
                                    break;
                                }
                                arrayList2.add(eVar.G(s10.g((AbstractC2037w) it2.next(), Variance.INVARIANT).w()));
                            }
                            if (!n6.c() && n6.a() == Variance.OUT_VARIANCE) {
                                arrayList2.add(eVar.G(n6.b().w()));
                            }
                            AbstractC2037w abstractC2037wB = n8.b();
                            kotlin.jvm.internal.h.e(abstractC2037wB, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            k kVar = ((i) abstractC2037wB).c;
                            kVar.getClass();
                            kVar.f34863b = new j(1, arrayList2);
                        }
                    }
                }
            }
            arrayList = null;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return AbstractC2018c.t(arrayList, a2.r(), a2.s(), a2.t());
        }
        return null;
    }

    public static CaptureStatus k(Pc.a aVar) {
        if (aVar instanceof i) {
            return ((i) aVar).f34855b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(aVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, aVar.getClass(), sb2).toString());
    }

    public static J l(boolean z10, e eVar, int i3) {
        if ((i3 & 8) != 0) {
            eVar = e.f34852a;
        }
        return new J(z10, true, o.f34870a, eVar, f.f34853a);
    }

    public static W m(b bVar, Pc.c lowerBound, Pc.c upperBound) {
        kotlin.jvm.internal.h.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.h.g(upperBound, "upperBound");
        if (!(lowerBound instanceof A)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(bVar);
            sb2.append(", ");
            throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, bVar.getClass(), sb2).toString());
        }
        if (upperBound instanceof A) {
            return AbstractC2018c.e((A) lowerBound, (A) upperBound);
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(bVar);
        sb3.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, bVar.getClass(), sb3).toString());
    }

    public static final String n(K k) {
        StringBuilder sb2 = new StringBuilder();
        o(sb2, "type: " + k);
        o(sb2, "hashCode: " + k.hashCode());
        o(sb2, "javaClass: " + k.getClass().getCanonicalName());
        for (InterfaceC1969j interfaceC1969jA = k.a(); interfaceC1969jA != null; interfaceC1969jA = interfaceC1969jA.g()) {
            o(sb2, "fqName: ".concat(kotlin.reflect.jvm.internal.impl.renderer.i.c.v(interfaceC1969jA)));
            o(sb2, "javaClass: " + interfaceC1969jA.getClass().getCanonicalName());
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static final void o(StringBuilder sb2, String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
    }

    public static Pc.e p(Pc.b receiver, int i3) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof AbstractC2037w) {
            return (Pc.e) ((AbstractC2037w) receiver).p().get(i3);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static Q q(Pc.f receiver, int i3) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            Object obj = ((K) receiver).getParameters().get(i3);
            kotlin.jvm.internal.h.f(obj, "get(...)");
            return (Q) obj;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static W r(Pc.e receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof N) {
            return ((N) receiver).b().w();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static Q s(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            InterfaceC1966g interfaceC1966gA = ((K) receiver).a();
            if (interfaceC1966gA instanceof Q) {
                return (Q) interfaceC1966gA;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static TypeVariance t(Pc.e receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof N) {
            Variance varianceA = ((N) receiver).a();
            kotlin.jvm.internal.h.f(varianceA, "getProjectionKind(...)");
            return com.th3rdwave.safeareacontext.g.o(varianceA);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean u(Pc.b receiver, kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        kotlin.jvm.internal.h.g(fqName, "fqName");
        if (receiver instanceof AbstractC2037w) {
            return ((AbstractC2037w) receiver).getAnnotations().m(fqName);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean v(Q q3, Pc.f fVar) {
        if (fVar == null ? true : fVar instanceof K) {
            return kotlin.reflect.full.a.E(q3, (K) fVar, 4);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(q3);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, q3.getClass(), sb2).toString());
    }

    public static boolean w(Pc.c a2, Pc.c b10) {
        kotlin.jvm.internal.h.g(a2, "a");
        kotlin.jvm.internal.h.g(b10, "b");
        if (!(a2 instanceof A)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(a2);
            sb2.append(", ");
            throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, a2.getClass(), sb2).toString());
        }
        if (b10 instanceof A) {
            return ((A) a2).p() == ((A) b10).p();
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(b10);
        sb3.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, b10.getClass(), sb3).toString());
    }

    public static boolean x(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            return p152lc.i.G((K) receiver, p152lc.n.f35724a);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean y(Pc.f receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        if (receiver instanceof K) {
            return ((K) receiver).a() instanceof InterfaceC1964e;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, receiver.getClass(), sb2).toString());
    }

    public static boolean z(Pc.f fVar) {
        if (fVar instanceof K) {
            InterfaceC1966g interfaceC1966gA = ((K) fVar).a();
            InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
            return (interfaceC1964e == null || interfaceC1964e.o() != Modality.FINAL || interfaceC1964e.getKind() == ClassKind.ENUM_CLASS || interfaceC1964e.getKind() == ClassKind.ENUM_ENTRY || interfaceC1964e.getKind() == ClassKind.ANNOTATION_CLASS) ? false : true;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(fVar);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC1141j.s(kotlin.jvm.internal.k.f33897a, fVar.getClass(), sb2).toString());
    }
}
