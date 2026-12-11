package Gc;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.C1981w;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.text.Regex;
import p201pc.AbstractC2169b;
import p201pc.G;
import p201pc.H;
import p201pc.I;
import p201pc.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1981w f2345a = new C1981w("ResolutionAnchorProvider", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1981w f2346b = new C1981w("StdlibClassFinder", 0);

    public static /* synthetic */ void a(int i3) {
        String str = (i3 == 12 || i3 == 23 || i3 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 12 || i3 == 23 || i3 == 25) ? 2 : 3];
        switch (i3) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i3 == 12) {
            objArr[1] = "createSetter";
        } else if (i3 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i3 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 12 && i3 != 23 && i3 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static final void c(InterfaceC1964e interfaceC1964e, LinkedHashSet linkedHashSet, Lc.n nVar, boolean z10) {
        for (InterfaceC1969j interfaceC1969j : p058e3.a.m(nVar, Lc.f.f3245o, 2)) {
            if (interfaceC1969j instanceof InterfaceC1964e) {
                InterfaceC1964e interfaceC1964eG1 = (InterfaceC1964e) interfaceC1969j;
                if (interfaceC1964eG1.r0()) {
                    kotlin.reflect.jvm.internal.impl.name.h name = interfaceC1964eG1.getName();
                    kotlin.jvm.internal.h.f(name, "getName(...)");
                    InterfaceC1966g interfaceC1966gD = nVar.d(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC1964eG1 = interfaceC1966gD instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gD : interfaceC1966gD instanceof P ? ((t) ((P) interfaceC1966gD)).G1() : null;
                }
                if (interfaceC1964eG1 != null) {
                    int i3 = e.f2328a;
                    Iterator it = interfaceC1964eG1.x().r().iterator();
                    while (it.hasNext()) {
                        if (e.p((AbstractC2037w) it.next(), interfaceC1964e.a())) {
                            linkedHashSet.add(interfaceC1964eG1);
                            break;
                        }
                    }
                    if (z10) {
                        Lc.n nVarZ = interfaceC1964eG1.Z();
                        kotlin.jvm.internal.h.f(nVarZ, "getUnsubstitutedInnerClassesScope(...)");
                        c(interfaceC1964e, linkedHashSet, nVarZ, z10);
                    }
                }
            }
        }
    }

    public static u e(InterfaceC1961b interfaceC1961b, AbstractC2037w abstractC2037w, kotlin.reflect.jvm.internal.impl.name.h hVar, p177nc.g gVar, int i3) {
        if (gVar == null) {
            a(33);
            throw null;
        }
        if (abstractC2037w == null) {
            return null;
        }
        Mc.a aVar = new Mc.a(interfaceC1961b, abstractC2037w, hVar);
        Regex regex = kotlin.reflect.jvm.internal.impl.name.i.f34454a;
        return new u(interfaceC1961b, aVar, gVar, kotlin.reflect.jvm.internal.impl.name.h.e(kotlin.reflect.jvm.internal.impl.name.i.f34455b + '_' + i3));
    }

    public static H f(J j, p177nc.g gVar) {
        return l(j, gVar, true, j.b());
    }

    public static I g(J j, p177nc.g gVar) {
        M mB = j.b();
        if (mB != null) {
            return m(j, gVar, p177nc.f.f36174a, true, j.getVisibility(), mB);
        }
        a(6);
        throw null;
    }

    public static G h(AbstractC2169b abstractC2169b) {
        if (abstractC2169b == null) {
            a(26);
            throw null;
        }
        InterfaceC1982x interfaceC1982xD = e.d(abstractC2169b);
        kotlin.jvm.internal.h.g(interfaceC1982xD, "<this>");
        InterfaceC1964e interfaceC1964eD = AbstractC1976q.d(interfaceC1982xD, kotlin.reflect.jvm.internal.impl.name.k.f34482z);
        if (interfaceC1964eD == null) {
            return null;
        }
        Modality modality = Modality.FINAL;
        C1972m c1972m = AbstractC1973n.f34075e;
        kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.o.f35750b;
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = CallableMemberDescriptor$Kind.SYNTHESIZED;
        G gH1 = G.H1(abstractC2169b, modality, c1972m, false, hVar, callableMemberDescriptor$Kind, abstractC2169b.b());
        H h10 = new H(gH1, p177nc.f.f36174a, modality, c1972m, false, false, false, callableMemberDescriptor$Kind, null, abstractC2169b.b());
        gH1.K1(h10, null, null, null);
        kotlin.reflect.jvm.internal.impl.types.H.f34826b.getClass();
        kotlin.reflect.jvm.internal.impl.types.H attributes = kotlin.reflect.jvm.internal.impl.types.H.c;
        K constructor = interfaceC1964eD.x();
        List arguments = Collections.singletonList(new F(abstractC2169b.l()));
        kotlin.jvm.internal.h.g(attributes, "attributes");
        kotlin.jvm.internal.h.g(constructor, "constructor");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        A aT = AbstractC2018c.t(arguments, attributes, constructor, false);
        List list = Collections.EMPTY_LIST;
        gH1.N1(aT, list, null, null, list);
        h10.J1(gH1.getReturnType());
        return gH1;
    }

    public static p201pc.J i(AbstractC2169b abstractC2169b) {
        if (abstractC2169b == null) {
            a(24);
            throw null;
        }
        p201pc.J jR1 = p201pc.J.R1(abstractC2169b, p152lc.o.c, CallableMemberDescriptor$Kind.SYNTHESIZED, abstractC2169b.b());
        p201pc.P p3 = new p201pc.P(jR1, null, 0, p177nc.f.f36174a, kotlin.reflect.jvm.internal.impl.name.h.e(TmpConstant.PROPERTY_VALUE), kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(abstractC2169b).t(), false, false, false, null, abstractC2169b.b());
        List list = Collections.EMPTY_LIST;
        return jR1.L1(null, null, list, list, Collections.singletonList(p3), abstractC2169b.l(), Modality.FINAL, AbstractC1973n.f34075e);
    }

    public static p201pc.J j(AbstractC2169b abstractC2169b) {
        if (abstractC2169b == null) {
            a(22);
            throw null;
        }
        p201pc.J jR1 = p201pc.J.R1(abstractC2169b, p152lc.o.f35749a, CallableMemberDescriptor$Kind.SYNTHESIZED, abstractC2169b.b());
        List list = Collections.EMPTY_LIST;
        return jR1.L1(null, null, list, list, list, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(abstractC2169b).h(Variance.INVARIANT, abstractC2169b.l()), Modality.FINAL, AbstractC1973n.f34075e);
    }

    public static u k(InterfaceC1961b interfaceC1961b, AbstractC2037w abstractC2037w, p177nc.g gVar) {
        if (abstractC2037w == null) {
            return null;
        }
        return new u(interfaceC1961b, new Mc.b(interfaceC1961b, abstractC2037w), gVar);
    }

    public static H l(J j, p177nc.g gVar, boolean z10, M m2) {
        if (gVar == null) {
            a(18);
            throw null;
        }
        if (m2 != null) {
            return new H(j, gVar, j.o(), j.getVisibility(), z10, false, false, CallableMemberDescriptor$Kind.DECLARATION, null, m2);
        }
        a(19);
        throw null;
    }

    public static I m(J j, p177nc.g gVar, p177nc.g gVar2, boolean z10, C1972m c1972m, M m2) {
        if (gVar == null) {
            a(8);
            throw null;
        }
        if (gVar2 == null) {
            a(9);
            throw null;
        }
        if (c1972m == null) {
            a(10);
            throw null;
        }
        if (m2 == null) {
            a(11);
            throw null;
        }
        I i3 = new I(j, gVar, j.o(), c1972m, z10, false, false, CallableMemberDescriptor$Kind.DECLARATION, null, m2);
        i3.f37209n = I.I1(i3, j.getType(), gVar2);
        return i3;
    }

    public static boolean n(InterfaceC1977s interfaceC1977s) {
        if (interfaceC1977s.getKind() != CallableMemberDescriptor$Kind.SYNTHESIZED) {
            return false;
        }
        InterfaceC1969j interfaceC1969jG = interfaceC1977s.g();
        int i3 = e.f2328a;
        return e.n(interfaceC1969jG, ClassKind.ENUM_CLASS);
    }

    public static final Collection o(Collection collection, Function1 function1) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        int i3 = Vc.h.c;
        Vc.h hVarF = Vc.k.f();
        while (!linkedList.isEmpty()) {
            Object objC0 = s.C0(linkedList);
            int i10 = Vc.h.c;
            Vc.h hVarF2 = Vc.k.f();
            ArrayList arrayListG = n.g(objC0, linkedList, function1, new o(hVarF2, 0));
            if (arrayListG.size() == 1 && hVarF2.isEmpty()) {
                Object objS0 = s.S0(arrayListG);
                kotlin.jvm.internal.h.f(objS0, "single(...)");
                hVarF.add(objS0);
            } else {
                Object objS = n.s(arrayListG, function1);
                InterfaceC1961b interfaceC1961b = (InterfaceC1961b) function1.invoke(objS);
                for (Object obj : arrayListG) {
                    kotlin.jvm.internal.h.d(obj);
                    if (!n.k(interfaceC1961b, (InterfaceC1961b) function1.invoke(obj))) {
                        hVarF2.add(obj);
                    }
                }
                if (!hVarF2.isEmpty()) {
                    hVarF.addAll(hVarF2);
                }
                hVarF.add(objS);
            }
        }
        return hVarF;
    }

    public abstract void b(InterfaceC1962c interfaceC1962c);

    public abstract void d(InterfaceC1962c interfaceC1962c, InterfaceC1962c interfaceC1962c2);

    public void p(InterfaceC1962c member, Collection collection) {
        kotlin.jvm.internal.h.g(member, "member");
        member.J0(collection);
    }
}
