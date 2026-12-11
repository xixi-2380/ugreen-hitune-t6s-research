package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import C4.C0171f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p201pc.C2176i;
import p201pc.P;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34234a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U2.a f34235b;
    public final o c;

    public k(U2.a aVar, o oVar) {
        this.f34235b = aVar;
        this.c = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7, types: [kotlin.reflect.jvm.internal.impl.load.java.descriptors.b, pc.i, pc.t] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v12 */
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
    @Override // p051dc.a
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        ?? arrayList;
        ?? r8;
        Pair pair;
        List listD;
        switch (this.f34234a) {
            case 0:
                ?? r3 = this.c;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar = r3.f34247o;
                U2.a aVar = r3.f34181b;
                InterfaceC1964e interfaceC1964e = r3.f34246n;
                List<kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.m> listB = jVar.b();
                ArrayList arrayList2 = new ArrayList(listB.size());
                for (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.m mVar : listB) {
                    p266vc.c cVarZ = com.facebook.imagepipeline.nativecode.b.Z(aVar, mVar);
                    p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
                    kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVarX1 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.X1(interfaceC1964e, cVarZ, false, aVar2.j.c(mVar));
                    U2.a aVar3 = new U2.a(aVar2, new Y6.a(aVar, bVarX1, mVar, interfaceC1964e.n().size()), aVar.f5076d);
                    Constructor constructor = mVar.f34114a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    kotlin.jvm.internal.h.d(genericParameterTypes);
                    if (genericParameterTypes.length == 0) {
                        listD = EmptyList.INSTANCE;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) kotlin.collections.p.n0(genericParameterTypes, 1, genericParameterTypes.length);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            throw new IllegalStateException("Illegal generic signature: " + constructor);
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            parameterAnnotations = (Annotation[][]) kotlin.collections.p.n0(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
                        }
                        listD = mVar.d(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    C0171f c0171fU = B.u(aVar3, bVarX1, listD);
                    List listN = interfaceC1964e.n();
                    kotlin.jvm.internal.h.f(listN, "getDeclaredTypeParameters(...)");
                    ArrayList typeParameters = mVar.getTypeParameters();
                    ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(typeParameters));
                    Iterator it = typeParameters.iterator();
                    while (it.hasNext()) {
                        Q qA = ((p266vc.e) aVar3.c).a((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x) it.next());
                        kotlin.jvm.internal.h.d(qA);
                        arrayList3.add(qA);
                    }
                    bVarX1.V1((List) c0171fU.c, Q3.l.g0(mVar.e()), kotlin.collections.s.P0(arrayList3, listN));
                    bVarX1.O1(false);
                    bVarX1.P1(c0171fU.f600b);
                    bVarX1.Q1(interfaceC1964e.l());
                    ((p266vc.a) aVar3.f5075b).f37973g.getClass();
                    arrayList2.add(bVarX1);
                }
                boolean zH = jVar.h();
                Class cls = jVar.f34110a;
                U2.a aVar4 = this.f34235b;
                p177nc.e eVar = p177nc.f.f36174a;
                if (zH) {
                    kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVarX2 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.X1(interfaceC1964e, eVar, true, ((p266vc.a) aVar.f5075b).j.c(jVar));
                    ArrayList arrayListG = jVar.g();
                    ArrayList arrayList4 = new ArrayList(arrayListG.size());
                    p273wc.a aVarR = G2.a.R(TypeUsage.COMMON, false, null, 6);
                    int i3 = 0;
                    for (Iterator it2 = arrayListG.iterator(); it2.hasNext(); it2 = it2) {
                        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v vVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v) it2.next();
                        arrayList4.add(new P(bVarX2, null, i3, eVar, vVar.c(), ((p082g1.c) aVar.f5078f).l(vVar.f(), aVarR), false, false, false, null, ((p266vc.a) aVar.f5075b).j.c(vVar)));
                        i3++;
                    }
                    bVarX2.P1(false);
                    C1972m PROTECTED_AND_PACKAGE = interfaceC1964e.getVisibility();
                    kotlin.jvm.internal.h.f(PROTECTED_AND_PACKAGE, "getVisibility(...)");
                    if (PROTECTED_AND_PACKAGE.equals(kotlin.reflect.jvm.internal.impl.load.java.n.f34281b)) {
                        PROTECTED_AND_PACKAGE = kotlin.reflect.jvm.internal.impl.load.java.n.c;
                        kotlin.jvm.internal.h.f(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
                    }
                    bVarX2.U1(arrayList4, PROTECTED_AND_PACKAGE);
                    bVarX2.O1(false);
                    bVarX2.Q1(interfaceC1964e.l());
                    String strL = com.th3rdwave.safeareacontext.g.l(bVarX2, 2);
                    if (arrayList2.isEmpty()) {
                        arrayList2.add(bVarX2);
                        ((p266vc.a) aVar4.f5075b).f37973g.getClass();
                    } else {
                        Iterator it3 = arrayList2.iterator();
                        do {
                            if (!it3.hasNext()) {
                                arrayList2.add(bVarX2);
                                ((p266vc.a) aVar4.f5075b).f37973g.getClass();
                            }
                        } while (!com.th3rdwave.safeareacontext.g.l((C2176i) it3.next(), 2).equals(strL));
                    }
                }
                ((Jc.a) ((p266vc.a) aVar4.f5075b).x).a(interfaceC1964e, arrayList2, aVar4);
                p307zc.c cVar = ((p266vc.a) aVar4.f5075b).f37982r;
                boolean zIsEmpty = arrayList2.isEmpty();
                List listC0 = arrayList2;
                if (zIsEmpty) {
                    boolean zIsAnnotation = cls.isAnnotation();
                    if (!cls.isInterface()) {
                        jVar.getClass();
                    }
                    if (zIsAnnotation) {
                        p266vc.a aVar5 = (p266vc.a) aVar.f5075b;
                        p082g1.c cVar2 = (p082g1.c) aVar.f5078f;
                        ?? X7 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.X1(interfaceC1964e, eVar, true, aVar5.j.c(jVar));
                        if (zIsAnnotation) {
                            List listE = jVar.e();
                            arrayList = new ArrayList(listE.size());
                            p273wc.a aVarR2 = G2.a.R(TypeUsage.COMMON, true, null, 6);
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it4 = listE.iterator();
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                Iterator it5 = it4;
                                if (kotlin.jvm.internal.h.b(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) next).c(), kotlin.reflect.jvm.internal.impl.load.java.v.f34300b)) {
                                    arrayList5.add(next);
                                } else {
                                    arrayList6.add(next);
                                }
                                it4 = it5;
                            }
                            Pair pair2 = new Pair(arrayList5, arrayList6);
                            List list = (List) pair2.component1();
                            List<kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s> list2 = (List) pair2.component2();
                            list.size();
                            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) kotlin.collections.s.E0(list);
                            if (sVar != null) {
                                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w wVarF = sVar.f();
                                if (wVarF instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i) {
                                    kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i iVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i) wVarF;
                                    pair = new Pair(cVar2.k(iVar, aVarR2, true), cVar2.l(iVar.f34109b, aVarR2));
                                } else {
                                    pair = new Pair(cVar2.l(wVarF, aVarR2), null);
                                }
                                r3.v(arrayList, X7, 0, sVar, (AbstractC2037w) pair.component1(), (AbstractC2037w) pair.component2());
                            } else {
                                list2 = list2;
                            }
                            int i10 = sVar != null ? 1 : 0;
                            int i11 = 0;
                            for (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar2 : list2) {
                                r3.v(arrayList, X7, i11 + i10, sVar2, cVar2.l(sVar2.f(), aVarR2), null);
                                i11++;
                            }
                        } else {
                            arrayList = Collections.EMPTY_LIST;
                        }
                        X7.P1(false);
                        C1972m PROTECTED_AND_PACKAGE2 = interfaceC1964e.getVisibility();
                        kotlin.jvm.internal.h.f(PROTECTED_AND_PACKAGE2, "getVisibility(...)");
                        if (PROTECTED_AND_PACKAGE2.equals(kotlin.reflect.jvm.internal.impl.load.java.n.f34281b)) {
                            PROTECTED_AND_PACKAGE2 = kotlin.reflect.jvm.internal.impl.load.java.n.c;
                            kotlin.jvm.internal.h.f(PROTECTED_AND_PACKAGE2, "PROTECTED_AND_PACKAGE");
                        }
                        X7.U1(arrayList, PROTECTED_AND_PACKAGE2);
                        X7.O1(true);
                        X7.Q1(interfaceC1964e.l());
                        ((p266vc.a) aVar.f5075b).f37973g.getClass();
                        r8 = X7;
                    } else {
                        r8 = 0;
                    }
                    listC0 = kotlin.collections.t.c0(r8);
                }
                return kotlin.collections.s.e1(cVar.e(aVar4, listC0));
            default:
                U2.a aVar6 = this.f34235b;
                return kotlin.collections.s.j1(((Jc.a) ((p266vc.a) aVar6.f5075b).x).f(this.c.f34246n, aVar6));
        }
    }

    public k(o oVar, U2.a aVar) {
        this.c = oVar;
        this.f34235b = aVar;
    }
}
