package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p146l4.AbstractC2137a;
import p146l4.C2145i;
import p146l4.C2148l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20665b;
    public Serializable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f20666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f20668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f20669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f20670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f20671i;
    public Object j;
    public Object k;

    public M(C1152v c1152v, M3.b bVar, Handler handler) {
        this.f20668f = c1152v;
        this.j = new p146l4.I();
        this.c = new IdentityHashMap();
        this.f20666d = new HashMap();
        this.f20665b = new ArrayList();
        Q3.f fVar = new Q3.f(1);
        this.f20669g = fVar;
        Q3.f fVar2 = new Q3.f(0);
        this.f20670h = fVar2;
        this.f20667e = new HashMap();
        this.f20671i = new HashSet();
        if (bVar != null) {
            p146l4.t tVar = new p146l4.t();
            tVar.f35616a = handler;
            tVar.f35617b = bVar;
            fVar.c.add(tVar);
            Q3.e eVar = new Q3.e();
            eVar.f4199a = bVar;
            fVar2.c.add(eVar);
        }
    }

    public static /* synthetic */ void a(int i3) {
        String str = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 5 || i3 == 7 || i3 == 9 || i3 == 11 || i3 == 19 || i3 == 13 || i3 == 14 || i3 == 16 || i3 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 2 || i3 == 3 || i3 == 5 || i3 == 7 || i3 == 9 || i3 == 11 || i3 == 19 || i3 == 13 || i3 == 14 || i3 == 16 || i3 == 17) ? 2 : 3];
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i3 == 1) {
            objArr[1] = "setOwner";
        } else if (i3 == 2) {
            objArr[1] = "setOriginal";
        } else if (i3 == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i3 == 5) {
            objArr[1] = "setReturnType";
        } else if (i3 == 7) {
            objArr[1] = "setModality";
        } else if (i3 == 9) {
            objArr[1] = "setVisibility";
        } else if (i3 == 11) {
            objArr[1] = "setKind";
        } else if (i3 == 19) {
            objArr[1] = "setName";
        } else if (i3 == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i3 == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i3 == 16) {
            objArr[1] = "setSubstitution";
        } else if (i3 != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 5 && i3 != 7 && i3 != 9 && i3 != 11 && i3 != 19 && i3 != 13 && i3 != 14 && i3 != 16 && i3 != 17) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public i0 b(int i3, ArrayList arrayList, p146l4.I i10) {
        ArrayList arrayList2 = (ArrayList) this.f20665b;
        if (!arrayList.isEmpty()) {
            this.j = i10;
            for (int i11 = i3; i11 < arrayList.size() + i3; i11++) {
                L l3 = (L) arrayList.get(i11 - i3);
                if (i11 > 0) {
                    L l10 = (L) arrayList2.get(i11 - 1);
                    l3.f20662d = l10.f20660a.f35595n.f35574b.n() + l10.f20662d;
                    l3.f20663e = false;
                    l3.c.clear();
                } else {
                    l3.f20662d = 0;
                    l3.f20663e = false;
                    l3.c.clear();
                }
                int iN = l3.f20660a.f35595n.f35574b.n();
                for (int i12 = i11; i12 < arrayList2.size(); i12++) {
                    ((L) arrayList2.get(i12)).f20662d += iN;
                }
                arrayList2.add(i11, l3);
                ((HashMap) this.f20666d).put(l3.f20661b, l3);
                if (this.f20664a) {
                    g(l3);
                    if (((IdentityHashMap) this.c).isEmpty()) {
                        ((HashSet) this.f20671i).add(l3);
                    } else {
                        K k = (K) ((HashMap) this.f20667e).get(l3);
                        if (k != null) {
                            k.f20658a.b(k.f20659b);
                        }
                    }
                }
            }
        }
        return d();
    }

    public p201pc.G c() {
        p201pc.u uVar;
        p201pc.u uVar2;
        p201pc.H h10;
        p201pc.I i3;
        p051dc.a aVar;
        p201pc.u uVar3;
        p201pc.u uVar4;
        p201pc.G g3 = (p201pc.G) this.k;
        p201pc.G gI1 = g3.I1((InterfaceC1969j) this.f20665b, (Modality) this.c, (C1972m) this.f20666d, (kotlin.reflect.jvm.internal.impl.descriptors.J) this.f20667e, (CallableMemberDescriptor$Kind) this.f20668f, (kotlin.reflect.jvm.internal.impl.name.h) this.f20671i);
        List typeParameters = g3.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        kotlin.reflect.jvm.internal.impl.types.S sZ = AbstractC2018c.z(typeParameters, (kotlin.reflect.jvm.internal.impl.types.P) this.f20669g, gI1, arrayList);
        AbstractC2037w abstractC2037w = (AbstractC2037w) this.j;
        AbstractC2037w abstractC2037wI = sZ.i(abstractC2037w, Variance.OUT_VARIANCE);
        if (abstractC2037wI != null) {
            Variance variance = Variance.IN_VARIANCE;
            AbstractC2037w abstractC2037wI2 = sZ.i(abstractC2037w, variance);
            if (abstractC2037wI2 != null) {
                gI1.M1(abstractC2037wI2);
            }
            p201pc.u uVar5 = (p201pc.u) this.f20670h;
            if (uVar5 != null) {
                p201pc.u uVarC = uVar5.c(sZ);
                uVar = uVarC != null ? uVarC : null;
            }
            p201pc.u uVar6 = g3.f37204v;
            if (uVar6 != null) {
                AbstractC2037w abstractC2037wI3 = sZ.i(uVar6.getType(), variance);
                if (abstractC2037wI3 == null) {
                    uVar4 = null;
                } else {
                    uVar6.G1();
                    uVar4 = new p201pc.u(gI1, new Mc.b(gI1, abstractC2037wI3), uVar6.getAnnotations());
                }
                uVar2 = uVar4;
            } else {
                uVar2 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (p201pc.u uVar7 : g3.f37202t) {
                AbstractC2037w abstractC2037wI4 = sZ.i(uVar7.getType(), Variance.IN_VARIANCE);
                if (abstractC2037wI4 == null) {
                    uVar3 = null;
                } else {
                    kotlin.reflect.jvm.internal.impl.name.h hVarE1 = ((Mc.a) uVar7.G1()).E1();
                    uVar7.G1();
                    uVar3 = new p201pc.u(gI1, new Mc.a(gI1, abstractC2037wI4, hVarE1), uVar7.getAnnotations());
                }
                if (uVar3 != null) {
                    arrayList2.add(uVar3);
                }
            }
            gI1.N1(abstractC2037wI, arrayList, uVar, uVar2, arrayList2);
            p201pc.H h11 = g3.x;
            kotlin.reflect.jvm.internal.impl.descriptors.N n6 = kotlin.reflect.jvm.internal.impl.descriptors.M.f34062q1;
            if (h11 == null) {
                h10 = null;
            } else {
                p177nc.g annotations = h11.getAnnotations();
                Modality modality = (Modality) this.c;
                C1972m visibility = g3.x.getVisibility();
                if (((CallableMemberDescriptor$Kind) this.f20668f) == CallableMemberDescriptor$Kind.FAKE_OVERRIDE && AbstractC1973n.e(AbstractC1973n.f(visibility.f34070a.c()))) {
                    visibility = AbstractC1973n.f34078h;
                }
                C1972m c1972m = visibility;
                p201pc.H h12 = g3.x;
                boolean z10 = h12.f37184f;
                boolean z11 = h12.f37185g;
                boolean z12 = h12.j;
                CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = (CallableMemberDescriptor$Kind) this.f20668f;
                kotlin.reflect.jvm.internal.impl.descriptors.J j = (kotlin.reflect.jvm.internal.impl.descriptors.J) this.f20667e;
                h10 = new p201pc.H(gI1, annotations, modality, c1972m, z10, z11, z12, callableMemberDescriptor$Kind, j == null ? null : j.getGetter(), n6);
            }
            if (h10 != null) {
                p201pc.H h13 = g3.x;
                AbstractC2037w abstractC2037w2 = h13.f37207n;
                h10.f37189m = p201pc.G.J1(sZ, h13);
                h10.J1(abstractC2037w2 != null ? sZ.i(abstractC2037w2, Variance.OUT_VARIANCE) : null);
            }
            p201pc.I i10 = g3.f37205y;
            if (i10 == null) {
                i3 = null;
            } else {
                p177nc.g annotations2 = i10.getAnnotations();
                Modality modality2 = (Modality) this.c;
                C1972m visibility2 = g3.f37205y.getVisibility();
                if (((CallableMemberDescriptor$Kind) this.f20668f) == CallableMemberDescriptor$Kind.FAKE_OVERRIDE && AbstractC1973n.e(AbstractC1973n.f(visibility2.f34070a.c()))) {
                    visibility2 = AbstractC1973n.f34078h;
                }
                C1972m c1972m2 = visibility2;
                p201pc.I i11 = g3.f37205y;
                boolean z13 = i11.f37184f;
                boolean z14 = i11.f37185g;
                boolean z15 = i11.j;
                CallableMemberDescriptor$Kind callableMemberDescriptor$Kind2 = (CallableMemberDescriptor$Kind) this.f20668f;
                kotlin.reflect.jvm.internal.impl.descriptors.J j2 = (kotlin.reflect.jvm.internal.impl.descriptors.J) this.f20667e;
                i3 = new p201pc.I(gI1, annotations2, modality2, c1972m2, z13, z14, z15, callableMemberDescriptor$Kind2, j2 == null ? null : j2.getSetter(), n6);
            }
            if (i3 != null) {
                List listK1 = p201pc.t.K1(i3, g3.f37205y.N(), sZ, false, false, null);
                if (listK1 == null) {
                    listK1 = Collections.singletonList(p201pc.I.I1(i3, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e((InterfaceC1969j) this.f20665b).m(), ((Ac.c) ((kotlin.reflect.jvm.internal.impl.descriptors.U) g3.f37205y.N().get(0))).getAnnotations()));
                }
                if (listK1.size() != 1) {
                    throw new IllegalStateException();
                }
                i3.f37189m = p201pc.G.J1(sZ, g3.f37205y);
                kotlin.reflect.jvm.internal.impl.descriptors.U u3 = (kotlin.reflect.jvm.internal.impl.descriptors.U) listK1.get(0);
                if (u3 == null) {
                    p201pc.I.T0(6);
                    throw null;
                }
                i3.f37209n = u3;
            }
            p201pc.r rVar = g3.f37206z;
            p201pc.r rVar2 = rVar == null ? null : new p201pc.r(rVar.getAnnotations(), gI1);
            p201pc.r rVar3 = g3.f37190A;
            gI1.K1(h10, i3, rVar2, rVar3 == null ? null : new p201pc.r(rVar3.getAnnotations(), gI1));
            if (this.f20664a) {
                int i12 = Vc.h.c;
                Vc.h hVarF = Vc.k.f();
                Iterator it = g3.h().iterator();
                while (it.hasNext()) {
                    hVarF.add(((kotlin.reflect.jvm.internal.impl.descriptors.J) it.next()).c(sZ));
                }
                gI1.f37194l = hVarF;
            }
            if (g3.isConst() && (aVar = g3.f37193i) != null) {
                gI1.L1(g3.f37192h, aVar);
            }
            return gI1;
        }
        return null;
    }

    public i0 d() {
        ArrayList arrayList = (ArrayList) this.f20665b;
        if (arrayList.isEmpty()) {
            return i0.f20829a;
        }
        int iN = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            L l3 = (L) arrayList.get(i3);
            l3.f20662d = iN;
            iN += l3.f20660a.f35595n.f35574b.n();
        }
        return new X(arrayList, (p146l4.I) this.j);
    }

    public void e() {
        Iterator it = ((HashSet) this.f20671i).iterator();
        while (it.hasNext()) {
            L l3 = (L) it.next();
            if (l3.c.isEmpty()) {
                K k = (K) ((HashMap) this.f20667e).get(l3);
                if (k != null) {
                    k.f20658a.b(k.f20659b);
                }
                it.remove();
            }
        }
    }

    public void f(L l3) {
        if (l3.f20663e && l3.c.isEmpty()) {
            K k = (K) ((HashMap) this.f20667e).remove(l3);
            k.getClass();
            D1.e eVar = k.c;
            AbstractC2137a abstractC2137a = k.f20658a;
            abstractC2137a.k(k.f20659b);
            abstractC2137a.n(eVar);
            abstractC2137a.m(eVar);
            ((HashSet) this.f20671i).remove(l3);
        }
    }

    public void g(L l3) {
        C2148l c2148l = l3.f20660a;
        J j = new J(this, 0);
        D1.e eVar = new D1.e(this, l3);
        ((HashMap) this.f20667e).put(l3, new K(c2148l, j, eVar));
        int i3 = C4.G.f575a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        c2148l.getClass();
        Q3.f fVar = c2148l.c;
        fVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = fVar.c;
        p146l4.t tVar = new p146l4.t();
        tVar.f35616a = handler;
        tVar.f35617b = eVar;
        copyOnWriteArrayList.add(tVar);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        Q3.f fVar2 = c2148l.f35561d;
        fVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = fVar2.c;
        Q3.e eVar2 = new Q3.e();
        eVar2.f4199a = eVar;
        copyOnWriteArrayList2.add(eVar2);
        c2148l.g(j, (B4.D) this.k);
    }

    public void h(p146l4.o oVar) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.c;
        L l3 = (L) identityHashMap.remove(oVar);
        l3.getClass();
        l3.f20660a.j(oVar);
        l3.c.remove(((C2145i) oVar).f35581a);
        if (!identityHashMap.isEmpty()) {
            e();
        }
        f(l3);
    }

    public void i(int i3, int i10) {
        ArrayList arrayList = (ArrayList) this.f20665b;
        for (int i11 = i10 - 1; i11 >= i3; i11--) {
            L l3 = (L) arrayList.remove(i11);
            ((HashMap) this.f20666d).remove(l3.f20661b);
            int i12 = -l3.f20660a.f35595n.f35574b.n();
            for (int i13 = i11; i13 < arrayList.size(); i13++) {
                ((L) arrayList.get(i13)).f20662d += i12;
            }
            l3.f20663e = true;
            if (this.f20664a) {
                f(l3);
            }
        }
    }

    public M(p201pc.G g3) {
        this.k = g3;
        this.f20665b = g3.g();
        this.c = g3.o();
        this.f20666d = g3.getVisibility();
        this.f20667e = null;
        this.f20668f = g3.getKind();
        this.f20669g = kotlin.reflect.jvm.internal.impl.types.P.f34840a;
        this.f20664a = true;
        this.f20670h = g3.f37203u;
        this.f20671i = g3.getName();
        this.j = g3.getType();
    }
}
