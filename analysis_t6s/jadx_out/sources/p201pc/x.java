package p201pc;

import Gc.e;
import Lc.n;
import Lc.s;
import Pc.c;
import com.swmansion.rnscreens.Y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.u;
import kotlin.reflect.full.a;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.C1978t;
import kotlin.reflect.jvm.internal.impl.descriptors.C1983y;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2023h;
import kotlin.reflect.jvm.internal.impl.types.C2025j;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f37309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f37310b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f37311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f37312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2025j f37313f;

    public x(y yVar, S s10) {
        this.f37309a = yVar;
        this.f37310b = s10;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    public static /* synthetic */ void k(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 8 || i3 == 10 || i3 == 13 || i3 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 8 || i3 == 10 || i3 == 13 || i3 == 23) ? 3 : 2];
        if (i3 == 2) {
            objArr[0] = "typeArguments";
        } else if (i3 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i3 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i3 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i3 == 8) {
            objArr[0] = "typeArguments";
        } else if (i3 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i3 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i3 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i3) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 8 || i3 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i3 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i3 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 5 && i3 != 6 && i3 != 8 && i3 != 10 && i3 != 13 && i3 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection E() {
        Collection collectionE = this.f37309a.E();
        if (collectionE != null) {
            return collectionE;
        }
        k(31);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final C2176i K() {
        return this.f37309a.K();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean Q0() {
        return this.f37309a.Q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final u S0() {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final n Z() {
        n nVarZ = this.f37309a.Z();
        if (nVarZ != null) {
            return nVarZ;
        }
        k(28);
        throw null;
    }

    @Override // p201pc.y, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1964e a() {
        InterfaceC1964e interfaceC1964eA = this.f37309a.a();
        if (interfaceC1964eA != null) {
            return interfaceC1964eA;
        }
        k(21);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final kotlin.reflect.jvm.internal.impl.descriptors.S a0() {
        kotlin.reflect.jvm.internal.impl.descriptors.S sA0 = this.f37309a.a0();
        if (sA0 == null) {
            return null;
        }
        boolean z10 = sA0 instanceof C1978t;
        S s10 = this.f37310b;
        if (z10) {
            C1978t c1978t = (C1978t) sA0;
            h hVar = c1978t.f34129a;
            A a2 = (A) c1978t.f34130b;
            if (a2 != null && !s10.f34843a.e()) {
                a2 = (A) m().i(a2, Variance.INVARIANT);
            }
            return new C1978t(hVar, a2);
        }
        if (!(sA0 instanceof C1983y)) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList<Pair> arrayList = ((C1983y) sA0).f34133a;
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        for (Pair pair : arrayList) {
            h hVar2 = (h) pair.component1();
            A a10 = (A) ((c) pair.component2());
            if (a10 != null && !s10.f34843a.e()) {
                a10 = (A) m().i(a10, Variance.INVARIANT);
            }
            arrayList2.add(new Pair(hVar2, a10));
        }
        return new C1983y(arrayList2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        return M.f34062q1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final n b0() {
        kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.i(e.d(this.f37309a));
        return j(f.f34853a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    public final InterfaceC1970k c(S s10) {
        if (s10 != null) {
            return s10.f34843a.e() ? this : new x(this, S.e(s10.f(), m().f()));
        }
        k(23);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return this.f37309a.c0();
    }

    @Override // p201pc.y
    public final n d(P p3, g gVar) {
        n nVarD = this.f37309a.d(p3, gVar);
        if (!this.f37310b.f34843a.e()) {
            return new s(nVarD, m());
        }
        if (nVarD != null) {
            return nVarD;
        }
        k(7);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final List d0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        k(17);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final boolean e() {
        return this.f37309a.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        InterfaceC1969j interfaceC1969jG = this.f37309a.g();
        if (interfaceC1969jG != null) {
            return interfaceC1969jG;
        }
        k(22);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean g0() {
        return this.f37309a.g0();
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        p177nc.g annotations = this.f37309a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        k(19);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final ClassKind getKind() {
        ClassKind kind = this.f37309a.getKind();
        if (kind != null) {
            return kind;
        }
        k(25);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final h getName() {
        h name = this.f37309a.getName();
        if (name != null) {
            return name;
        }
        k(20);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m visibility = this.f37309a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        k(27);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return this.f37309a.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean isInline() {
        return this.f37309a.isInline();
    }

    @Override // p201pc.y
    public final n j(g gVar) {
        n nVarJ = this.f37309a.j(gVar);
        if (!this.f37310b.f34843a.e()) {
            return new s(nVarJ, m());
        }
        if (nVarJ != null) {
            return nVarJ;
        }
        k(14);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final A l() {
        H hR;
        List listD = U.d(x().getParameters());
        p177nc.g annotations = getAnnotations();
        if (annotations.isEmpty()) {
            H.f34826b.getClass();
            hR = H.c;
        } else {
            z zVar = H.f34826b;
            List listH = a.H(new C2023h(annotations));
            zVar.getClass();
            hR = z.R(listH);
        }
        return AbstractC2018c.u(b0(), listD, hR, x(), false);
    }

    public final S m() {
        if (this.c == null) {
            S s10 = this.f37310b;
            if (s10.f34843a.e()) {
                this.c = s10;
            } else {
                List parameters = this.f37309a.x().getParameters();
                this.f37311d = new ArrayList(parameters.size());
                this.c = AbstractC2018c.z(parameters, s10.f(), this, this.f37311d);
                ArrayList arrayList = this.f37311d;
                kotlin.jvm.internal.h.g(arrayList, "<this>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!((Q) obj).Y()) {
                        arrayList2.add(obj);
                    }
                }
                this.f37312e = arrayList2;
            }
        }
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean m0() {
        return this.f37309a.m0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final List n() {
        m();
        ArrayList arrayList = this.f37312e;
        if (arrayList != null) {
            return arrayList;
        }
        k(30);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        Modality modalityO = this.f37309a.o();
        if (modalityO != null) {
            return modalityO;
        }
        k(26);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean q() {
        return this.f37309a.q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        return y6.m(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return this.f37309a.r0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final n t0() {
        n nVarT0 = this.f37309a.t0();
        if (nVarT0 != null) {
            return nVarT0;
        }
        k(15);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final K x() {
        K kX = this.f37309a.x();
        if (this.f37310b.f34843a.e()) {
            if (kX != null) {
                return kX;
            }
            k(0);
            throw null;
        }
        if (this.f37313f == null) {
            S sM = m();
            Collection collectionR = kX.r();
            ArrayList arrayList = new ArrayList(collectionR.size());
            Iterator it = collectionR.iterator();
            while (it.hasNext()) {
                arrayList.add(sM.i((AbstractC2037w) it.next(), Variance.INVARIANT));
            }
            this.f37313f = new C2025j(this, this.f37311d, arrayList, k.f34814e);
        }
        C2025j c2025j = this.f37313f;
        if (c2025j != null) {
            return c2025j;
        }
        k(1);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final n x0(P p3) {
        kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.i(e.d(this));
        return d(p3, f.f34853a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection z() {
        Collection<C2176i> collectionZ = this.f37309a.z();
        ArrayList arrayList = new ArrayList(collectionZ.size());
        for (C2176i c2176i : collectionZ) {
            C2176i c2176i2 = c2176i;
            c2176i2.getClass();
            s sVarM1 = c2176i2.M1(S.f34842b);
            sVarM1.f37261e = c2176i.F1();
            sVarM1.u(c2176i2.o());
            sVarM1.q(c2176i2.getVisibility());
            sVarM1.G(c2176i2.getKind());
            sVarM1.f37267m = false;
            arrayList.add(((C2176i) sVarM1.x.J1(sVarM1)).c(m()));
        }
        return arrayList;
    }
}
