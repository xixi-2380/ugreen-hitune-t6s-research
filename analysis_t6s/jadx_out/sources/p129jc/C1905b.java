package p129jc;

import D1.e;
import Dc.f;
import Gc.g;
import androidx.media3.common.d;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.exoplayer2.P;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.C;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.C1951b;
import kotlin.reflect.jvm.internal.D;
import kotlin.reflect.jvm.internal.F;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.p;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1965f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.E;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.l;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.y;
import kotlin.reflect.jvm.internal.l0;
import kotlin.reflect.jvm.internal.m0;
import kotlin.reflect.jvm.internal.n0;
import kotlin.reflect.jvm.internal.o0;
import kotlin.reflect.jvm.internal.y0;
import kotlin.text.q;
import kotlin.text.x;
import p051dc.a;
import p201pc.AbstractC2173f;
import p201pc.AbstractC2175h;
import p201pc.AbstractC2181n;
import p201pc.C2176i;
import p201pc.C2178k;
import p201pc.M;
import p201pc.z;

/* JADX INFO: renamed from: jc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1905b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33591b;
    public final Object c;

    public /* synthetic */ C1905b(int i3, Object obj, Object obj2) {
        this.f33590a = i3;
        this.f33591b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0472  */
    /* JADX WARN: Type inference failed for: r1v61, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r1v91, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r1v97, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p051dc.a
    public final Object invoke() throws IOException {
        Collection collectionG;
        ArrayList arrayList;
        String strC;
        C c;
        switch (this.f33590a) {
            case 0:
                Class cls = (Class) this.f33591b;
                Map map = (Map) this.c;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('@');
                sb2.append(cls.getCanonicalName());
                s.H0(map.entrySet(), sb2, ", ", "(", ")", d.f33596a, 48);
                String string = sb2.toString();
                h.f(string, "toString(...)");
                return string;
            case 1:
                F f10 = (F) this.f33591b;
                String str = (String) this.c;
                D d10 = f10.f33929g;
                String signature = f10.f33930h;
                d10.getClass();
                h.g(signature, "signature");
                if (str.equals("<init>")) {
                    collectionG = s.e1(d10.f());
                    arrayList = new ArrayList();
                    for (Object obj : collectionG) {
                        InterfaceC1968i interfaceC1968i = (InterfaceC1968i) obj;
                        if (interfaceC1968i.j0()) {
                            InterfaceC1967h interfaceC1967hG = interfaceC1968i.g();
                            h.f(interfaceC1967hG, "getContainingDeclaration(...)");
                            if (g.d(interfaceC1967hG)) {
                                String strC2 = y0.c(interfaceC1968i).c();
                                if (!x.v0(strC2, "constructor-impl", false) || !x.m0(strC2, ")V", false)) {
                                    throw new IllegalArgumentException(("Invalid signature of " + interfaceC1968i + ": " + strC2).toString());
                                }
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(q.U0(strC2, "V"));
                                InterfaceC1967h interfaceC1967hG2 = interfaceC1968i.g();
                                h.f(interfaceC1967hG2, "getContainingDeclaration(...)");
                                b bVarF = c.f(interfaceC1967hG2);
                                h.d(bVarF);
                                sb3.append(Fc.b.b(bVarF.b()));
                                strC = sb3.toString();
                            } else {
                                strC = y0.c(interfaceC1968i).c();
                            }
                        } else {
                            strC = y0.c(interfaceC1968i).c();
                        }
                        if (h.b(strC, signature)) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    collectionG = d10.g(kotlin.reflect.jvm.internal.impl.name.h.e(str));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : collectionG) {
                        if (h.b(y0.c((InterfaceC1977s) obj2).c(), signature)) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList = arrayList2;
                }
                if (arrayList.size() == 1) {
                    return (InterfaceC1977s) s.T0(arrayList);
                }
                String strI0 = s.I0(collectionG, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, C1951b.f33969g, 30);
                StringBuilder sbO = d.o("Function '", str, "' (JVM signature: ", signature, ") not resolved in ");
                sbO.append(d10);
                sbO.append(':');
                sbO.append(strI0.length() == 0 ? " no members found" : ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE.concat(strI0));
                throw new KotlinReflectionInternalError(sbO.toString());
            case 2:
                o0 o0Var = (o0) this.f33591b;
                a aVar = (a) this.c;
                List listP = o0Var.f34930a.p();
                if (listP.isEmpty()) {
                    return EmptyList.INSTANCE;
                }
                Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new l0(o0Var, 1));
                ArrayList arrayList3 = new ArrayList(u.h0(listP));
                int i3 = 0;
                for (Object obj3 : listP) {
                    int i10 = i3 + 1;
                    if (i3 < 0) {
                        t.g0();
                        throw null;
                    }
                    N n6 = (N) obj3;
                    if (n6.c()) {
                        c = C.c;
                    } else {
                        AbstractC2037w abstractC2037wB = n6.b();
                        h.f(abstractC2037wB, "getType(...)");
                        o0 o0Var2 = new o0(abstractC2037wB, aVar != null ? new m0(o0Var, i3, lazyC) : null);
                        int i11 = n0.f34926a[n6.a().ordinal()];
                        if (i11 == 1) {
                            c = new C(KVariance.INVARIANT, o0Var2);
                        } else if (i11 == 2) {
                            c = new C(KVariance.IN, o0Var2);
                        } else {
                            if (i11 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            c = new C(KVariance.OUT, o0Var2);
                        }
                    }
                    arrayList3.add(c);
                    i3 = i10;
                }
                return arrayList3;
            case 3:
                kotlin.reflect.jvm.internal.impl.builtins.jvm.g gVar = (kotlin.reflect.jvm.internal.impl.builtins.jvm.g) this.f33591b;
                k kVar = (k) this.c;
                Function1 function1 = gVar.f34019b;
                z zVar = gVar.f34018a;
                C2178k c2178k = new C2178k((InterfaceC1969j) function1.invoke(zVar), kotlin.reflect.jvm.internal.impl.builtins.jvm.g.f34016g, Modality.ABSTRACT, ClassKind.INTERFACE, kotlin.reflect.full.a.H(zVar.f37315e.e()), kVar);
                c2178k.p(new kotlin.reflect.jvm.internal.impl.builtins.jvm.a(kVar, c2178k), EmptySet.INSTANCE, null);
                return c2178k;
            case 4:
                kotlin.reflect.jvm.internal.impl.builtins.jvm.k kVar2 = (kotlin.reflect.jvm.internal.impl.builtins.jvm.k) this.f33591b;
                k kVar3 = (k) this.c;
                z zVarK = kVar2.k();
                h.f(zVarK, "getBuiltInsModule(...)");
                return new p(zVarK, kVar3, new Hc.d(kVar2, 11));
            case 5:
                p pVar = (p) this.f33591b;
                k kVar4 = (k) this.c;
                z zVar2 = pVar.g().f34022a;
                kotlin.reflect.jvm.internal.impl.builtins.jvm.g.f34013d.getClass();
                return AbstractC1976q.f(zVar2, kotlin.reflect.jvm.internal.impl.builtins.jvm.g.f34017h, new e(kVar4, pVar.g().f34022a)).l();
            case 6:
                j jVar = (j) this.f33591b;
                InterfaceC1964e interfaceC1964e = (InterfaceC1964e) this.c;
                U2.a aVar2 = jVar.j;
                p266vc.a aVar3 = (p266vc.a) aVar2.f5075b;
                U2.a aVar4 = new U2.a(new p266vc.a(aVar3.f37968a, aVar3.f37969b, aVar3.c, aVar3.f37970d, aVar3.f37971e, aVar3.f37972f, aVar3.f37974h, aVar3.f37975i, aVar3.j, aVar3.k, aVar3.f37976l, aVar3.f37977m, aVar3.f37978n, aVar3.f37979o, aVar3.f37980p, aVar3.f37981q, aVar3.f37982r, aVar3.f37983s, aVar3.f37984t, aVar3.f37985u, aVar3.f37986v, aVar3.w), (p266vc.e) aVar2.c, aVar2.f5076d);
                InterfaceC1969j interfaceC1969jG = jVar.g();
                h.f(interfaceC1969jG, "getContainingDeclaration(...)");
                return new j(aVar4, interfaceC1969jG, jVar.f34221h, interfaceC1964e);
            case 7:
                U2.a aVar5 = (U2.a) this.f33591b;
                w wVar = (w) this.c;
                P p3 = ((p266vc.a) aVar5.f5075b).f37969b;
                kotlin.reflect.jvm.internal.impl.name.c packageFqName = wVar.f34266o.f37178f;
                p3.getClass();
                h.g(packageFqName, "packageFqName");
                return null;
            case 8:
                E e10 = (E) this.f33591b;
                ProtoBuf$Type protoBuf$Type = (ProtoBuf$Type) this.c;
                com.ugreen.iot.ui.dialog.w wVar2 = e10.f34650a;
                return ((l) wVar2.f28654a).f34752e.i0(protoBuf$Type, (f) wVar2.f28655b);
            case 9:
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar2 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) this.f33591b;
                return s.e1(((l) jVar2.f34689l.f28654a).f34752e.T(jVar2.f34699v, (ProtoBuf$EnumEntry) this.c));
            case 10:
                return ((kotlin.reflect.jvm.internal.impl.types.checker.g) this.f33591b).a((Pc.b) ((y) this.c).c.invoke());
            case 11:
                kotlin.reflect.jvm.internal.impl.types.checker.k kVar5 = (kotlin.reflect.jvm.internal.impl.types.checker.k) this.f33591b;
                kotlin.reflect.jvm.internal.impl.types.checker.g gVar2 = (kotlin.reflect.jvm.internal.impl.types.checker.g) this.c;
                Iterable iterable = (List) kVar5.f34865e.getValue();
                if (iterable == null) {
                    iterable = EmptyList.INSTANCE;
                }
                ArrayList arrayList4 = new ArrayList(u.h0(iterable));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((W) it.next()).A(gVar2));
                }
                return arrayList4;
            case 12:
                H.f34826b.getClass();
                return AbstractC2018c.u(new Lc.j(k.f34814e, new Hc.d(this, 23)), Collections.EMPTY_LIST, H.c, ((AbstractC2175h) this.c).x(), false);
            case 13:
                Vc.g gVar3 = new Vc.g();
                Iterator it2 = ((p201pc.t) this.c).h().iterator();
                while (it2.hasNext()) {
                    gVar3.add(((InterfaceC1977s) it2.next()).c((S) this.f33591b));
                }
                return gVar3;
            case 14:
                M m2 = (M) this.f33591b;
                C2176i c2176i = (C2176i) this.c;
                n nVar = m2.f37213E;
                kotlin.reflect.jvm.internal.impl.descriptors.P p10 = m2.f37214F;
                p177nc.g annotations = c2176i.getAnnotations();
                C2176i c2176i2 = c2176i;
                CallableMemberDescriptor$Kind kind = c2176i2.getKind();
                h.f(kind, "getKind(...)");
                InterfaceC1970k interfaceC1970k = m2.f37214F;
                kotlin.reflect.jvm.internal.impl.descriptors.M mB = ((AbstractC2181n) interfaceC1970k).b();
                h.f(mB, "getSource(...)");
                M m3 = new M(nVar, p10, c2176i, m2, annotations, kind, mB);
                M.f37212H.getClass();
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t tVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t) interfaceC1970k;
                S sD = tVar.G1() == null ? null : S.d(tVar.H1());
                if (sD == null) {
                    return null;
                }
                p201pc.u uVar = c2176i2.k;
                p201pc.u uVarC = uVar != null ? uVar.c(sD) : null;
                List listD0 = c2176i2.D0();
                h.f(listD0, "getContextReceiverParameters(...)");
                ArrayList arrayList5 = new ArrayList(u.h0(listD0));
                Iterator it3 = listD0.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(((p201pc.u) it3.next()).c(sD));
                }
                AbstractC2173f abstractC2173f = (AbstractC2173f) interfaceC1970k;
                List listN = abstractC2173f.n();
                List listN2 = m2.N();
                AbstractC2037w abstractC2037w = m2.f37283h;
                h.d(abstractC2037w);
                m3.L1(null, uVarC, arrayList5, listN, listN2, abstractC2037w, Modality.FINAL, abstractC2173f.f37231g);
                return m3;
            case 15:
                A aL = ((p266vc.a) ((U2.a) this.f33591b).f5075b).f37979o.f().i(((uc.b) this.c).f37842a).l();
                h.f(aL, "getDefaultType(...)");
                return aL;
            case 16:
                U2.a aVar6 = (U2.a) this.f33591b;
                p177nc.g additionalAnnotations = ((InterfaceC1965f) this.c).getAnnotations();
                h.g(aVar6, "<this>");
                h.g(additionalAnnotations, "additionalAnnotations");
                return ((p266vc.a) aVar6.f5075b).f37981q.b((kotlin.reflect.jvm.internal.impl.load.java.s) aVar6.f5077e.getValue(), additionalAnnotations);
            case 17:
                U2.a aVar7 = (U2.a) this.f33591b;
                p177nc.g additionalAnnotations2 = (p177nc.g) this.c;
                h.g(aVar7, "<this>");
                h.g(additionalAnnotations2, "additionalAnnotations");
                return ((p266vc.a) aVar7.f5075b).f37981q.b((kotlin.reflect.jvm.internal.impl.load.java.s) aVar7.f5077e.getValue(), additionalAnnotations2);
            default:
                return new r(((p266vc.d) this.f33591b).f37992a, (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t) this.c);
        }
    }

    public /* synthetic */ C1905b(AbstractC2181n abstractC2181n, Object obj, int i3) {
        this.f33590a = i3;
        this.c = abstractC2181n;
        this.f33591b = obj;
    }
}
