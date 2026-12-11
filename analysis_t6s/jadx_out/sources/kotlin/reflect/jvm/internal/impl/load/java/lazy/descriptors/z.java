package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.V;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.U;

/* JADX INFO: loaded from: classes5.dex */
public final class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f34275b;

    public /* synthetic */ z(B b10, int i3) {
        this.f34274a = i3;
        this.f34275b = b10;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x018b  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:88:0x0271  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v29, types: [T, pc.G] */
    /* JADX WARN: Type inference failed for: r9v4, types: [T, kotlin.reflect.jvm.internal.impl.load.java.descriptors.f, pc.G] */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1969j interfaceC1969j;
        boolean z10;
        yc.d iVar;
        yc.d uVar;
        int i3 = this.f34274a;
        B b10 = this.f34275b;
        switch (i3) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.h name = (kotlin.reflect.jvm.internal.impl.name.h) obj;
                kotlin.jvm.internal.h.g(name, "name");
                B b11 = b10.c;
                if (b11 != null) {
                    return (Collection) b11.f34184f.invoke(name);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((InterfaceC1990c) b10.f34183e.invoke()).d(name).iterator();
                while (it.hasNext()) {
                    kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVarT = b10.t((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) it.next());
                    if (b10.r(eVarT)) {
                        ((p266vc.a) b10.f34181b.f5075b).f37973g.getClass();
                        arrayList.add(eVarT);
                    }
                }
                b10.j(arrayList, name);
                return arrayList;
            case 1:
                kotlin.reflect.jvm.internal.impl.name.h name2 = (kotlin.reflect.jvm.internal.impl.name.h) obj;
                kotlin.jvm.internal.h.g(name2, "name");
                B b12 = b10.c;
                if (b12 != null) {
                    return (J) b12.f34185g.invoke(name2);
                }
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p pVarF = ((InterfaceC1990c) b10.f34183e.invoke()).f(name2);
                if (pVarF != null) {
                    Field field = pVarF.f34116a;
                    if (!field.isEnumConstant()) {
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        boolean z11 = !Modifier.isFinal(((Field) pVarF.b()).getModifiers());
                        U2.a aVar = b10.f34181b;
                        p266vc.c cVarZ = com.facebook.imagepipeline.nativecode.b.Z(aVar, pVarF);
                        p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
                        InterfaceC1969j interfaceC1969jQ = b10.q();
                        Modality modality = Modality.FINAL;
                        C1972m c1972mG0 = Q3.l.g0(pVarF.e());
                        kotlin.reflect.jvm.internal.impl.name.h hVarC = pVarF.c();
                        p224rc.f fVarC = aVar2.j.c(pVarF);
                        int i10 = 0;
                        if (Modifier.isFinal(((Field) pVarF.b()).getModifiers()) && Modifier.isStatic(((Field) pVarF.b()).getModifiers())) {
                            interfaceC1969j = interfaceC1969jQ;
                            z10 = true;
                        } else {
                            interfaceC1969j = interfaceC1969jQ;
                            z10 = false;
                        }
                        ?? O5 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.f.O1(interfaceC1969j, cVarZ, modality, c1972mG0, z11, hVarC, fVarC, z10);
                        ref$ObjectRef.element = O5;
                        O5.K1(null, null, null, null);
                        p082g1.c cVar = (p082g1.c) aVar.f5078f;
                        Type genericType = field.getGenericType();
                        kotlin.jvm.internal.h.f(genericType, "getGenericType(...)");
                        boolean z12 = genericType instanceof Class;
                        if (z12) {
                            Class cls = (Class) genericType;
                            if (cls.isPrimitive()) {
                                uVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u(cls);
                            } else {
                                if (!(genericType instanceof GenericArrayType) || (z12 && ((Class) genericType).isArray())) {
                                    iVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i(genericType);
                                } else {
                                    iVar = genericType instanceof WildcardType ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.z((WildcardType) genericType) : new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l(genericType);
                                }
                                uVar = iVar;
                            }
                        } else {
                            if (genericType instanceof GenericArrayType) {
                                iVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i(genericType);
                            } else {
                                iVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i(genericType);
                            }
                            uVar = iVar;
                        }
                        AbstractC2037w abstractC2037wL = cVar.l(uVar, G2.a.R(TypeUsage.COMMON, false, null, 7));
                        if ((p152lc.i.E(abstractC2037wL) || p152lc.i.F(abstractC2037wL)) && Modifier.isFinal(((Field) pVarF.b()).getModifiers())) {
                            Modifier.isStatic(((Field) pVarF.b()).getModifiers());
                        }
                        p201pc.G g3 = (p201pc.G) ref$ObjectRef.element;
                        EmptyList emptyList = EmptyList.INSTANCE;
                        g3.N1(abstractC2037wL, emptyList, b10.p(), null, emptyList);
                        InterfaceC1969j interfaceC1969jQ2 = b10.q();
                        InterfaceC1964e interfaceC1964e = interfaceC1969jQ2 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jQ2 : null;
                        if (interfaceC1964e != null) {
                            ref$ObjectRef.element = ((Jc.a) aVar2.x).h(interfaceC1964e, (p201pc.G) ref$ObjectRef.element, aVar);
                        }
                        T t3 = ref$ObjectRef.element;
                        V v3 = (V) t3;
                        AbstractC2037w type = ((p201pc.G) t3).getType();
                        if (v3 == null) {
                            Gc.e.a(66);
                            throw null;
                        }
                        if (type == null) {
                            Gc.e.a(67);
                            throw null;
                        }
                        int i11 = Gc.e.f2328a;
                        if (!v3.U() && !AbstractC2018c.j(type)) {
                            if (U.b(type)) {
                                ((p201pc.G) ref$ObjectRef.element).L1(null, new y(b10, pVarF, ref$ObjectRef, i10));
                            } else {
                                p152lc.i iVarE = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(v3);
                                if (p152lc.i.E(type)) {
                                    ((p201pc.G) ref$ObjectRef.element).L1(null, new y(b10, pVarF, ref$ObjectRef, i10));
                                } else {
                                    kotlin.reflect.jvm.internal.impl.types.checker.n nVar = kotlin.reflect.jvm.internal.impl.types.checker.d.f34851a;
                                    if (nVar.a(iVarE.t(), type) || nVar.a(iVarE.j("Number").l(), type) || nVar.a(iVarE.e(), type) || p152lc.q.a(type)) {
                                        ((p201pc.G) ref$ObjectRef.element).L1(null, new y(b10, pVarF, ref$ObjectRef, i10));
                                    }
                                }
                            }
                        }
                        uc.h hVar = aVar2.f37973g;
                        J j = (J) ref$ObjectRef.element;
                        hVar.getClass();
                        if (j != null) {
                            return (J) ref$ObjectRef.element;
                        }
                        Object[] objArr = new Object[3];
                        switch (6) {
                            case 1:
                                objArr[0] = "member";
                                break;
                            case 2:
                            case 4:
                            case 6:
                            case 8:
                                objArr[0] = "descriptor";
                                break;
                            case 3:
                                objArr[0] = "element";
                                break;
                            case 5:
                                objArr[0] = "field";
                                break;
                            case 7:
                                objArr[0] = "javaClass";
                                break;
                            default:
                                objArr[0] = "fqName";
                                break;
                        }
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
                        switch (6) {
                            case 1:
                            case 2:
                                objArr[2] = "recordMethod";
                                break;
                            case 3:
                            case 4:
                                objArr[2] = "recordConstructor";
                                break;
                            case 5:
                            case 6:
                                objArr[2] = "recordField";
                                break;
                            case 7:
                            case 8:
                                objArr[2] = "recordClass";
                                break;
                            default:
                                objArr[2] = "getClassResolvedFromSource";
                                break;
                        }
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
                    }
                }
                return null;
            case 2:
                kotlin.reflect.jvm.internal.impl.name.h name3 = (kotlin.reflect.jvm.internal.impl.name.h) obj;
                kotlin.jvm.internal.h.g(name3, "name");
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) b10.f34184f.invoke(name3));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : linkedHashSet) {
                    String strL = com.th3rdwave.safeareacontext.g.l((L) obj2, 2);
                    Object arrayList2 = linkedHashMap.get(strL);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strL, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                for (List list : linkedHashMap.values()) {
                    if (list.size() != 1) {
                        Collection collectionO = Gc.p.o(list, m.c);
                        linkedHashSet.removeAll(list);
                        linkedHashSet.addAll(collectionO);
                    }
                }
                b10.m(linkedHashSet, name3);
                U2.a aVar3 = b10.f34181b;
                return kotlin.collections.s.e1(((p266vc.a) aVar3.f5075b).f37982r.e(aVar3, linkedHashSet));
            default:
                kotlin.reflect.jvm.internal.impl.name.h name4 = (kotlin.reflect.jvm.internal.impl.name.h) obj;
                kotlin.jvm.internal.h.g(name4, "name");
                ArrayList arrayList3 = new ArrayList();
                Vc.k.b(arrayList3, b10.f34185g.invoke(name4));
                b10.n(arrayList3, name4);
                InterfaceC1969j interfaceC1969jQ3 = b10.q();
                int i12 = Gc.e.f2328a;
                if (Gc.e.n(interfaceC1969jQ3, ClassKind.ANNOTATION_CLASS)) {
                    return kotlin.collections.s.e1(arrayList3);
                }
                U2.a aVar4 = b10.f34181b;
                return kotlin.collections.s.e1(((p266vc.a) aVar4.f5075b).f37982r.e(aVar4, arrayList3));
        }
    }
}
