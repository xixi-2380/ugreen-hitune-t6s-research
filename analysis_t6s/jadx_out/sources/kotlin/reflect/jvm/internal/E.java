package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller$CallMode;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller$Origin;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import p129jc.C1904a;

/* JADX INFO: loaded from: classes5.dex */
public final class E implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f33927b;

    public /* synthetic */ E(F f10, int i3) {
        this.f33926a = i3;
        this.f33927b = f10;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[LOOP:2: B:35:0x00d3->B:161:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0226  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00f0, please report this as an issue */
    @Override // p051dc.a
    public final Object invoke() {
        p129jc.v vVarL;
        GenericDeclaration declaredConstructor;
        p129jc.v vVarL2;
        InterfaceC1969j interfaceC1969jG;
        Member memberB;
        kotlin.sequences.f fVar;
        Object next;
        List listN;
        Iterator it;
        InterfaceC1977s interfaceC1977s;
        int i3 = this.f33926a;
        Object objD = null;
        F f10 = this.f33927b;
        switch (i3) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.b bVar = y0.f34972a;
                InterfaceC1977s interfaceC1977sG = f10.g();
                D d10 = f10.f33929g;
                com.bumptech.glide.e eVarC = y0.c(interfaceC1977sG);
                if (eVarC instanceof C1959i) {
                    if (f10.i()) {
                        Class clsA = d10.a();
                        List parameters = f10.getParameters();
                        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(parameters));
                        Iterator it2 = parameters.iterator();
                        while (it2.hasNext()) {
                            String name = ((U) ((kotlin.reflect.p) it2.next())).getName();
                            kotlin.jvm.internal.h.d(name);
                            arrayList.add(name);
                        }
                        return new C1904a(clsA, arrayList, AnnotationConstructorCaller$CallMode.POSITIONAL_CALL, AnnotationConstructorCaller$Origin.KOTLIN);
                    }
                    String desc = ((C1959i) eVarC).f33991d.f2077e;
                    d10.getClass();
                    kotlin.jvm.internal.h.g(desc, "desc");
                    Class clsA2 = d10.a();
                    try {
                        Class[] clsArr = (Class[]) ((ArrayList) d10.m(desc, false).f30783b).toArray(new Class[0]);
                        objD = clsA2.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                        break;
                    } catch (NoSuchMethodException unused) {
                    }
                } else if (eVarC instanceof C2038j) {
                    InterfaceC1977s interfaceC1977sG2 = f10.g();
                    InterfaceC1969j interfaceC1969jG2 = interfaceC1977sG2.g();
                    kotlin.jvm.internal.h.f(interfaceC1969jG2, "getContainingDeclaration(...)");
                    if (Gc.g.d(interfaceC1969jG2) && (interfaceC1977sG2 instanceof InterfaceC1968i) && ((InterfaceC1968i) interfaceC1977sG2).j0()) {
                        InterfaceC1977s interfaceC1977sG3 = f10.g();
                        String str = ((C2038j) eVarC).f34904d.f2077e;
                        List listN2 = f10.g().N();
                        kotlin.jvm.internal.h.f(listN2, "getValueParameters(...)");
                        return new p129jc.A(interfaceC1977sG3, d10, str, listN2);
                    }
                    Fc.e eVar = ((C2038j) eVarC).f34904d;
                    objD = d10.d(eVar.f2076d, eVar.f2077e);
                } else if (eVarC instanceof C1958h) {
                    objD = ((C1958h) eVarC).f33987d;
                } else {
                    if (!(eVarC instanceof C1957g)) {
                        if (!(eVarC instanceof C1956f)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        List list = ((C1956f) eVarC).f33983d;
                        Class clsA3 = d10.a();
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(list));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((Method) it3.next()).getName());
                        }
                        return new C1904a(clsA3, arrayList2, AnnotationConstructorCaller$CallMode.POSITIONAL_CALL, AnnotationConstructorCaller$Origin.JAVA, list);
                    }
                    objD = ((C1957g) eVarC).f33984d;
                }
                if (objD instanceof Constructor) {
                    vVarL = f10.k((Constructor) objD, f10.g(), false);
                } else {
                    if (!(objD instanceof Method)) {
                        throw new KotlinReflectionInternalError("Could not compute caller for function: " + f10.g() + " (member = " + objD + ')');
                    }
                    Method method = (Method) objD;
                    if (!Modifier.isStatic(method.getModifiers())) {
                        vVarL = f10.j() ? new p129jc.q(method, com.bumptech.glide.d.p(f10.f33931i, f10.g())) : new p129jc.u(method);
                    } else if (((Ac.c) f10.g()).getAnnotations().c(A0.f33920a) != null) {
                        vVarL = f10.j() ? new p129jc.r(method, false, 4) : new p129jc.u(method, true, 4, 1);
                    } else {
                        vVarL = f10.l(method);
                    }
                }
                return com.bumptech.glide.d.v(vVarL, f10.g(), false);
            default:
                kotlin.reflect.jvm.internal.impl.name.b bVar2 = y0.f34972a;
                InterfaceC1977s interfaceC1977sG4 = f10.g();
                D d11 = f10.f33929g;
                com.bumptech.glide.e eVarC2 = y0.c(interfaceC1977sG4);
                if (!(eVarC2 instanceof C2038j)) {
                    if (eVarC2 instanceof C1959i) {
                        if (f10.i()) {
                            Class clsA4 = d11.a();
                            List parameters2 = f10.getParameters();
                            ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(parameters2));
                            Iterator it4 = parameters2.iterator();
                            while (it4.hasNext()) {
                                String name2 = ((U) ((kotlin.reflect.p) it4.next())).getName();
                                kotlin.jvm.internal.h.d(name2);
                                arrayList3.add(name2);
                            }
                            return new C1904a(clsA4, arrayList3, AnnotationConstructorCaller$CallMode.CALL_BY_NAME, AnnotationConstructorCaller$Origin.KOTLIN);
                        }
                        String desc2 = ((C1959i) eVarC2).f33991d.f2077e;
                        d11.getClass();
                        kotlin.jvm.internal.h.g(desc2, "desc");
                        Class clsA5 = d11.a();
                        ArrayList arrayList4 = new ArrayList();
                        D.b(arrayList4, (ArrayList) d11.m(desc2, false).f30783b, true);
                        try {
                            Class[] clsArr2 = (Class[]) arrayList4.toArray(new Class[0]);
                            declaredConstructor = clsA5.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                        } catch (NoSuchMethodException unused2) {
                            declaredConstructor = null;
                        }
                    } else if (eVarC2 instanceof C1956f) {
                        List list2 = ((C1956f) eVarC2).f33983d;
                        Class clsA6 = d11.a();
                        ArrayList arrayList5 = new ArrayList(kotlin.collections.u.h0(list2));
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(((Method) it5.next()).getName());
                        }
                        return new C1904a(clsA6, arrayList5, AnnotationConstructorCaller$CallMode.CALL_BY_NAME, AnnotationConstructorCaller$Origin.JAVA, list2);
                    }
                    declaredConstructor = null;
                    break;
                } else {
                    InterfaceC1977s interfaceC1977sG5 = f10.g();
                    InterfaceC1969j interfaceC1969jG3 = interfaceC1977sG5.g();
                    kotlin.jvm.internal.h.f(interfaceC1969jG3, "getContainingDeclaration(...)");
                    if (Gc.g.d(interfaceC1969jG3) && (interfaceC1977sG5 instanceof InterfaceC1968i) && ((InterfaceC1968i) interfaceC1977sG5).j0()) {
                        throw new KotlinReflectionInternalError(f10.g().g() + " cannot have default arguments");
                    }
                    InterfaceC1977s interfaceC1977sG6 = f10.g();
                    List listN3 = interfaceC1977sG6.N();
                    kotlin.jvm.internal.h.f(listN3, "getValueParameters(...)");
                    if (listN3.isEmpty()) {
                        interfaceC1969jG = interfaceC1977sG6.g();
                        kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
                        if (Gc.g.f(interfaceC1969jG)) {
                            memberB = f10.c().b();
                            kotlin.jvm.internal.h.d(memberB);
                            if (Modifier.isStatic(memberB.getModifiers())) {
                                fVar = new kotlin.sequences.f(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.l(interfaceC1977sG6));
                                while (true) {
                                    if (fVar.hasNext()) {
                                        next = fVar.next();
                                        listN = ((InterfaceC1962c) next).N();
                                        kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                                        if (listN.isEmpty()) {
                                            it = listN.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    continue;
                                                } else if (((p201pc.P) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).G1()) {
                                                }
                                            }
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                if (next instanceof InterfaceC1977s) {
                                }
                            }
                        }
                    } else {
                        Iterator it6 = listN3.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                interfaceC1969jG = interfaceC1977sG6.g();
                                kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
                                if (Gc.g.f(interfaceC1969jG)) {
                                    memberB = f10.c().b();
                                    kotlin.jvm.internal.h.d(memberB);
                                    if (Modifier.isStatic(memberB.getModifiers())) {
                                        fVar = new kotlin.sequences.f(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.l(interfaceC1977sG6));
                                        while (true) {
                                            if (fVar.hasNext()) {
                                                next = fVar.next();
                                                listN = ((InterfaceC1962c) next).N();
                                                kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                                                if (listN.isEmpty()) {
                                                    it = listN.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            continue;
                                                        } else if (((p201pc.P) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).G1()) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        interfaceC1977s = next instanceof InterfaceC1977s ? (InterfaceC1977s) next : null;
                                    }
                                }
                            } else if (((p201pc.P) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it6.next())).G1()) {
                            }
                        }
                    }
                    if (interfaceC1977s != null) {
                        Fc.e eVar2 = ((C2038j) y0.c(interfaceC1977s)).f34904d;
                        declaredConstructor = d11.c(eVar2.f2076d, eVar2.f2077e, true);
                    } else {
                        Fc.e eVar3 = ((C2038j) eVarC2).f34904d;
                        String str2 = eVar3.f2076d;
                        String str3 = eVar3.f2077e;
                        Member memberB2 = f10.c().b();
                        kotlin.jvm.internal.h.d(memberB2);
                        declaredConstructor = d11.c(str2, str3, !Modifier.isStatic(memberB2.getModifiers()));
                    }
                }
                if (declaredConstructor instanceof Constructor) {
                    vVarL2 = f10.k((Constructor) declaredConstructor, f10.g(), true);
                } else if (!(declaredConstructor instanceof Method)) {
                    vVarL2 = null;
                } else if (((Ac.c) f10.g()).getAnnotations().c(A0.f33920a) != null) {
                    InterfaceC1969j interfaceC1969jG4 = f10.g().g();
                    kotlin.jvm.internal.h.e(interfaceC1969jG4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    if (((InterfaceC1964e) interfaceC1969jG4).g0()) {
                        vVarL2 = f10.l((Method) declaredConstructor);
                    } else {
                        Method method2 = (Method) declaredConstructor;
                        vVarL2 = f10.j() ? new p129jc.r(method2, false, 4) : new p129jc.u(method2, true, 4, 1);
                    }
                } else {
                    vVarL2 = f10.l((Method) declaredConstructor);
                }
                if (vVarL2 != null) {
                    return com.bumptech.glide.d.v(vVarL2, f10.g(), true);
                }
                return null;
        }
    }
}
